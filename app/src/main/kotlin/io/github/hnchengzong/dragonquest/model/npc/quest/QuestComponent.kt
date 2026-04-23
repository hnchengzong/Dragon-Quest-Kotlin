package io.github.hnchengzong.dragonquest.model.npc.quest

import io.github.hnchengzong.dragonquest.model.player.Player

enum class ObjectiveType {
    KILL_ENEMY,
    COLLECT_ITEM,
    TALK_TO_NPC,
    REACH_LOCATION,
    DEFEAT_BOSS
}

data class QuestObjective(
    val type: ObjectiveType,
    val targetId: String,
    val targetName: String,
    val requiredAmount: Int = 1,
    var currentAmount: Int = 0
) {
    fun isCompleted() = currentAmount >= requiredAmount
    
    fun getProgressText() = "进度: $currentAmount/$requiredAmount"
    
    fun addProgress(amount: Int = 1) {
        currentAmount = minOf(currentAmount + amount, requiredAmount)
    }
}

data class Quest(
    val id: String,
    val title: String,
    val description: String,
    val objectives: List<QuestObjective> = emptyList(),
    val rewardGold: Int = 0,
    val rewardExp: Int = 0,
) {
    fun isAllObjectivesCompleted() = objectives.all { it.isCompleted() }
    
    fun getOverallProgress(): String {
        if (objectives.isEmpty()) return "已完成"
        val completed = objectives.count { it.isCompleted() }
        return "$completed/${objectives.size} 目标完成"
    }
}

class QuestComponent(
    private val availableQuests: List<Quest>
) {
    private val activeQuests = mutableMapOf<String, MutableList<QuestObjective>>()
    private val completedQuests = mutableSetOf<String>()

    fun getActiveQuests() = availableQuests.filter { it.id in activeQuests.keys && it.id !in completedQuests }

    fun getCompletedQuests() = availableQuests.filter { it.id in completedQuests }

    fun getAvailableQuests() = availableQuests.filter { it.id !in activeQuests.keys && it.id !in completedQuests }
    
    fun getQuestProgress(questId: String): List<QuestObjective>? {
        return activeQuests[questId]
    }

    fun acceptQuest(questId: String): Boolean {
        val quest = availableQuests.find { it.id == questId } ?: return false

        if (questId in activeQuests.keys || questId in completedQuests) {
            println("已经接受或完成过此任务")
            return false
        }

        activeQuests[questId] = quest.objectives.map { obj ->
            QuestObjective(obj.type, obj.targetId, obj.targetName, obj.requiredAmount, 0)
        }.toMutableList()
        
        println("\n接受了任务：${quest.title}")
        println("目标：${quest.description}")
        if (quest.objectives.isNotEmpty()) {
            println("\n任务目标：")
            quest.objectives.forEachIndexed { index, obj ->
                println("  ${index + 1}. ${obj.targetName} x${obj.requiredAmount}")
            }
        }
        println("奖励：${quest.rewardGold} 金币，${quest.rewardExp} 经验")
        return true
    }

    fun completeQuest(questId: String, player: Player): Boolean {
        if (questId !in activeQuests.keys) {
            println("未接受此任务")
            return false
        }

        val quest = availableQuests.find { it.id == questId } ?: return false
        
        val objectives = activeQuests[questId] ?: return false
        
        if (objectives.isEmpty()) {
            println("\n该任务没有目标，无法完成")
            return false
        }
        
        val allCompleted = objectives.all { obj ->
            when (obj.type) {
                ObjectiveType.COLLECT_ITEM -> {
                    val progress = QuestManager.getProgress(questId, obj.type, obj.targetId)
                    progress >= obj.requiredAmount
                }
                else -> obj.isCompleted()
            }
        }
        
        if (!allCompleted) {
            println("\n任务尚未完成！")
            println("当前进度：")
            objectives.forEach { obj ->
                val status = if (obj.isCompleted()) "✓" else "✗"
                val currentProgress = when (obj.type) {
                    ObjectiveType.COLLECT_ITEM -> QuestManager.getProgress(questId, obj.type, obj.targetId)
                    else -> obj.currentAmount
                }
                println("  $status ${obj.targetName}: $currentProgress/${obj.requiredAmount}")
            }
            return false
        }

        completedQuests.add(questId)
        activeQuests.remove(questId)
        QuestManager.resetQuest(questId)

        player.money += quest.rewardGold
        player.experience += quest.rewardExp

        println("\n完成任务：${quest.title}")
        println("获得 ${quest.rewardGold} 金币和 ${quest.rewardExp} 经验！")

        player.checkLevelUp()
        return true
    }
    
    fun updateQuestProgress(questId: String, objectiveType: ObjectiveType, targetId: String, amount: Int = 1) {
        val objectives = activeQuests[questId] ?: return
        
        objectives.forEach { obj ->
            if (obj.type == objectiveType && obj.targetId == targetId && !obj.isCompleted()) {
                when (obj.type) {
                    ObjectiveType.COLLECT_ITEM -> {
                        QuestManager.updateProgress(questId, objectiveType, targetId, amount)
                        val progress = QuestManager.getProgress(questId, objectiveType, targetId)
                        println("\n任务进度更新：${obj.targetName} $progress/${obj.requiredAmount}")
                        
                        if (progress >= obj.requiredAmount) {
                            println("✓ 目标完成：${obj.targetName}")
                        }
                    }
                    else -> {
                        obj.addProgress(amount)
                        println("\n任务进度更新：${obj.targetName} ${obj.getProgressText()}")
                        
                        if (obj.isCompleted()) {
                            println("✓ 目标完成：${obj.targetName}")
                        }
                    }
                }
            }
        }
    }

    fun hasAcceptedQuest(questId: String) = questId in activeQuests.keys

    fun hasCompletedQuest(questId: String) = questId in completedQuests
}