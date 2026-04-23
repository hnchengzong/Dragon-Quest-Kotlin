package io.github.hnchengzong.dragonquest.model.player.equipment

import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor
import io.github.hnchengzong.dragonquest.model.player.inventory.Inventory

class Equipment {
    private val equipment = mutableMapOf<EquipType, MutableList<Any>>()
    private val ringSlots = 4 // 戒指能装备4个

    init {
        EquipType.values().forEach { type ->
            equipment[type] = mutableListOf()
        }
    }

    fun equip(
        item: Any,
        inventory: Inventory? = null
    ): Boolean {
        val type = getEquipType(item) ?: return false

        if (type == EquipType.RING) {
            return equipRing(item)
        }

        if (equipment[type]?.isNotEmpty() == true) {
            val oldItem = equipment[type]?.firstOrNull() ?: return false
            if (inventory != null) {
                when (oldItem) {
                    is Weapon, is Armor -> inventory.addEquipable(oldItem)
                }
            }
            equipment[type]?.clear()
        }

        equipment[type]?.add(item)
        return true
    }

    private fun equipRing(item: Any): Boolean {
        val rings = equipment[EquipType.RING] ?: return false
        if (rings.size >= ringSlots) {
            println(message = "戒指槽位已满（最多${ringSlots}个）！")
            return false
        }
        rings.add(item)
        return true
    }

    fun unequip(type: EquipType): Any? {
        if (type == EquipType.ITEM) return null
        val items = equipment[type]
        if (items?.isEmpty() == true) return null
        val item = items?.firstOrNull()
        items?.clear()
        return item
    }

    fun unequipRing(index: Int): Any? {
        val rings = equipment[EquipType.RING] ?: return null
        if (index < 0 || index >= rings.size) return null
        return rings.removeAt(index)
    }

    fun getEquipment(type: EquipType): List<Any> {
        return equipment[type]?.toList() ?: emptyList()
    }

    fun getEquippedWeapon(): Weapon? {
        return equipment[EquipType.WEAPON]?.firstOrNull() as? Weapon
    }

    fun getAllEquipment(): Map<EquipType, List<Any>> {
        return equipment.filterValues { it.isNotEmpty() }.toMap()
    }

    fun isEquipped(type: EquipType): Boolean {
        return equipment[type]?.isNotEmpty() == true
    }

    fun clearAll() {
        equipment.values.forEach { it.clear() }
    }

    private fun getEquipType(item: Any): EquipType? {
        return when (item) {
            is Weapon -> EquipType.WEAPON
            is Armor -> item.type
            else -> null
        }
    }
}
