package io.github.hnchengzong.dragonquest.equip.shop

import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.model.npc.shop.ShopItem

fun GameItem.toShopItem(): ShopItem {
    return ShopItem(
        name = this.name,
        price = this.price,
        description = this.description,
        itemType = this.itemType.name.lowercase()
    )
}

fun List<GameItem>.toShopItems(): List<ShopItem> {
    return this.map { it.toShopItem() }
}

fun List<Any>.toShopItemsMixed(): List<ShopItem> {
    return this.mapNotNull { item ->
        when (item) {
            is GameItem -> item.toShopItem()
            is io.github.hnchengzong.dragonquest.equip.weapon.Weapon -> ShopItem(
                name = item.name,
                price = item.value,
                description = item.description,
                itemType = "weapon"
            )
            is io.github.hnchengzong.dragonquest.equip.armor.Armor -> ShopItem(
                name = item.name,
                price = item.value,
                description = item.description,
                itemType = "armor"
            )
            else -> null
        }
    }
}