package io.github.hnchengzong.dragonquest.equip

interface GameItem {
    val name: String
    val description: String
    val price: Int
    val itemType: ItemType
}

enum class ItemType(val displayName: String) {
    WEAPON("武器"),
    ARMOR("防具"),
    ACCESSORY("饰品"),
    CONSUMABLE("消耗品"),
    MATERIAL("材料")
}