package io.github.hnchengzong.dragonquest.save

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor

object SaveConverter {

    fun playerToSaveData(
        player: Player, currentAreaId: String,
        defeatedBosses: List<String> = emptyList(),
        completedQuests: List<String> = emptyList(),
        completedEvents: List<String> = emptyList(),
        playTimeSeconds: Long = 0
    ): SaveData {

        val equippedItems = mutableMapOf<String, String>()
        player.equipmentManager.getAllEquipment().forEach { (type, items) ->
            items.forEach { item ->
                val key = when (item) {
                    is Weapon -> "weapon:${item.name}"
                    is Armor -> "armor:${type.name}:${item.name}"
                    else -> return@forEach
                }
                equippedItems[key] = getItemId(item)
            }
        }

        val inventoryItems = player.inventory.getAllItems().flatMap { (item, quantity) ->
            List(quantity) { getItemId(item) }
        }

        val inventoryEquipables = player.inventory.getEquipables().map { getItemId(it) }

        return SaveData(
            playerName = player.name,
            level = player.level,
            hp = player.hp,
            hpMax = player.hpMax,
            mp = player.mp,
            mpMax = player.mpMax,
            attack = player.attack,
            defense = player.defense,
            intelligence = player.intelligence,
            agility = player.agility,
            experience = player.experience,
            money = player.money,
            currentAreaId = currentAreaId,
            playTimeSeconds = playTimeSeconds,
            defeatedBosses = defeatedBosses,
            completedQuests = completedQuests,
            completedEvents = completedEvents,
            equippedItems = equippedItems,
            inventoryItems = inventoryItems,
            inventoryEquipables = inventoryEquipables
        )
    }

    fun saveDataToPlayer(saveData: SaveData): Player {
        val player = Player(saveData.playerName).apply {
            level = saveData.level
            hp = saveData.hp
            hpMax = saveData.hpMax
            mp = saveData.mp
            mpMax = saveData.mpMax
            attack = saveData.attack
            defense = saveData.defense
            intelligence = saveData.intelligence
            agility = saveData.agility
            experience = saveData.experience
            money = saveData.money
        }

        return player
    }

    private fun getItemId(item: Any): String {
        return when (item) {
            is Weapon -> item.name
            is Armor -> item.name
            is GameItem -> item.name
            else -> item.toString()
        }
    }
}