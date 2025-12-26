package com.dpscalculator.service;

import com.dpscalculator.model.*;
import com.dpscalculator.dto.TeamRequest;
import com.dpscalculator.model.Character;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class TeamService {
    private final Map<String, Team> teams = new ConcurrentHashMap<>();

    public void addTeam(Team team) {
        teams.put(team.getId(), team);
    }

    public Team createTeam(TeamRequest request) {
        Team team = new Team(UUID.randomUUID().toString(), request.getName());

        if (request.getCharacters() != null) {
            for (TeamRequest.CharacterRequest charRequest : request.getCharacters()) {
                Character character = createCharacter(charRequest);
                team.addCharacter(character);
            }
        }

        if (request.getRotation() != null) {
            for (TeamRequest.RotationStepRequest stepRequest : request.getRotation()) {
                try {
                    RotationStep step = new RotationStep(
                            stepRequest.getCharacterId(),
                            SkillType.valueOf(stepRequest.getSkillType()),
                            stepRequest.getTimestamp(),
                            stepRequest.getDescription()
                    );
                    team.getRotation().add(step);
                } catch (IllegalArgumentException e) {
                    System.err.println("Invalid skill type: " + stepRequest.getSkillType());
                }
            }
        }

        if (request.getRotationDuration() > 0) {
            team.setRotationDuration(request.getRotationDuration());
        } else {
            team.setRotationDuration(20.0); // Значение по умолчанию
        }

        teams.put(team.getId(), team);
        return team;
    }

    private Character createCharacter(TeamRequest.CharacterRequest request) {
        CharacterType type;
        try {
            type = CharacterType.valueOf(request.getType().toUpperCase());
        } catch (IllegalArgumentException e) {
            type = CharacterType.DAMAGE_DEALER; // Значение по умолчанию
        }

        TeamRequest.StatsRequest statsReq = request.getStats();
        Stats stats = new Stats(
                statsReq != null ? statsReq.getAttackPower() : 1000,
                statsReq != null ? statsReq.getCritRate() : 0.5,
                statsReq != null ? statsReq.getCritDamage() : 1.5,
                statsReq != null ? statsReq.getDamageBonus() : 0.1,
                statsReq != null ? statsReq.getEnergyRecharge() : 1.0
        );

        Character character = new Character(request.getId(), request.getName(), type, stats);

        if (request.getSkills() != null) {
            for (TeamRequest.SkillRequest skillReq : request.getSkills()) {
                try {
                    Skill skill = new Skill(
                            skillReq.getName(),
                            SkillType.valueOf(skillReq.getType()),
                            skillReq.getBaseMultiplier(),
                            skillReq.getCooldown(),
                            skillReq.getEnergyCost(),
                            skillReq.getDuration(),
                            skillReq.isAoe(),
                            skillReq.getAttackScaling()
                    );
                    character.addSkill(skill);
                } catch (IllegalArgumentException e) {
                    System.err.println("Invalid skill type: " + skillReq.getType());
                }
            }
        }

        character.setCurrentEnergy(50);
        return character;
    }

    public Team getTeam(String id) {
        return teams.get(id);
    }

    public List<Team> getAllTeams() {
        return new ArrayList<>(teams.values());
    }

    public boolean deleteTeam(String id) {
        return teams.remove(id) != null;
    }
}