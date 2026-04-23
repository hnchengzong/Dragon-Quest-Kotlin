package io.github.hnchengzong.dragonquest

import io.github.hnchengzong.dragonquest.ui.SettingsMenu
import io.github.hnchengzong.dragonquest.ui.cheatMenu
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.core.GameCoordinator
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.config.GameConfig

fun main() {
    GameConfig.initialize()

    while (true) {
        showTitleMenu()
        when (val choice = Input.readStringOrDefault("").toIntOrNull()) {
            999 -> {
                println("好的，再见！")
                break
            }
            1 -> GameCoordinator.startNewGame()
            2 -> GameCoordinator.loadGame()
            3 -> if (!SettingsMenu.show()) continue
            0 -> {
                println("感谢游玩！再见！")
                break
            }
            else -> println("无效选择")
        }
    }
}

fun showTitleMenu() {
    println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    println("       勇者斗恶龙")
    println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    println("1. 开始新游戏")
    println("2. 加载存档")
    println("3. 设置")
    println("0. 退出游戏")
    println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    print("请输入一个数字: ")
}
