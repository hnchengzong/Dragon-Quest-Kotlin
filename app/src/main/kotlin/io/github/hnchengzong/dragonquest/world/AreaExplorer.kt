package io.github.hnchengzong.dragonquest.world

import io.github.hnchengzong.dragonquest.battle.BattleSystem
import io.github.hnchengzong.dragonquest.config.GameConstants
import io.github.hnchengzong.dragonquest.fishing.FishingSystem
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.progress.GameProgress
import io.github.hnchengzong.dragonquest.util.Input
import kotlin.random.Random

object AreaExplorer {

    fun explore(world: World, player: Player, progress: GameProgress) {
        val area = world.currentArea

        if (area.id == "river") {
            FishingSystem.startFishing(player)
            return
        }

        if (area.isBossArea) {
            println("\n这里弥漫着危险的气息...")
            return
        }

        if (world.isSafe()) {
            exploreSafeArea(area, player, progress)
        } else {
            exploreDangerousArea(area, player, progress)
        }
    }

    private fun exploreSafeArea(area: Area, player: Player, progress: GameProgress) {
        when (Random.nextInt(100)) {
            in 0 until 40 -> encounterEvent(area, player, progress, isSafe = true)
            in 40 until 70 -> meetNpc(area)
            else -> println("\n你仔细探索了周围，但什么也没发生。")
        }
    }

    private fun exploreDangerousArea(area: Area, player: Player, progress: GameProgress) {
        when (Random.nextInt(100)) {
            in 0 until 30 -> findMaterial(area, player)
            in 30 until 50 -> encounterEvent(area, player, progress, isSafe = false)
            in 50 until 70 -> {
                println("\n你遭遇了敌人！")
                val enemies = EnemyGenerator.generate(area)
                if (enemies.isNotEmpty()) {
                    BattleSystem.startBattle(player, enemies)
                }
            }

            else -> println("\n你仔细探索了周围，但什么也没发现。")
        }
    }

    private fun encounterEvent(area: Area, player: Player, progress: GameProgress, isSafe: Boolean) {
        val availableEvents = if (isSafe) {
            EventRegistry.getSafeEventsByArea(area.id)
        } else {
            EventRegistry.getEventsByArea(area.id)
        }

        if (availableEvents.isEmpty()) {
            println("\n四周一片死寂...")
            return
        }

        val event = availableEvents.random()
        if (progress.isEventCompleted(event.id)) {
            println("\n这里似乎一切照旧，一直都是这样。")
            return
        }

        println("\n${event.title}")
        println(event.description)
        println()

        event.choices.forEachIndexed { index, choice ->
            println("${index + 1}. ${choice.text}")
        }
        println("0. 离开")

        val choice = Input.readIntInRange(0, event.choices.size, 0)
        if (choice == 0) return

        val selectedChoice = event.choices[choice - 1]
        executeChoice(selectedChoice, player, progress)
    }

    private fun executeChoice(choice: EventChoice, player: Player, progress: GameProgress) {
        choice.effects.forEach { effect ->
            when (effect) {
                is Effect.GainGold -> player.money += effect.amount
                is Effect.LoseGold -> player.money = maxOf(0, player.money - effect.amount)
                is Effect.GainHp -> player.hp = minOf(player.hpMax, player.hp + effect.amount)
                is Effect.LoseHp -> player.hp = maxOf(0, player.hp - effect.amount)
                is Effect.GainExp -> player.experience += effect.amount
                is Effect.MarkEventComplete -> progress.markEventCompleted(effect.eventId)
            }
        }

        println(choice.resultText)
    }

    private fun meetNpc(area: Area) {
        val travelers = listOf(
            "一位旅行商人",
            "迷路的冒险者",
            "巡逻的卫兵",
            "神秘的老者"
        )

        println("\n你遇到了${travelers.random()}")
        println("对方向你点了点头，然后继续赶路。")
    }

    private fun findMaterial(area: Area, player: Player) {
        val materials = listOf(
            "草药" to 5,
            "矿石" to 10,
            "木材" to 3,
            "兽皮" to 8
        )

        val (material, value) = materials.random()
        println("\n你发现了$material！")
        println("价值约 $value 金币。")
    }
}