package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.npc.NpcData
import io.github.hnchengzong.dragonquest.model.npc.NPCType
import io.github.hnchengzong.dragonquest.model.npc.NpcWithComponents
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.world.World

class NpcInteraction(private val world: World, private val player: Player) {

    fun enter(): Boolean {
        val npcs = NpcData.getNpcsByArea(world.currentArea.id)

        if (npcs.isEmpty()) {
            println("\n这个区域没有可以交谈的人物。")
            return true
        }

        var running = true
        while (running) {
            displayNpcList(npcs)

            val choice = Input.readIntOrDefault(0)
            if (choice == 99) {
                return false
            }
            if (choice == 0) {
                running = false
                continue
            }

            val selected = npcs.getOrNull(choice - 1)
            if (selected == null) {
                println("无效选择！")
                continue
            }

            interactWithNpc(selected)
        }
        return true
    }

    private fun displayNpcList(npcs: List<NpcWithComponents>) {
        println("\n━━━━━━━━━━━ ${world.currentArea.name} 的人物 ━━━━━━━━━━━")
        npcs.forEachIndexed { index, npc ->
            println("${index + 1}. ${npc.npc.name} - ${npc.npc.description}")
        }
        println("0. 返回")
        println("99. 返回主菜单")
    }

    private fun interactWithNpc(npcWithComponents: NpcWithComponents) {
        val npc = npcWithComponents.npc

        println("\n━━━━━━━━━━━ ${npc.name} ━━━━━━━━━━━")
        println(npc.dialogues.randomOrNull() ?: "你好！")

        when (npc.type) {
            NPCType.INNKEEPER -> handleInnkeeper(npcWithComponents)
            NPCType.SHOPKEEPER -> handleShopkeeper(npcWithComponents)
            NPCType.SPECIAL -> handleSpecialNpc(npcWithComponents)
            NPCType.VILLAGER -> handleVillager(npcWithComponents)
        }
    }

    private fun handleInnkeeper(npcWithComponents: NpcWithComponents) {
        val inn = npcWithComponents.innComponent ?: return

        println("\n1. 住宿 (${inn.innPrice} 金币)")
        println("2. 离开")

        if (Input.readIntInRange(1, 2, 2) == 1) {
            restAtInn(inn)
        }
    }

    private fun restAtInn(inn: io.github.hnchengzong.dragonquest.model.npc.inn.InnComponent) {
        if (player.money < inn.innPrice) {
            println("金币不足！需要 ${inn.innPrice} 金币。")
            return
        }

        player.money -= inn.innPrice
        player.hp = player.hpMax
        player.mp = player.mpMax

        println("你在 ${inn.innName} 舒服地休息了一晚...")
        println("HP 和 MP 已完全恢复！")
        println("花费了 ${inn.innPrice} 金币。")
    }

    private fun handleShopkeeper(npcWithComponents: NpcWithComponents) {
        val shop = npcWithComponents.shopComponent ?: return

        var running = true
        while (running) {
            println("\n1. 购买商品")
            println("2. 出售物品")
            println("0. 离开")

            val choice = Input.readIntInRange(0, 2, 0)
            when (choice) {
                1 -> buyItems(shop, player)
                2 -> sellItems(player)
                0 -> running = false
            }
        }
    }

    private fun handleSpecialNpc(npcWithComponents: NpcWithComponents) {
        val npc = npcWithComponents.npc
        val quest = npcWithComponents.questComponent
        val isBlacksmith = npc.name == "铁匠"
        val isSkillMerchant = npc.index in listOf(21, 22, 23, 24)

        val options = mutableListOf("继续对话")
        if (isBlacksmith) options.add("武器锻造")
        if (isSkillMerchant) options.add("学习技能")
        if (quest != null) options.add("查看任务")

        println()
        options.forEachIndexed { index, option ->
            println("${index + 1}. $option")
        }
        println("0. 返回")

        when (val choice = Input.readIntInRange(0, options.size, 0)) {
            0 -> return
            1 -> println(npc.dialogues.randomOrNull() ?: "你好！")
            else -> {
                val selectedOption = options[choice - 1]
                when (selectedOption) {
                    "武器锻造" -> BlacksmithMenu.enter(player)
                    "学习技能" -> openSkillShop(npc.area)
                    "查看任务" -> showQuests(quest!!, npc.name)
                }
            }
        }
    }

    private fun openSkillShop(areaId: String) {
        val offers = when (areaId) {
            "village" -> io.github.hnchengzong.dragonquest.model.npc.skill.SkillMerchant.getVillageOffers()
            "town" -> io.github.hnchengzong.dragonquest.model.npc.skill.SkillMerchant.getTownOffers()
            "capital" -> io.github.hnchengzong.dragonquest.model.npc.skill.SkillMerchant.getCapitalOffers()
            "oasis" -> io.github.hnchengzong.dragonquest.model.npc.skill.SkillMerchant.getOasisOffers()
            else -> return
        }

        io.github.hnchengzong.dragonquest.model.npc.skill.SkillMerchant.openShop(player, offers)
    }

    private fun handleVillager(npcWithComponents: NpcWithComponents) {
        val quest = npcWithComponents.questComponent
        var running = true

        while (running) {
            println("\n1. 继续对话")
            if (quest != null) println("2. 查看任务")
            println("0. 返回")

            val maxChoice = if (quest != null) 2 else 1
            val choice = Input.readIntInRange(0, maxChoice, 0)

            when (choice) {
                1 -> println(npcWithComponents.npc.dialogues.randomOrNull() ?: "别和我说话！")
                2 -> if (quest != null) showQuests(quest, npcWithComponents.npc.name)
                0 -> running = false
            }
        }
    }

    private fun showQuests(
        questComponent: io.github.hnchengzong.dragonquest.model.npc.quest.QuestComponent,
        npcName: String
    ) {
        var running = true
        while (running) {
            println("\n━━━━━━━━━━━ $npcName 的任务 ━━━━━━━━━━━")
            println("1. 可接取任务")
            println("2. 进行中任务")
            println("3. 已完成任务")
            println("0. 返回")
            print("请选择：")

            when (Input.readIntOrDefault(0)) {
                1 -> showAvailableQuests(questComponent)
                2 -> showActiveQuests(questComponent)
                3 -> showCompletedQuestsList(questComponent)
                0 -> running = false
            }
        }
    }

    private fun showAvailableQuests(questComponent: io.github.hnchengzong.dragonquest.model.npc.quest.QuestComponent) {
        val available = questComponent.getAvailableQuests()

        if (available.isEmpty()) {
            println("\n没有可接取的任务")
            return
        }

        println("\n━━━━━━━━━━━ 可接取任务 ━━━━━━━━━━━")
        available.forEachIndexed { index, quest ->
            println("${index + 1}. ${quest.title}")
            println("   ${quest.description}")
            println("   奖励: ${quest.rewardGold}金币, ${quest.rewardExp}经验")
        }
        println("0. 返回")
        print("选择任务接取：")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return

        val selected = available.getOrNull(choice - 1)
        if (selected != null) {
            questComponent.acceptQuest(selected.id)
        }
    }

    private fun showActiveQuests(questComponent: io.github.hnchengzong.dragonquest.model.npc.quest.QuestComponent) {
        val active = questComponent.getActiveQuests()

        if (active.isEmpty()) {
            println("\n没有进行中的任务")
            return
        }

        println("\n━━━━━━━━━━━ 进行中任务 ━━━━━━━━━━━")
        active.forEachIndexed { index, quest ->
            println("${index + 1}. ${quest.title}")
            println("   ${quest.description}")
            println("   进度: ${quest.getOverallProgress()}")

            val progress = questComponent.getQuestProgress(quest.id)
            if (!progress.isNullOrEmpty()) {
                progress.forEach { obj ->
                    val status = if (obj.isCompleted()) "✓" else "○"
                    println("   $status ${obj.targetName}: ${obj.getProgressText()}")
                }
            }

            println("   奖励: ${quest.rewardGold}金币, ${quest.rewardExp}经验")
        }
        println("0. 返回")
        print("选择任务完成：")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) return

        val selected = active.getOrNull(choice - 1)
        if (selected != null) {
            questComponent.completeQuest(selected.id, player)
        }
    }

    private fun showCompletedQuestsList(questComponent: io.github.hnchengzong.dragonquest.model.npc.quest.QuestComponent) {
        val completed = questComponent.getCompletedQuests()

        if (completed.isEmpty()) {
            println("\n没有已完成的任务")
            return
        }

        println("\n━━━━━━━━━━━ 已完成任务 ━━━━━━━━━━━")
        completed.forEach { quest ->
            println("- ${quest.title} ✓")
        }
    }
}
