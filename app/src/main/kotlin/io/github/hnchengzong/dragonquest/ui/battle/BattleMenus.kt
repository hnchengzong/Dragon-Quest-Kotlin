package io.github.hnchengzong.dragonquest.ui.battle

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import io.github.hnchengzong.dragonquest.equip.item.ConsumableItem
import io.github.hnchengzong.dragonquest.equip.item.ItemUsage
import io.github.hnchengzong.dragonquest.util.Input

class BattleSkillMenu(private val player: Player, private val enemy: Enemy) {
    
    fun selectSkill(): Int? {
        if (player.skills.isEmpty()) {
            println("你还没有学会任何技能！")
            return null
        }
        
        println("\n━━━━━━━━━━━ 技能列表 ━━━━━━━━━━━")
        player.skills.forEachIndexed { index, skill ->
            val cooldown = player.skillCooldownManager.getCooldown(skill.name)
            val ready = if (cooldown > 0) " [CD:$cooldown]" else " [可用]"
            val mpStr = if (skill.mpCost > 0) " MP:${skill.mpCost}" else ""
            println("${index + 1}. ${skill.name}$mpStr$ready - ${skill.description}")
        }
        println("0. 返回")
        print("请选择技能：")
        
        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return null
        
        val skill = player.skills.getOrNull(choice - 1)
        if (skill == null) {
            println("无效选择！")
            return null
        }
        
        if (!player.skillCooldownManager.isReady(skill.name)) {
            println("技能冷却中！")
            return null
        }
        
        if (player.mp < skill.mpCost) {
            println("MP不足！需要${skill.mpCost}，当前${player.mp}")
            return null
        }
        
        return choice - 1
    }
}

class BattleItemMenu(private val player: Player, private val enemy: Enemy) {
    
    fun selectCombatItem(): Int? {
        val inventory = player.inventory
        if (inventory.isEmpty()) {
            println("背包是空的！")
            return null
        }
        
        val allItems = inventory.getAllItems()
        val combatItems = allItems.filterKeys { item ->
            item is ConsumableItem && (item.usage == ItemUsage.COMBAT_ONLY || item.usage == ItemUsage.BOTH)
        }
        
        if (combatItems.isEmpty()) {
            println("没有可在战斗中使用的道具！")
            return null
        }
        
        println("\n━━━━━━━━━━━ 战斗道具 ━━━━━━━━━━━")
        combatItems.keys.toList().forEachIndexed { index, item ->
            val consumable = item as ConsumableItem
            val quantity = combatItems[item] ?: 0
            println("${index + 1}. ${consumable.name} x$quantity - ${consumable.description}")
        }
        println("0. 返回")
        print("请选择道具：")
        
        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return null
        
        val selectedItem = combatItems.keys.toList().getOrNull(choice - 1)
        if (selectedItem == null) {
            println("无效选择！")
            return null
        }
        
        return choice - 1
    }
}
