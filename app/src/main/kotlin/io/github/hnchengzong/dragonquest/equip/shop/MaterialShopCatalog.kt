package io.github.hnchengzong.dragonquest.equip.shop

import io.github.hnchengzong.dragonquest.equip.material.MaterialCatalog
import io.github.hnchengzong.dragonquest.model.npc.shop.ShopItem

object MaterialShopCatalog {
    
    val allMaterials = MaterialCatalog.allMaterials.map { material ->
        ShopItem(
            name = material.name,
            price = material.value,
            description = material.description,
            itemType = "material"
        )
    }
    
    fun getMaterialByName(name: String): ShopItem? {
        return allMaterials.find { it.name == name }
    }
}