package io.github.hnchengzong.dragonquest.model.progress

import io.github.hnchengzong.dragonquest.model.boss.BossProgress
import kotlinx.serialization.Serializable

@Serializable
data class GameProgress(
    val bossProgress: BossProgress = BossProgress(),
    val completedQuests: MutableSet<String> = mutableSetOf(),
    val completedEvents: MutableSet<String> = mutableSetOf(),
    val currentAreaId: String = "village"
) {
    fun isQuestCompleted(questId: String): Boolean = questId in completedQuests
    
    fun markQuestCompleted(questId: String) {
        completedQuests.add(questId)
    }
    
    fun isBossDefeated(bossId: String): Boolean = bossProgress.isDefeated(bossId)
    
    fun markBossDefeated(bossId: String) {
        bossProgress.markDefeated(bossId)
    }
    
    fun isEventCompleted(eventId: String): Boolean = eventId in completedEvents
    
    fun markEventCompleted(eventId: String) {
        completedEvents.add(eventId)
    }
}