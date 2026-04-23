package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.model.enemy.EnemyData
import io.github.hnchengzong.dragonquest.model.boss.BossData
import io.github.hnchengzong.dragonquest.world.WorldBuilder
import io.github.hnchengzong.dragonquest.equip.item.ConsumableCatalog
import io.github.hnchengzong.dragonquest.equip.weapon.WeaponData
import io.github.hnchengzong.dragonquest.equip.armor.ArmorCatalog

object EncyclopediaMenu {

    fun enter(): Boolean {
        while (true) {
            showMainCategories()
            when (val choice = Input.readIntOrDefault(0)) {
                1 -> showItems()
                2 -> showEquipments()
                3 -> showEnemies()
                4 -> showBosses()
                5 -> showAreas()
                6 -> showEffects()
                99 -> return false
                0 -> break
                else -> println("无效选择！")
            }
        }
        return true
    }

    private fun showMainCategories() {
        println("\n━━━━━━━━━━━ 图鉴 ━━━━━━━━━━━")
        println("1. 道具图鉴")
        println("2. 装备图鉴")
        println("3. 敌人图鉴")
        println("4. BOSS图鉴")
        println("5. 地图图鉴")
        println("6. 效果图鉴")
        println("0. 返回")
        println("99. 返回主菜单")
        print("请选择：")
    }

    private fun showItems() {
        var running = true
        while (running) {
            println("\n━━━━━━━━━━━ 道具图鉴 ━━━━━━━━━━━")
            println("1. 恢复道具")
            println("2. 战斗道具")
            println("0. 返回")
            println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
            print("请选择: ")

            val choice = Input.readIntOrDefault(0)
            when (choice) {
                1 -> showRecoveryItems()
                2 -> showCombatItems()
                0 -> running = false
                else -> println("无效选择")
            }
        }
    }

    private fun showRecoveryItems() {
        println("\n恢复道具:")
        ConsumableCatalog.allConsumables.filter { it.healHp > 0 || it.healMp > 0 }.forEach { item ->
            println("${item.name} - ${item.description}")
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showCombatItems() {
        println("\n战斗道具:")
        ConsumableCatalog.allConsumables.filter { it.usage == io.github.hnchengzong.dragonquest.equip.item.ItemUsage.COMBAT_ONLY }.forEach { item ->
            println("${item.name} - ${item.description}")
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showEquipments() {
        var running = true
        while (running) {
            println("\n━━━━━━━━━━━ 装备图鉴 ━━━━━━━━━━━")
            println("1. 武器")
            println("2. 防具")
            println("0. 返回")
            println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
            print("请选择: ")

            val choice = Input.readIntOrDefault(0)
            when (choice) {
                1 -> showWeapons()
                2 -> showArmors()
                0 -> running = false
                else -> println("无效选择")
            }
        }
    }

    private fun showWeapons() {
        println("\n武器列表:")
        WeaponData.getAllWeapons().forEach { weapon ->
            println("${weapon.name} - 攻击力+${weapon.attack} - ${weapon.description}")
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showArmors() {
        println("\n防具列表:")
        ArmorCatalog.allArmors.forEach { armor ->
            println("${armor.name} - 防御力+${armor.defense} - ${armor.description}")
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showEnemies() {
        var running = true
        while (running) {
            println("\n━━━━━━━━━━━ 敌人图鉴 ━━━━━━━━━━━")
            println("1. 普通敌人")
            println("2. BOSS")
            println("0. 返回")
            println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
            print("请选择: ")

            val choice = Input.readIntOrDefault(0)
            when (choice) {
                1 -> showNormalEnemies()
                2 -> showBosses()
                0 -> running = false
                else -> println("无效选择")
            }
        }
    }

    private fun showNormalEnemies() {
        println("\n普通敌人:")
        EnemyData.getAllEnemies().forEach { enemy ->
            println("${enemy.name} - HP:${enemy.hp} 攻击:${enemy.attack} 防御:${enemy.defense}")
            println("  ${enemy.description}")
            println("  等级:${enemy.level} 经验:${enemy.gainExp} 金币:${enemy.gainMoney}")
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showBosses() {
        println("\nBOSS:")
        BossData.getAllBosses().forEach { (id, boss) ->
            println("${boss.name} - HP:${boss.hp} 攻击:${boss.attack} 防御:${boss.defense}")
            println("  ${boss.description}")
            println("  等级:${boss.level} 经验:${boss.gainExp} 金币:${boss.gainMoney}")
            if (boss.skills.isNotEmpty()) {
                println("  技能:")
                boss.skills.forEach { skill ->
                    println("    - ${skill.name}: ${skill.description}")
                }
            }
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showAreas() {
        println("\n━━━━━━━━━━━ 地图图鉴 ━━━━━━━━━━━")
        WorldBuilder.worldBuilder().values.sortedBy { it.index }.forEach { area ->
            println("\n${area.name} (等级${area.minLevel}+)")
            println("  ${area.description}")
            if (area.enemyTypes.isNotEmpty()) {
                println("  敌人: ${area.enemyTypes.joinToString(", ")}")
            }
            if (area.isBossArea) {
                println("  BOSS: ${area.bossEnemyType}")
            }
            if (area.hasShop) {
                println("  设施: 商店")
            }
            println("  连接: ${area.connectedArea.joinToString(", ")}")
        }
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }

    private fun showEffects() {
        println("\n━━━━━━━━━━━ 效果图鉴 ━━━━━━━━━━━")
        println("灼烧 - 每回合受到伤害")
        println("中毒 - 每回合受到伤害")
        println("冻结 - 无法行动1回合")
        println("眩晕 - 无法行动1回合")
        println("虚弱 - 攻击力降低")
        println("\n0. 返回")
        Input.readIntOrDefault(0)
    }
}