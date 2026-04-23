package io.github.hnchengzong.dragonquest.equip

enum class EquipType(val displayName: String) {
    WEAPON("武器"),
    HEADGEAR("头盔"),
    CHEST("胸甲"),
    LEGS("腿甲"),
    SHOES("鞋子"),
    RING("戒指"),
    NECKLACE("项链"),
    ITEM("物品")
}

interface Equip {
    val type: EquipType
    val name: String
    val description: String
    val value: Int

}


data class EquipData(
    val type: EquipType,
    val name: String,
    val description: String,
    val value: Int = 0,
    val attack: Int = 0,
    val defense: Int = 0,

    ) {
    override fun toString(): String {
        return "[$type] $name (价值: $value)"
    }
}

enum class WeaponCategory(val displayName: String) {
    SWORD("剑"),
    AXE("斧"),
    SPEAR("枪"),
    BOW("弓"),
    STAFF("法杖"),
    DAGGER("匕首"),
    HAMMER("锤"),
    WAND("魔杖"),
    CLAW("爪"),
    WHIP("鞭")
}

class CriticalComponent(
    val criticalRate: Double = 0.0,
    val criticalDamage: Double = 1.5
) {
    fun calculateCriticalDamage(baseDamage: Int): Int {
        if (Math.random() < criticalRate) {
            return (baseDamage * criticalDamage).toInt()
        }
        return baseDamage
    }
}

