package com.dpscalculator.service;

import com.dpscalculator.model.*;
import com.dpscalculator.dto.CalculationResponse;
import com.dpscalculator.model.Character;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class SimulationService {
    private final TeamService teamService;
    private final ExecutorService executorService;

    public SimulationService(TeamService teamService) {
        this.teamService = teamService;
        this.executorService = Executors.newFixedThreadPool(
                Runtime.getRuntime().availableProcessors()
        );
    }

    public CompletableFuture<CalculationResponse> simulateAsync(
            String teamId, Resistance resistance,
            int simulationCount, double simulationDuration) {

        return CompletableFuture.supplyAsync(() -> {
            Team team = teamService.getTeam(teamId);
            if (team == null) {
                throw new IllegalArgumentException("Team not found: " + teamId);
            }

            List<CompletableFuture<Double>> futures = new ArrayList<>();

            for (int i = 0; i < simulationCount; i++) {
                futures.add(CompletableFuture.supplyAsync(
                        () -> runSingleSimulation(team, resistance, simulationDuration),
                        executorService
                ));
            }

            // Собираем все результаты
            CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                    futures.toArray(new CompletableFuture[0])
            );

            return allFutures.thenApply(v -> {
                List<Double> dpsResults = futures.stream()
                        .map(CompletableFuture::join)
                        .collect(Collectors.toList());

                return createResponse(dpsResults, team, simulationDuration);
            }).join();

        }, executorService);
    }

    private double runSingleSimulation(Team team, Resistance resistance, double duration) {
        // Клонируем персонажей для изолированной симуляции
        List<Character> characters = cloneCharacters(team.getCharacters());
        Map<String, Character> characterMap = characters.stream()
                .collect(Collectors.toMap(Character::getId, c -> c));

        // Сортируем шаги ротации по времени
        List<RotationStep> rotation = new ArrayList<>(team.getRotation());
        rotation.sort(Comparator.comparingDouble(RotationStep::getTimestamp));

        double totalDamage = 0;
        double currentTime = 0;
        int rotationIndex = 0;

        // Основной цикл симуляции
        while (currentTime < duration) {
            double deltaTime = 0.1; // Шаг симуляции 0.1 секунды

            // Обновляем восстановление энергии и кулдауны
            for (Character character : characters) {
                character.updateCooldowns(deltaTime);
                character.gainEnergy(deltaTime * 2); // Базовая регенерация энергии

                // Автоатаки для дамагеров на поле
                if (character.isOnField() && character.getType() == CharacterType.DAMAGE_DEALER) {
                    Skill normalAttack = character.getSkill(SkillType.NORMAL_ATTACK);
                    if (normalAttack != null && character.canUseSkill(SkillType.NORMAL_ATTACK)) {
                        boolean isCrit = DamageCalculator.isCriticalHit(character);
                        double damage = DamageCalculator.calculateDamage(
                                character, normalAttack, resistance, isCrit
                        );
                        totalDamage += damage;
                        character.useSkill(SkillType.NORMAL_ATTACK);
                    }
                }
            }

            // Обработка ротации
            while (rotationIndex < rotation.size() &&
                    rotation.get(rotationIndex).getTimestamp() <= currentTime) {

                RotationStep step = rotation.get(rotationIndex);
                Character character = characterMap.get(step.getCharacterId());

                if (character != null) {
                    SkillType skillType = step.getSkillType();
                    Skill skill = character.getSkill(skillType);

                    if (skill != null) {
                        if (character.canUseSkill(skillType)) {
                            // Применяем скилл
                            boolean isCrit = DamageCalculator.isCriticalHit(character);
                            double damage = DamageCalculator.calculateDamage(
                                    character, skill, resistance, isCrit
                            );
                            totalDamage += damage;

                            // Применяем эффекты скилла
                            applySkillEffects(character, skill, characters);
                            character.useSkill(skillType);
                        }
                    }
                }
                rotationIndex++;
            }

            currentTime += deltaTime;
        }

        return totalDamage / duration; // DPS
    }

    private void applySkillEffects(Character source, Skill skill, List<Character> characters) {
        switch (skill.getType()) {
            case ULTIMATE:
                if (source.getType() == CharacterType.SUPPORT) {
                    // Саппорт ультимейт - бафф команды
                    for (Character target : characters) {
                        // Увеличиваем бонус урона
                        Stats stats = target.getStats();
                        stats.setDamageBonus(stats.getDamageBonus() + 0.2);
                    }
                }
                break;

            case ELEMENTAL_SKILL:
                if (source.getType() == CharacterType.SUB_DAMAGE) {
                    // Сабдамагер устанавливает конструкцию
                    source.setOnField(false);
                }
                break;
        }
    }

    private List<Character> cloneCharacters(List<Character> characters) {
        return characters.stream().map(this::cloneCharacter).collect(Collectors.toList());
    }

    private Character cloneCharacter(Character original) {
        Character clone = new Character();
        clone.setId(original.getId());
        clone.setName(original.getName());
        clone.setType(original.getType());

        Stats stats = original.getStats();
        clone.setStats(new Stats(
                stats.getAttackPower(),
                stats.getCritRate(),
                stats.getCritDamage(),
                stats.getDamageBonus(),
                stats.getEnergyRecharge()
        ));

        // Клонирование скиллов
        for (SkillType type : SkillType.values()) {
            Skill skill = original.getSkill(type);
            if (skill != null) {
                clone.addSkill(new Skill(
                        skill.getName(),
                        skill.getType(),
                        skill.getBaseMultiplier(),
                        skill.getCooldown(),
                        skill.getEnergyCost(),
                        skill.getDuration(),
                        skill.isAoe(),
                        skill.getAttackScaling()
                ));
            }
        }

        clone.setCurrentEnergy(original.getCurrentEnergy());
        clone.setOnField(original.isOnField());

        return clone;
    }

    private CalculationResponse createResponse(List<Double> dpsResults, Team team, double duration) {
        double average = dpsResults.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        double min = dpsResults.stream().mapToDouble(Double::doubleValue).min().orElse(0);
        double max = dpsResults.stream().mapToDouble(Double::doubleValue).max().orElse(0);

        // Стандартное отклонение
        double variance = dpsResults.stream()
                .mapToDouble(d -> Math.pow(d - average, 2))
                .average().orElse(0);
        double stdDev = Math.sqrt(variance);

        // Вклад персонажей (упрощенно)
        Map<String, Double> contributions = new HashMap<>();
        for (Character character : team.getCharacters()) {
            double contribution = 0.0;

            if (character.getType() == CharacterType.DAMAGE_DEALER) {
                contribution = 0.6;
            } else if (character.getType() == CharacterType.SUB_DAMAGE) {
                contribution = 0.25;
            } else if (character.getType() == CharacterType.SUPPORT) {
                contribution = 0.15;
            }

            contributions.put(character.getName(), contribution * 100);
        }

        List<String> warnings = new ArrayList<>();
        if (stdDev / average > 0.3) {
            warnings.add("Высокая волатильность DPS - возможно, проблемы с ротацией");
        }

        return new CalculationResponse(
                average, min, max, stdDev, contributions, warnings, (long)(duration * 1000)
        );
    }

    public void shutdown() {
        executorService.shutdown();
    }
}
