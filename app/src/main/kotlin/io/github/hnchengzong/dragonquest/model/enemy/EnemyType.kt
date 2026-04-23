package io.github.hnchengzong.dragonquest.model.enemy

import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.model.player.skill.Skill
import kotlin.random.Random

data class EnemyType(
    val name: String,
    val description: String,
    val hp: Int,
    val attack: Int,
    val defense: Int,
    val mp: Int = 0,
    val intelligence: Int = 0,
    val agility: Int = 0,
    val gainExp: Int,
    val gainMoney: Int = 0,
    val level: Int,
    val skills: List<Skill> = emptyList(),
    val resistances: Map<ElementType, Int> = emptyMap()
)

data class Enemy(
    val type: EnemyType,
    var currentHp: Int = type.hp,
    var currentMp: Int = type.mp
) {
    val name: String get() = type.name
    val attack: Int get() = type.attack
    val defense: Int get() = type.defense
    val maxHp: Int get() = type.hp
    val maxMp: Int get() = type.mp
    val intelligence: Int get() = type.intelligence
    val agility: Int get() = type.agility
    val gainExp: Int get() = type.gainExp
    val gainMoney: Int get() = type.gainMoney
    val level: Int get() = type.level
    val skills: List<Skill> get() = type.skills

    val isAlive: Boolean get() = currentHp > 0

    fun getResistance(element: ElementType): Int {
        return type.resistances[element] ?: 0
    }

    fun takeDamage(damage: Int): Int {
        val actualDamage = maxOf(1, damage - defense)
        currentHp = maxOf(0, currentHp - actualDamage)
        return actualDamage
    }

    fun useMp(amount: Int): Boolean {
        if (currentMp >= amount) {
            currentMp -= amount
            return true
        }
        return false
    }

    fun calculateAttackDamage(targetDefense: Int): Int {
        val baseDamage = maxOf(1, attack - targetDefense)

        val randomFactor = Random.nextDouble(0.8, 1.2)
        return (baseDamage * randomFactor).toInt().coerceAtLeast(1)
    }

    override fun toString(): String {
        return "$name (HP: $currentHp/$maxHp)"
    }
}