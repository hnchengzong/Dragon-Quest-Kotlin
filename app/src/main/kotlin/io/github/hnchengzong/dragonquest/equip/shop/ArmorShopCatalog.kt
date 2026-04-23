package io.github.hnchengzong.dragonquest.equip.shop

import io.github.hnchengzong.dragonquest.equip.armor.ElementalArmors
import io.github.hnchengzong.dragonquest.model.npc.shop.ShopItem

object ArmorShopCatalog {
    
    val allArmors = ElementalArmors.allElementalArmors.map { armor ->
        ShopItem(
            name = armor.name,
            price = armor.value,
            description = armor.description,
            itemType = "armor"
        )
    }
    
    fun getArmorByName(name: String): ShopItem? {
        return allArmors.find { it.name == name }
    }
}