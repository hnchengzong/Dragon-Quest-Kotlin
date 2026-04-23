package io.github.hnchengzong.dragonquest.model.boss

import kotlinx.serialization.Serializable

@Serializable
data class BossProgress(
    val defeatedBosses: MutableSet<String> = mutableSetOf()
) {
    constructor(defeatedList: List<String>) : this(defeatedList.toMutableSet())
    
    fun isDefeated(bossId: String): Boolean = bossId in defeatedBosses
    
    fun markDefeated(bossId: String) {
        defeatedBosses.add(bossId)
    }
}