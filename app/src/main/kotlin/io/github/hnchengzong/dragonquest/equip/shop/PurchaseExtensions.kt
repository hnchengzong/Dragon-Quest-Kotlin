package io.github.hnchengzong.dragonquest.equip.shop

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor

fun Player.purchaseItem(item: Any): Boolean {
    val price = when (item) {
        is GameItem -> item.price
        is Weapon -> item.value
        is Armor -> item.value
        else -> return false
    }
    
    val name = when (item) {
        is GameItem -> item.name
        is Weapon -> item.name
        is Armor -> item.name
        else -> return false
    }

    if (money < price) {
        println("金币不足！需要 $price 金币，当前有 $money 金币")
        return false
    }
    
    money -= price
    
    when (item) {
        is GameItem -> inventory.addItem(item)
        is Weapon, is Armor -> inventory.addEquipable(item)
    }
    
    println("购买了 $name，花费 $price 金币")
    return true
}

fun Player.purchaseItems(items: List<Any>): Int {
    var purchasedCount = 0
    items.forEach { item ->
        if (purchaseItem(item)) {
            purchasedCount++
        }
    }
    return purchasedCount
}