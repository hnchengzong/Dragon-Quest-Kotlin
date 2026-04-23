package io.github.hnchengzong.dragonquest.save

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.world.World
import io.github.hnchengzong.dragonquest.model.progress.GameProgress
import java.util.Timer
import java.util.TimerTask

class AutoSave(
    private val getPlayer: () -> Player,
    private val getWorld: () -> World,
    private val getProgress: () -> GameProgress,
    private val intervalSeconds: Long = 300,
    var enabled: Boolean = true
) {
    private var timer: Timer? = null
    private var playTimeSeconds: Long = 0
    private var isRunning = false

    fun start() {
        if (isRunning || !enabled) return

        isRunning = true
        timer = Timer("AutoSave", true)
        timer?.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                autoSave()
            }
        }, intervalSeconds * 1000, intervalSeconds * 1000)

        println("自动存档已启用，每 $intervalSeconds 秒保存一次")
    }

    fun stop() {
        timer?.cancel()
        timer = null
        isRunning = false
        println("自动存档已停止")
    }

    fun manualSave(): Boolean {
        return doSave(isManual = true)
    }

    private fun autoSave() {
        if (!enabled) return
        playTimeSeconds += intervalSeconds
        println("\n[自动存档] 正在保存游戏...")
        doSave(isManual = false)
    }

    private fun doSave(isManual: Boolean): Boolean {
        val player = getPlayer()

        if (player.hp == 0) {
            if (isManual) {
                println("✗ 无法保存：玩家已死亡")
            }
            return false
        }

        val world = getWorld()
        val progress = getProgress()

        val saveData = SaveConverter.playerToSaveData(
            player = player,
            currentAreaId = world.currentArea.id,
            defeatedBosses = progress.bossProgress.defeatedBosses.toList(),
            completedQuests = progress.completedQuests.toList(),
            completedEvents = progress.completedEvents.toList(),
            playTimeSeconds = playTimeSeconds
        )

        return SaveSystem.saveGame(saveData, isManual)
    }

    fun getPlayTime(): Long = playTimeSeconds
}