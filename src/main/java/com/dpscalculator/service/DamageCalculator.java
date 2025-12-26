package com.dpscalculator.service;

import com.dpscalculator.model.*;
import com.dpscalculator.model.Character;

import java.util.Random;

public class DamageCalculator {
    private static final Random RANDOM = new Random();

    public static double calculateDamage(Character character, Skill skill,
                                         Resistance resistance, boolean isCrit) {
        Stats stats = character.getStats();

        // Базовая формула урона: Атака * Множитель * Крит * Бонусы * Сопротивление
        double baseDamage = stats.getAttackPower() *
                skill.getBaseMultiplier() *
                (1 + skill.getAttackScaling());

        // Критический удар
        double critMultiplier = isCrit ? (1 + stats.getCritDamage()) : 1.0;

        // Бонус урона
        double damageBonusMultiplier = 1 + stats.getDamageBonus();

        // Применение сопротивления
        double resistanceMultiplier = calculateResistanceMultiplier(skill.getType(), resistance);

        // Итоговый урон
        return baseDamage * critMultiplier * damageBonusMultiplier * resistanceMultiplier;
    }

    private static double calculateResistanceMultiplier(SkillType skillType, Resistance resistance) {
        double resistanceValue = 0;

        // Определяем тип сопротивления на основе типа навыка
        switch (skillType) {
            case NORMAL_ATTACK:
                resistanceValue = resistance.getPhysicalResistance();
                break;
            case ELEMENTAL_SKILL:
            case ULTIMATE:
                resistanceValue = resistance.getElementalResistance();
                break;
            default:
                resistanceValue = (resistance.getPhysicalResistance() +
                        resistance.getElementalResistance()) / 2;
        }

        if (resistanceValue < 0) {
            return 1 - resistanceValue / 2;
        } else if (resistanceValue >= 0.75) {
            return 1 / (1 + 4 * resistanceValue);
        } else {
            return 1 - resistanceValue;
        }
    }

    public static boolean isCriticalHit(Character character) {
        return RANDOM.nextDouble() < character.getStats().getCritRate();
    }
}