package io.github.hnchengzong.dragonquest.battle

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import kotlin.random.Random

class BattleCalculator {

    private val elementalResistances = mutableMapOf<ElementType, Int>()
    private val activeStatusEffects = mutableListOf<StatusEffect>()

    fun setResistance(element: ElementType, value: Int) {
        elementalResistances[element] = value
    }

    fun getResistance(element: ElementType): Int {
        return elementalResistances[element] ?: 0
    }

    fun addStatusEffect(effect: StatusEffect) {
        activeStatusEffects.add(effect)
    }

    fun tickStatusEffects(): List<StatusEffect> {
        val expiredEffects = mutableListOf<StatusEffect>()
        val remainingEffects = activeStatusEffects.mapNotNull { effect ->
            effect.tick() ?: run {
                expiredEffects.add(effect)
                null
            }
        }

        activeStatusEffects.clear()
        activeStatusEffects.addAll(remainingEffects)

        return expiredEffects
    }

    fun hasStatusEffect(type: StatusEffectType): Boolean {
        return activeStatusEffects.any { it.type == type }
    }

    fun getStatusEffect(type: StatusEffectType): StatusEffect? {
        return activeStatusEffects.find { it.type == type }
    }

    fun calculateTotalAttack(baseAttack: Int, intelligence: Int, elementType: ElementType = ElementType.PHYSICAL): Int {
        var totalAttack = baseAttack

        when (elementType) {
            ElementType.FIRE -> totalAttack += (intelligence * 0.3).toInt()
            ElementType.LIGHTNING -> totalAttack += (intelligence * 0.35).toInt()
            ElementType.POISON -> totalAttack += (intelligence * 0.25).toInt()
            ElementType.ICE -> totalAttack += (intelligence * 0.3).toInt()
            ElementType.WIND -> totalAttack += (intelligence * 0.28).toInt()
            ElementType.MAGIC -> totalAttack += intelligence
            ElementType.EARTH -> totalAttack += (intelligence * 0.2).toInt()
            ElementType.HOLY -> totalAttack += (intelligence * 0.4).toInt()
            ElementType.DARK -> totalAttack += (intelligence * 0.35).toInt()
            ElementType.PHYSICAL -> {}
        }

        if (hasStatusEffect(StatusEffectType.WEAKNESS)) {
            totalAttack = (totalAttack * 0.7).toInt()
        }

        return totalAttack.coerceAtLeast(1)
    }

    fun calculateDamage(attack: Int, defense: Int, elementType: ElementType = ElementType.PHYSICAL): DamageResult {
        val resistance = getResistance(elementType)

        if (defense >= attack * 3) {
            return DamageResult(
                damage = 0,
                isCritical = false,
                appliedEffects = emptyList()
            )
        }

        val randomFactor = Random.nextDouble(0.85, 1.15)
        val finalAttack = (attack * randomFactor).toInt().coerceAtLeast(1)
        val damageBeforeResist = finalAttack - (defense * 0.5).toInt()
        var finalDamage = damageBeforeResist.coerceAtLeast(1)

        if (resistance != 0 && finalDamage > 0) {
            val ratio = 1.0 - (resistance / 100.0).coerceIn(-0.5, 0.75)
            finalDamage = (finalDamage * ratio).toInt().coerceAtLeast(1)
        }

        val statusEffects = applyElementalEffects(elementType, attack)

        return DamageResult(
            damage = finalDamage,
            isCritical = Random.nextDouble() < 0.05,
            appliedEffects = statusEffects
        )
    }

    private fun applyElementalEffects(elementType: ElementType, attack: Int): List<StatusEffect> {
        val effects = mutableListOf<StatusEffect>()
        val chance = when (elementType) {
            ElementType.FIRE -> 0.25
            ElementType.POISON -> 0.30
            ElementType.ICE -> 0.20
            ElementType.LIGHTNING -> 0.15
            else -> 0.0
        }

        if (chance > 0 && Random.nextDouble() < chance) {
            when (elementType) {
                ElementType.FIRE -> effects.add(
                    StatusEffect(
                        StatusEffectType.BURN,
                        duration = Random.nextInt(2, 4),
                        power = (attack * 0.1).toInt()
                    )
                )

                ElementType.POISON -> effects.add(
                    StatusEffect(
                        StatusEffectType.POISON,
                        duration = Random.nextInt(3, 5),
                        power = (attack * 0.08).toInt()
                    )
                )

                ElementType.ICE -> effects.add(StatusEffect(StatusEffectType.FREEZE, duration = Random.nextInt(1, 3)))
                ElementType.LIGHTNING -> effects.add(
                    StatusEffect(
                        StatusEffectType.STUN,
                        duration = Random.nextInt(1, 3)
                    )
                )

                else -> {}
            }
        }

        return effects
    }

    fun calculateDodgeChance(attackerAgility: Int, defenderAgility: Int, attackerTotalStats: Int): Double {
        val agilityDiff = defenderAgility - attackerAgility

        if (attackerTotalStats <= 0) {
            return 0.5
        }

        val statRatio = defenderAgility.toDouble() / attackerTotalStats.toDouble()

        var dodgeChance = 0.05 + (agilityDiff / 100.0).coerceIn(-0.3, 0.5)
        dodgeChance += statRatio * 0.2

        if (defenderAgility >= attackerAgility * 2) {
            dodgeChance = 1.0
        }

        return dodgeChance.coerceIn(0.05, 0.95)
    }

    fun determineInitiative(playerAgility: Int, enemyAgility: Int): Boolean {
        val playerRoll = (playerAgility * Random.nextDouble(0.8, 1.2)).toInt()
        val enemyRoll = (enemyAgility * Random.nextDouble(0.8, 1.2)).toInt()
        return playerRoll >= enemyRoll
    }

    fun calculateStatusDamage(effect: StatusEffect): Int {
        return when (effect.type) {
            StatusEffectType.BURN, StatusEffectType.POISON -> effect.power.coerceAtLeast(1)
            else -> 0
        }
    }

    fun activeStatusEffects(): List<StatusEffect> = activeStatusEffects.toList()

    fun isStunnedOrFrozen(): Boolean {
        return hasStatusEffect(StatusEffectType.STUN) || hasStatusEffect(StatusEffectType.FREEZE)
    }

    fun hasActiveEffect(type: StatusEffectType): Boolean {
        return hasStatusEffect(type)
    }

    fun clearAllStatusEffects() {
        activeStatusEffects.clear()
    }

    data class DamageResult(
        val damage: Int,
        val isCritical: Boolean,
        val appliedEffects: List<StatusEffect>
    )
}