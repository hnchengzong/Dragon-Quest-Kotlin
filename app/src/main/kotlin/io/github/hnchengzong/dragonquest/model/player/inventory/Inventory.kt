package io.github.hnchengzong.dragonquest.model.player.inventory

import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.equip.material.Material
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor

class Inventory {
    private val items = mutableMapOf<GameItem, Int>()
    private val materials = mutableMapOf<Material, Int>()
    private val equipables = mutableListOf<Any>()

    fun addItem(item: GameItem, quantity: Int = 1) {
        items[item] = items.getOrDefault(item, 0) + quantity
    }

    fun addEquipable(equip: Any): Boolean {
        return when (equip) {
            is Weapon, is Armor -> {
                equipables.add(equip)
                true
            }
            else -> false
        }
    }

    fun removeEquipable(equip: Any): Boolean {
        return equipables.remove(equip)
    }

    fun getEquipables(): List<Any> {
        return equipables.toList()
    }

    fun removeItem(item: GameItem, quantity: Int = 1): Boolean {
        val currentQuantity = items[item] ?: 0
        return if (currentQuantity >= quantity) {
            val newQuantity = currentQuantity - quantity
            if (newQuantity == 0) {
                items.remove(item)
            } else {
                items[item] = newQuantity
            }
            true
        } else {
            false
        }
    }

    fun hasItem(item: GameItem, quantity: Int = 1): Boolean {
        return (items[item] ?: 0) >= quantity
    }

    fun addMaterial(material: Material, quantity: Int = 1) {
        materials[material] = materials.getOrDefault(material, 0) + quantity
    }

    fun removeMaterial(material: Material, quantity: Int = 1): Boolean {
        val currentQuantity = materials[material] ?: 0
        return if (currentQuantity >= quantity) {
            val newQuantity = currentQuantity - quantity
            if (newQuantity == 0) {
                materials.remove(material)
            } else {
                materials[material] = newQuantity
            }
            true
        } else {
            false
        }
    }

    fun hasMaterial(material: Material, quantity: Int = 1): Boolean {
        return (materials[material] ?: 0) >= quantity
    }

    fun getItemQuantity(item: GameItem): Int {
        return items[item] ?: 0
    }

    fun getMaterialQuantity(material: Material): Int {
        return materials[material] ?: 0
    }

    fun isEmpty(): Boolean {
        return items.isEmpty() && materials.isEmpty() && equipables.isEmpty()
    }

    fun getItemCount(): Int {
        return items.values.sum() + materials.values.sum() + equipables.size
    }

    fun getAllItems(): Map<GameItem, Int> {
        return items.toMap()
    }

    fun getAllMaterials(): Map<Material, Int> {
        return materials.toMap()
    }

    fun printInventory() {
        println("\n━━━━━━━━━━━ 背包 ━━━━━━━━━━━")
        if (isEmpty()) {
            println("背包是空的")
            return
        }
        
        if (items.isNotEmpty()) {
            println("【物品】")
            items.forEach { (item, quantity) ->
                val quantityText = if (quantity > 1) " x$quantity" else ""
                println("  ${item.name}${quantityText} - ${item.description} (价值: ${item.price})")
            }
        }
        
        if (equipables.isNotEmpty()) {
            println("\n【装备】")
            equipables.forEach { equip ->
                when (equip) {
                    is Weapon -> println("  ${equip.name} - 攻击力+${equip.attack}")
                    is Armor -> println("  ${equip.name} - 防御力+${equip.defense}")
                }
            }
        }
        
        if (materials.isNotEmpty()) {
            println("\n【材料】")
            materials.forEach { (material, quantity) ->
                val quantityText = if (quantity > 1) " x$quantity" else ""
                println("  ${material.name}${quantityText} - ${material.description} (价值: ${material.value})")
            }
        }
        
        println("\n物品总数: ${getItemCount()}")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    }
}