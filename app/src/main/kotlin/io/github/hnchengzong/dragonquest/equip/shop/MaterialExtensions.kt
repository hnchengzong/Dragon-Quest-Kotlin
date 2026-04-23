package io.github.hnchengzong.dragonquest.equip.shop

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.equip.material.Material

fun Player.sellMaterial(material: Material): Boolean {
    if (!inventory.hasMaterial(material)) {
        println("你没有 ${material.name}")
        return false
    }
    
    inventory.removeMaterial(material)
    money += material.value
    println("出售了 ${material.name}，获得 ${material.value} 金币")
    return true
}

fun Player.sellMaterials(materials: List<Material>): Int {
    var soldCount = 0
    materials.forEach { material ->
        if (sellMaterial(material)) {
            soldCount++
        }
    }
    return soldCount
}