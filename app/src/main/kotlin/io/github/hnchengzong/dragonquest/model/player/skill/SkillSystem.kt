package io.github.hnchengzong.dragonquest.model.player.skill

enum class SkillType {
    PHYSICAL,
    MAGIC,
    SUPPORT
}

data class Skill(
    val name: String,
    val type: SkillType,
    val mpCost: Int = 0,
    val damage: Int = 0,
    val damageMultiplier: Double = 0.0,
    val healAmount: Int = 0,
    val cooldown: Int = 0,
    val description: String,
    val hasStunEffect: Boolean = false
)

// 一些技能有冷却回合数（cd）
class Cooldowns {
    private val cooldowns = mutableMapOf<String, Int>()

    fun setCooldown(skillName: String, turns: Int) {
        cooldowns[skillName] = turns
    }

    fun getCooldown(skillName: String): Int {
        return cooldowns[skillName] ?: 0
    }

    fun isReady(skillName: String): Boolean {
        return getCooldown(skillName) <= 0
    }

    fun tickAll() {
        cooldowns.keys.forEach { key ->
            cooldowns[key] = cooldowns.getOrDefault(key, 0) - 1
        }
        cooldowns.entries.removeAll { it.value <= 0 }
    }

    fun clear() {
        cooldowns.clear()
    }
}
