package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.util.Input

class EquipmentMenu(private val player: Player) {

    fun enter(): Boolean {
        var running = true
        while (running) {
            showEquipmentMenu()
            when (val choice = Input.readIntOrDefault(0)) {
                1 -> viewEquipment()
                2 -> equipFromInventory()
                3 -> unequipItem()
                99 -> return false
                0 -> running = false
                else -> println("无效选择！")
            }
        }
        return true
    }

    private fun showEquipmentMenu() {
        println("\n━━━━━━━━━━━ 装备管理 ━━━━━━━━━━━")
        println("1. 查看当前装备")
        println("2. 从背包装备物品")
        println("3. 卸下装备")
        println("0. 返回")
        println("99. 返回主菜单")
        print("请选择：")
    }

    private fun viewEquipment() {
        println("\n━━━━━━━━━━━ 当前装备 ━━━━━━━━━━━")
        val allEquip = player.equipmentManager.getAllEquipment()

        if (allEquip.isEmpty()) {
            println("当前没有装备任何物品")
            return
        }

        EquipType.values().forEach { type ->
            if (type == EquipType.ITEM) return@forEach
            val items = allEquip[type]
            if (!items.isNullOrEmpty()) {
                println("${type.displayName}:")
                items.forEachIndexed { index, item ->
                    val name = getItemName(item)
                    val indexStr = if (type == EquipType.RING) " [$index]" else ""
                    println("  -$name$indexStr")
                }
            }
        }
    }

    private fun equipFromInventory() {
        val inventory = player.inventory
        val equipables = inventory.getEquipables()

        if (equipables.isEmpty()) {
            println("背包中没有可装备的物品！")
            return
        }

        println("\n━━━━━━━━━━━ 背包装备 ━━━━━━━━━━━")
        equipables.forEachIndexed { index, item ->
            when (item) {
                is io.github.hnchengzong.dragonquest.equip.weapon.Weapon ->
                    println("${index + 1}. ${item.name} - 攻击力+${item.attack}")

                is io.github.hnchengzong.dragonquest.equip.armor.Armor ->
                    println("${index + 1}. ${item.name} - 防御力+${item.defense}")
            }
        }
        println("0. 返回")
        print("请选择要装备的物品：")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return

        val selectedItem = equipables.getOrNull(choice - 1)
        if (selectedItem == null) {
            println("无效选择！")
            return
        }

        if (player.equipItem(selectedItem)) {
            inventory.removeEquipable(selectedItem)
        }
    }

    private fun unequipRing() {
        val rings = player.equipmentManager.getEquipment(EquipType.RING)
        if (rings.isEmpty()) return

        println("\n选择要卸下的戒指：")
        rings.forEachIndexed { index, ring ->
            println("${index + 1}. ${getItemName(ring)}")
        }
        println("0. 返回")
        print("请选择：")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return

    }

    private fun unequipItem() {
        println("\n━━━━━━━━━━━ 卸下装备 ━━━━━━━━━━━")
        val allEquip = player.equipmentManager.getAllEquipment()

        if (allEquip.isEmpty()) {
            println("当前没有装备任何物品")
            return
        }

        println("选择要卸下的装备类型：")
        EquipType.values().filter { it != EquipType.ITEM }.forEachIndexed { index, type ->
            if (allEquip.containsKey(type)) {
                println("${index + 1}. ${type.displayName}")
            }
        }
        println("0. 返回")
        print("请选择：")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return

        val types = EquipType.values().filter { it != EquipType.ITEM && allEquip.containsKey(it) }
        val selectedType = types.getOrNull(choice - 1)

        if (selectedType == null) {
            println("无效选择！")
            return
        }

        if (selectedType == EquipType.RING) {
            unequipRing()
        }
    }

    private fun getItemName(item: Any): String {
        return when (item) {
            is io.github.hnchengzong.dragonquest.equip.weapon.Weapon -> item.name
            is io.github.hnchengzong.dragonquest.equip.armor.Armor -> item.name
            else -> item.toString()
        }
    }
}
