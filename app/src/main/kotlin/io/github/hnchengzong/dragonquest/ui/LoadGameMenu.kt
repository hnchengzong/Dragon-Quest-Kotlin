package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.save.SaveSystem
import io.github.hnchengzong.dragonquest.save.SaveData
import io.github.hnchengzong.dragonquest.util.Input

data class SaveInfo(
    val playerName: String,
    val currentAreaId: String,
    val defeatedBosses: List<String>,
    val completedQuests: List<String>,
    val completedEvents: List<String>
)

object LoadGameMenu {

    fun selectSave(): SaveData? {
        val saves = SaveSystem.listSaves()

        if (saves.isEmpty()) {
            println("没有找到存档")
            return null
        }

        println("\n━━━━━━━━━━━ 选择存档 ━━━━━━━━━━━")
        saves.forEachIndexed { index, file ->
            val saveData = SaveSystem.loadSave(file.name) ?: return@forEachIndexed
            val playTime = formatPlayTime(saveData.playTimeSeconds)
            println("${index + 1}. ${file.name}")
            println("   等级: ${saveData.level} | 位置: ${saveData.currentAreaId} | 游戏时间: $playTime")
        }
        println("0. 返回")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        print("请选择存档: ")

        val choice = Input.readIntOrDefault(0)

        if (choice < 1 || choice > saves.size) {
            return null
        }

        val selectedFile = saves[choice - 1]
        return SaveSystem.loadSave(selectedFile.name)
    }

    private fun formatPlayTime(seconds: Long): String {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60

        return if (hours > 0) {
            "${hours}小时${minutes}分钟"
        } else {
            "${minutes}分钟"
        }
    }
}