package io.github.hnchengzong.dragonquest.model.npc.quest

import io.github.hnchengzong.dragonquest.model.npc.NpcData

object QuestManager {

    private val questProgress = mutableMapOf<String, MutableMap<ObjectiveType, MutableMap<String, Int>>>()

    fun updateProgress(questId: String, objectiveType: ObjectiveType, targetId: String, amount: Int = 1) {
        if (questId !in questProgress) {
            questProgress[questId] = mutableMapOf()
        }

        val typeProgress = questProgress[questId]!!
        if (objectiveType !in typeProgress) {
            typeProgress[objectiveType] = mutableMapOf()
        }

        val targetProgress = typeProgress[objectiveType]!!
        targetProgress[targetId] = targetProgress.getOrDefault(targetId, 0) + amount
    }

    fun getProgress(questId: String, objectiveType: ObjectiveType, targetId: String): Int {
        return questProgress[questId]?.get(objectiveType)?.get(targetId) ?: 0
    }

    fun resetQuest(questId: String) {
        questProgress.remove(questId)
    }

    fun getAllNpcs(): List<io.github.hnchengzong.dragonquest.model.npc.NpcWithComponents> {
        return NpcData.allNpcs
    }
}
