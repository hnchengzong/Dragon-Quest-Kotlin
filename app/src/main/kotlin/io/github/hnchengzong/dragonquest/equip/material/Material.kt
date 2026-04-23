package io.github.hnchengzong.dragonquest.equip.material

enum class MaterialType(val displayName: String) {
    ORE("矿石"),
    GEM("宝石"),
    CLOTH("布料"),
    LEATHER("皮革"),
    WOOD("木材"),
    HERB("草药"),
    MONSTER_PART("怪物材料"),
    SPECIAL("特殊材料")
}

data class Material(
    val id: Int,
    val name: String,
    val description: String,
    val type: MaterialType,
    val value: Int = 0,
    val rarity: Int = 1,
    val elementType: io.github.hnchengzong.dragonquest.battle.ElementType? = null,
) {
    override fun toString(): String {
        return "【${type.displayName}】$name (价值:$value)"
    }
}