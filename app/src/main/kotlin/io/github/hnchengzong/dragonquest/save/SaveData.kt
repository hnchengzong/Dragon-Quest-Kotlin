package io.github.hnchengzong.dragonquest.save

import kotlinx.serialization.Serializable
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Serializable
data class SaveData(
    val playerName: String,
    val level: Int,
    val hp: Int,
    val hpMax: Int,
    val mp: Int,
    val mpMax: Int,
    val attack: Int,
    val defense: Int,
    val intelligence: Int,
    val agility: Int,
    val experience: Int,
    val money: Int,
    val currentAreaId: String,
    val saveTime: String = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
    val playTimeSeconds: Long = 0,
    val defeatedBosses: List<String> = emptyList(),
    val completedQuests: List<String> = emptyList(),
    val completedEvents: List<String> = emptyList(),

    val equippedItems: Map<String, String> = emptyMap(),
    val inventoryItems: List<String> = emptyList(),
    val inventoryEquipables: List<String> = emptyList()
)