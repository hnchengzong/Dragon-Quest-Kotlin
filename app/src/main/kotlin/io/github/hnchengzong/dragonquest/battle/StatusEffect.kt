package io.github.hnchengzong.dragonquest.battle

enum class StatusEffectType {
    BURN,
    POISON,
    FREEZE,
    STUN,
    WEAKNESS,
    REQUIEM
}

data class StatusEffect(
    val type: StatusEffectType,
    val duration: Int,
    val power: Int = 0
) {
    fun tick(): StatusEffect? {
        return if (duration > 1) {
            copy(duration = duration - 1)
        } else {
            null
        }
    }
}
