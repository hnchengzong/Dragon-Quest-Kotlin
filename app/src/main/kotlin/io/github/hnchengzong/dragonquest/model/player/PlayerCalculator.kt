package io.github.hnchengzong.dragonquest.model.player

import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.armor.Armor
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon

object PlayerCalculator {
    fun expForNextLevel(player: Player): Long {
        val level = player.level
        return (2.5 * (0.72 * level * level + 6 * level)).toLong()
    } // 升级公式，经验是积累的。

    fun totalAttack(player: Player): Int {
        var total = player.attack

        val weapon = player.getEquippedWeapon()
        if (weapon != null) {
            total += weapon.totalAttack
        }

        val rings = player.equipmentManager.getEquipment(EquipType.RING)
        rings.forEach { ring ->
            when (ring) {
                is Weapon -> total += ring.totalAttack
                is Armor -> total += ring.effectComponent?.extraAttack ?: 0
            }
        }

        return total.coerceAtLeast(0)
    }

    fun totalDefense(player: Player): Int {
        var total = player.defense

        val weapon = player.getEquippedWeapon()
        if (weapon != null) {
            total += weapon.totalDefense
        }

        val armors = player.equipmentManager.getEquipment(EquipType.HEADGEAR) +
                player.equipmentManager.getEquipment(EquipType.CHEST) +
                player.equipmentManager.getEquipment(EquipType.LEGS) +
                player.equipmentManager.getEquipment(EquipType.SHOES)

        armors.forEach { armor ->
            if (armor is Armor) {
                total += armor.totalDefense
            }
        }

        val rings = player.equipmentManager.getEquipment(EquipType.RING)
        rings.forEach { ring ->
            when (ring) {
                is Weapon -> total += ring.totalDefense
                is Armor -> total += ring.effectComponent?.extraDefense ?: 0
            }
        }

        return total
    }

    fun extraActions(player: Player): Int {
        var total = 1
        
        val rings = player.equipmentManager.getEquipment(EquipType.RING)
        rings.forEach { ring ->
            when (ring) {
                is Weapon -> total += ring.effectComponent?.extraActions ?: 0
                is Armor -> total += ring.effectComponent?.extraActions ?: 0
            }
        }
        
        return total.coerceAtLeast(1)
    }

    fun extraAttacks(player: Player): Int {
        var total = 1
        
        val weapon = player.getEquippedWeapon()
        if (weapon != null) {
            total += weapon.effectComponent?.extraAttacks ?: 0
        }
        
        val rings = player.equipmentManager.getEquipment(EquipType.RING)
        rings.forEach { ring ->
            when (ring) {
                is Weapon -> total += ring.effectComponent?.extraAttacks ?: 0
                is Armor -> total += ring.effectComponent?.extraAttacks ?: 0
            }
        }
        
        return total.coerceAtLeast(1)
    }

    fun canLevelUp(player: Player): Boolean {
        return (player.experience >= expForNextLevel(player))
    }

    fun addExperience(player: Player, experience: Int) {
        player.experience += experience
        if (canLevelUp(player)) {
            player.levelUp()
        }
    }
}