package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.save.SaveConverter

object DeathMenu {

    fun enter(player: Player) {
        println("\n💀 你被击败了...")
        println("1. 重新开始")
        println("2. 读取存档")
        println("0. 返回标题")
        print("请选择: ")

        when (val choice = Input.readInt()) {
            1 -> restartGame(player)
            2 -> loadAndRestart(player)
            else -> println("无效的选择！")
        }
    }

    private fun restartGame(player: Player) {
        val game = Game(Player(player.name))
        game.start()
    }

    private fun loadAndRestart(player: Player) {
        val saveInfo = LoadGameMenu.selectSave() ?: return

        val loadedPlayer = SaveConverter.saveDataToPlayer(saveInfo)

        println("存档加载成功！")

        val game = Game(
            loadedPlayer,
            saveInfo.currentAreaId,
            saveInfo.defeatedBosses,
            saveInfo.completedQuests,
            saveInfo.completedEvents
        )
        game.start()
    }
}