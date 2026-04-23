package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.player.printStatus
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.world.World
import io.github.hnchengzong.dragonquest.ui.world.WorldDisplay
import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import io.github.hnchengzong.dragonquest.battle.BattleSystem
import io.github.hnchengzong.dragonquest.battle.BattleResult
import io.github.hnchengzong.dragonquest.save.AutoSave
import io.github.hnchengzong.dragonquest.model.progress.GameProgress
import io.github.hnchengzong.dragonquest.model.boss.BossData
import io.github.hnchengzong.dragonquest.world.AreaExplorer
import io.github.hnchengzong.dragonquest.world.EnemyGenerator
import io.github.hnchengzong.dragonquest.ui.menu.MainMenu

private const val INVALID_INPUT = "输入无效,请重试!"

class Game(
    private val player: Player,
    private val startAreaId: String = "village",
    defeatedBosses: List<String> = emptyList(),
    completedQuests: List<String> = emptyList(),
    completedEvents: List<String> = emptyList()
) {
    private val world = World(player)
    private val progress = GameProgress(
        currentAreaId = startAreaId,
        bossProgress = io.github.hnchengzong.dragonquest.model.boss.BossProgress(defeatedBosses.toMutableSet()),
        completedQuests = completedQuests.toMutableSet(),
        completedEvents = completedEvents.toMutableSet()
    )
    private var running = true
    private val autoSave = AutoSave(
        getPlayer = { player },
        getWorld = { world },
        getProgress = { progress },
        intervalSeconds = 300
    )

    fun start() {
        world.moveToByID(startAreaId)
        autoSave.start()

        while (running) {
            MainMenu.display(world.isSafe())
            when (val choice = Input.readIntOrDefault(-1)) {
                999 -> {
                    autoSave.stop()
                    autoSave.manualSave()
                    println("游戏已保存")
                    return
                }

                else -> processChoice(choice)
            }
        }

        autoSave.stop()
        autoSave.manualSave()
    }

    private fun processChoice(choice: Int): Boolean {
        return when (choice) {
            1 -> {
                player.printStatus()
                true
            }

            2 -> {
                WorldDisplay.showCurrentArea(world, player)
                true
            }

            3 -> {
                enterMoveMode()
                true
            }

            4 -> {
                exploreArea()
                true
            }

            else -> handleContextualChoice(choice)
        }
    }

    private fun handleContextualChoice(choice: Int): Boolean {
        if (world.isSafe()) {
            return handleSafeAreaChoice(choice)
        } else {
            return handleDangerousAreaChoice(choice)
        }
    }

    private fun handleSafeAreaChoice(choice: Int): Boolean {
        when (choice) {
            5 -> NpcInteraction(world, player).enter()
            6 -> player.inventory.printInventory()
            7 -> EquipmentMenu(player).enter()
            8 -> autoSave.manualSave()
            9 -> SettingsMenu.show(autoSave)
            10 -> println(INVALID_INPUT)
            0 -> {
                println("返回主菜单")
                running = false
                return false
            }
            666 -> cheatMenu(player)
            else -> {
                println(INVALID_INPUT)
                return true
            }
        }
        return true
    }

    private fun handleDangerousAreaChoice(choice: Int): Boolean {
        when (choice) {
            5 -> searchForEnemies()
            6 -> NpcInteraction(world, player).enter()
            7 -> player.inventory.printInventory()
            8 -> EquipmentMenu(player).enter()
            9 -> autoSave.manualSave()
            10 -> SettingsMenu.show(autoSave)
            0 -> {
                println("返回主菜单")
                running = false
                return false
            }
            666 -> cheatMenu(player)
            else -> {
                println(INVALID_INPUT)
                return true
            }
        }
        return true
    }

    private fun exploreArea() {
        AreaExplorer.explore(world, player, progress)
    }

    private fun enterMoveMode(): Boolean {
        return MoveMenu(world, player).enter()
    }

    private fun searchForEnemies() {
        if (world.isSafe()) {
            println("\n区域里没有发现敌人。")
            return
        }

        if (world.currentArea.isBossArea) {
            handleBossBattle()
            return
        }

        val enemies = EnemyGenerator.generate(world.currentArea)

        if (enemies.isEmpty()) {
            println("\n没有找到敌人。")
            return
        }

        handleBattleResult(BattleSystem.startBattle(player, enemies))
    }

    private fun handleBossBattle() {
        val area = world.currentArea
        val bossType = area.bossEnemyType ?: return

        if (progress.isBossDefeated(bossType)) {
            println("\n这个Boss已经被你击败了！")
            return
        }

        val bossData = BossData.getBossById(bossType) ?: run {
            println("\nBoss数据不存在！")
            return
        }

        val boss = Enemy(bossData)
        println("\n⚠️ 警告：你即将面对强大的Boss - ${boss.name}！")
        println("这是一场艰难的战斗，你确定要继续吗？")
        print("确认挑战？(1-是 0-否): ")

        val confirm = Input.readIntOrDefault(0)
        if (confirm != 1) {
            println("你选择了撤退...")
            return
        }

        val result = BattleSystem.startBattle(player, listOf(boss))

        if (result == BattleResult.VICTORY) {
            progress.markBossDefeated(bossType)
            println("\n🎉 恭喜！你击败了${boss.name}！")

            if (bossType == "dragon_lord") {
                showEnding()
            }
        }

        handleBattleResult(result)
    }

    private fun showEnding() {
        println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        println("       🎊 游戏结局 🎊")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        println("")
        println("你成功击败了邪恶的龙王！")
        println("阿莱夫加德大陆恢复了和平。")
        println("")
        println("村民们欢呼雀跃，")
        println("国王授予你「传说勇者」的称号。")
        println("")
        println("你的冒险故事将被永远传颂...")
        println("")
        println("感谢游玩！")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")

        Input.readAnyKey()
    }

    private fun handleBattleResult(result: BattleResult) {
        when (result) {
            BattleResult.VICTORY -> println("\n战斗胜利！")
            BattleResult.DEFEAT -> DeathMenu.enter(player)
            BattleResult.ESCAPED -> println("\n成功逃脱！")
            BattleResult.INVALID_ACTION -> println("\n无效的操作！")
        }
    }
}