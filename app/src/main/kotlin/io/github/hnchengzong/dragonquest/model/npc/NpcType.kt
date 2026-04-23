package io.github.hnchengzong.dragonquest.model.npc


enum class NPCType {
    SHOPKEEPER,
    INNKEEPER,
    VILLAGER,
    SPECIAL,
}

data class NPC(
    val type: NPCType,
    val name: String,
    val description: String,
    val area: String,
    val dialogues: List<String> = emptyList(),
    val index: Int = 0,
)

data class ShopItem(
    val name: String,
    val price: Int,
    val description: String,
    val itemType: String
)
