package io.github.hnchengzong.dragonquest.equip.upgrade

data class UpgradeLevel(
    val level: Int,
    val attackBonus: Int = 0,
    val defenseBonus: Int = 0,
    val unlockedSkill: String? = null,
)

class UpgradeComponent(
    val maxLevel: Int = 10,
    var currentLevel: Int = 0,
    private val attackPerLevel: Int = 2,
    private val defensePerLevel: Int = 1,
    private val extraAttacksPerLevel: Int = 0,
    private val skillUnlockLevels: Map<Int, String> = emptyMap(),
) {
    val totalAttackBonus get() = currentLevel * attackPerLevel
    val totalDefenseBonus get() = currentLevel * defensePerLevel
    val totalExtraAttacksBonus get() = currentLevel * extraAttacksPerLevel
    val unlockedSkills get() = skillUnlockLevels.filterKeys { it <= currentLevel }.values.toList()

    fun canUpgrade() = currentLevel < maxLevel

    fun upgrade(): Boolean {
        if (!canUpgrade()) return false
        currentLevel++
        return true
    }

    fun getUpgradeCost(): Int {
        return (currentLevel + 1) * 50
    }

    fun getNextUnlockedSkill(): String? {
        return skillUnlockLevels[currentLevel + 1]
    }

    fun getLevelDescription(): String {
        val skillInfo = getNextUnlockedSkill()?.let { " (下一级解锁: $it)" } ?: ""
        val extraAttacksInfo = if (extraAttacksPerLevel > 0) " (额外攻击+$totalExtraAttacksBonus)" else ""
        return "强化等级: +$currentLevel/$maxLevel$extraAttacksInfo$skillInfo"
    }
}
