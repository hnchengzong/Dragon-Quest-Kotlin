package io.github.hnchengzong.dragonquest.model.player.status

enum class StatusEffect(val displayName: String, val isCombatOnly: Boolean) {
    POISONED("中毒", false),
    STUNNED("眩晕", true),
    SLEEP("睡眠", true),
    CONFUSED("混乱", true),
    BERSERK("狂暴", true),
    CURSED("诅咒", false),
}

data class StatusInstance(
    val effect: StatusEffect,
    var remainingTurns: Int,
    val potency: Int = 1
) {
    fun tick(): Boolean {
        remainingTurns--
        return remainingTurns <= 0
    }
}

class StatusManager {
    private val activeStatuses = mutableMapOf<StatusEffect, StatusInstance>()

    fun addStatus(effect: StatusEffect, turns: Int, potency: Int = 1) {
        activeStatuses[effect] = StatusInstance(effect, turns, potency)
    }

    fun removeStatus(effect: StatusEffect) {
        activeStatuses.remove(effect)
    }

    fun hasStatus(effect: StatusEffect): Boolean {
        return activeStatuses.containsKey(effect)
    }

    fun getStatus(effect: StatusEffect): StatusInstance? {
        return activeStatuses[effect]
    }

    fun tickAll(): List<StatusEffect> {
        val expired = mutableListOf<StatusEffect>()
        activeStatuses.forEach { (effect, instance) ->
            if (instance.tick()) {
                expired.add(effect)
            }
        }
        expired.forEach { activeStatuses.remove(it) }
        return expired
    }

    fun clearCombatOnly() {
        activeStatuses.entries.removeAll { it.value.effect.isCombatOnly }
    }

    fun getActiveStatuses(): Map<StatusEffect, StatusInstance> {
        return activeStatuses.toMap()
    }

    fun isEmpty(): Boolean {
        return activeStatuses.isEmpty()
    }
}
