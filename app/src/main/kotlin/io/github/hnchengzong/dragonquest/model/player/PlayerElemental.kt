package io.github.hnchengzong.dragonquest.model.player

import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.equip.armor.Armor

fun Player.getTotalElementalResistance(element: ElementType): Int {
    var totalResistance = 0

    equipmentManager.getAllEquipment().forEach { (_, items) ->
        items.forEach { item ->
            if (item is Armor) {
                totalResistance += item.getResistance(element)
            }
        }
    }

    return totalResistance
}
