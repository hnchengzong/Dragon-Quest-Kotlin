package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input

object NewGameSetup {

    fun createPlayer(): Player {
        val name = inputPlayerName()
        // showBackground()

        return Player(name)
    }

    private fun inputPlayerName(): String {
        println("\n━━━━━━━━━━━ 角色创建 ━━━━━━━━━━━")
        print("请输入你的名字: ")
        val name = Input.readStringOrDefault("冒险者")

        if (name.isBlank()) {
            println("使用默认名字: 冒险者")
            return "冒险者"
        }

        println("欢迎你, $name!")
        return name
    }

    // private fun showBackground() {
    //     println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    //     println("       故事背景")
    //     println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    //     println("你的冒险，从现在开始...")
    //     println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")

    //     Input.readAnyKey()
    // }
}