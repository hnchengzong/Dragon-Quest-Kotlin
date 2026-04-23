package io.github.hnchengzong.dragonquest.equip.shop

import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.equip.item.ConsumableCatalog
import io.github.hnchengzong.dragonquest.equip.weapon.WeaponData
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor
import io.github.hnchengzong.dragonquest.equip.armor.ArmorCatalog

object VillageShopCatalog {

    val herb = ConsumableCatalog.herb
    val antidote = ConsumableCatalog.antidote
    val copperSword = WeaponData.IRON_SWORD
    val leatherHelmet = ArmorCatalog.LEATHER_HELM

    val allItems: List<Any> = listOf(
        herb,
        antidote,
        copperSword,
        leatherHelmet
    )

    fun getItemByName(name: String): Any? {
        return allItems.find {
            when (it) {
                is GameItem -> it.name == name
                is Weapon -> it.name == name
                is Armor -> it.name == name
                else -> false
            }
        }
    }
}