package io.github.hnchengzong.dragonquest.model.npc.shop

import io.github.hnchengzong.dragonquest.model.npc.ShopItem

class ShopComponent(val shopItems: List<ShopItem>) {
    fun displayShopItems() {
        println("Shop Items:")
        for (item in shopItems) {
            println("- ${item.name}: ${item.price} 金币")
        }
    }
}
