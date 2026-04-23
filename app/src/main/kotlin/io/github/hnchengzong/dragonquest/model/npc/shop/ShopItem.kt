package io.github.hnchengzong.dragonquest.model.npc.shop

import io.github.hnchengzong.dragonquest.model.npc.NpcBuilder
import io.github.hnchengzong.dragonquest.model.npc.ShopItem as NpcShopItem
import io.github.hnchengzong.dragonquest.equip.shop.VillageShopCatalog
import io.github.hnchengzong.dragonquest.equip.shop.toShopItemsMixed

data class ShopItem(
    val name: String,
    val price: Int,
    val description: String,
    val itemType: String,
)

object VillageShopItems {
    val all = VillageShopCatalog.allItems.toShopItemsMixed()
}

fun NpcBuilder.ShopBuilder.addItems(items: List<ShopItem>) {
    items.forEach { shopItem ->
        item(NpcShopItem(shopItem.name, shopItem.price, shopItem.description, shopItem.itemType))
    }
}
