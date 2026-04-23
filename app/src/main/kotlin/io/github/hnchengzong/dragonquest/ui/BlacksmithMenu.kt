package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.material.MaterialCatalog
import io.github.hnchengzong.dragonquest.equip.upgrade.upgradeWeaponWithMaterial

object BlacksmithMenu {

    fun enter(player: Player) {
        while (true) {
            println("\n━━━━━━━━━━━ 铁匠铺 ━━━━━━━━━━━")
            println("1. 材料强化")
            println("2. 武器升级")
            println("0. 返回")
            print("请选择：")

            when (val choice = Input.readIntInRange(0, 2, 0)) {
                1 -> forgeWithMaterial(player)
                2 -> upgradeWeapon(player)
                0 -> break
            }
        }
    }

    private fun forgeWithMaterial(player: Player) {
        val weapons = getEquippedWeapons(player)

        if (weapons.isEmpty()) {
            println("\n没有可强化的武器")
            return
        }

        println("\n━━━━━━━━━━━ 武器锻造 ━━━━━━━━━━━")
        weapons.forEachIndexed { index, weapon ->
            println("${index + 1}. ${weapon.name} (攻击: ${weapon.totalAttack})")
        }
        println("0. 返回")
        print("选择武器：")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return

        val selected = weapons.getOrNull(choice - 1) ?: run {
            println("无效选择")
            return
        }

        forgeWeapon(player, selected)
    }

    private fun upgradeWeapon(player: Player) {
        val upgradeSystem = WeaponUpgradeSystem(player)
        upgradeSystem.enter()
    }

    private fun getEquippedWeapons(player: Player): List<Weapon> {
        return player.equipmentManager.getEquipment(EquipType.WEAPON).filterIsInstance<Weapon>()
    }

    private fun forgeWeapon(player: Player, weapon: Weapon) {
        var running = true
        while (running) {
            println("\n━━━━━━━━━━━ 强化 ${weapon.name} ━━━━━━━━━━━")
            println("当前攻击: ${weapon.totalAttack}")
            println("\n可用材料：")

            val availableMaterials = MaterialCatalog.allMaterials.filter { 
                player.inventory.hasMaterial(it) 
            }

            if (availableMaterials.isEmpty()) {
                println("没有可用于强化的材料")
                return
            }

            availableMaterials.forEachIndexed { index, material ->
                val qty = player.inventory.getMaterialQuantity(material)
                println("${index + 1}. ${material.name} x$qty (${material.type.displayName})")
            }
            println("0. 返回")
            print("选择材料：")

            val choice = Input.readIntOrDefault(0)
            if (choice == 0) {
                running = false
                continue
            }

            val material = availableMaterials.getOrNull(choice - 1) ?: run {
                println("无效选择")
                continue
            }

            player.upgradeWeaponWithMaterial(weapon, material)
        }
    }
}
