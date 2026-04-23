package io.github.hnchengzong.dragonquest.model.player

import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.armor.Armor
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.model.player.inventory.Inventory
import io.github.hnchengzong.dragonquest.model.player.equipment.Equipment
import io.github.hnchengzong.dragonquest.model.player.status.StatusManager
import io.github.hnchengzong.dragonquest.model.player.skill.Skill
import io.github.hnchengzong.dragonquest.model.player.skill.Cooldowns

class Player(
    val name: String,
    level: Int = 1,
    hp: Int = 120,
    hpMax: Int = 120,
    mp: Int = 50,
    mpMax: Int = 50,
    attack: Int = 12,
    defense: Int = 5,
    intelligence: Int = 5,
    agility: Int = 5,
    experience: Int = 0,
    money: Int = 100,
) {

    var level: Int = level
        set(value) {
            field = value.coerceIn(1, 999)
        }

    var hp: Int = hp
        set(value) {
            field = value.coerceIn(0, hpMax)
        }

    var hpMax: Int = hpMax
        set(value) {
            field = value.coerceIn(1, 999999)
        }

    var mp: Int = mp
        set(value) {
            field = value.coerceIn(0, mpMax)
        }

    var mpMax: Int = mpMax
        set(value) {
            field = value.coerceIn(0, 99999)
        }

    var attack: Int = attack
        set(value) {
            field = value.coerceIn(0, 99999)
        }

    var defense: Int = defense
        set(value) {
            field = value.coerceIn(0, 99999)
        }

    var intelligence: Int = intelligence
        set(value) {
            field = value.coerceIn(0, 99999)
        }

    var agility: Int = agility
        set(value) {
            field = value.coerceIn(0, 99999)
        }

    var experience: Int = experience
        set(value) {
            field = value.coerceIn(0, 9999999)
            checkAndLevelUp()
        }

    var money: Int = money
        set(value) {
            field = value.coerceIn(0, 999999)
        }

    val inventory = Inventory()
    val equipmentManager = Equipment()
    val statuses = StatusManager()
    val skillCooldownManager = Cooldowns()
    val skills = mutableListOf<Skill>()

    fun learnSkill(skill: Skill) {
        if (!skills.contains(skill)) {
            skills.add(skill)
            println("学会了技能：${skill.name}！")
        }
    }

    fun levelUp() {
        level++
        hpMax += 25
        hp += 25
        mpMax += 10
        mp += 10
        attack += 5
        defense += 3
        intelligence += 2
        agility += 2
    }

    private fun checkAndLevelUp() {
        val startLevel = level
        while (PlayerCalculator.canLevelUp(this)) {
            levelUp()
        }
        val endLevel = level
        if (endLevel > startLevel) {
            println("\n✨ 等级从 $startLevel 提升至 $endLevel！")
            printStatus()
        }
    }

    fun checkLevelUp() {
        checkAndLevelUp()
    }

    fun equipItem(item: Any): Boolean {
        val result = equipmentManager.equip(item, inventory)
        if (result) {
            when (item) {
                is Weapon -> println("${item.name} 装备成功！")
                else -> println("装备成功！")
            }
        }
        return result
    }

    fun unequipItem(type: EquipType): Boolean {
        val result = equipmentManager.unequip(type)

        if (result != null) {
            when (result) {
                is io.github.hnchengzong.dragonquest.equip.weapon.Weapon,
                is io.github.hnchengzong.dragonquest.equip.armor.Armor -> {
                    inventory.addEquipable(result)
                }
            }
            println("已卸下 ${type.displayName}")
            return true
        }
        
        println("该位置没有装备")
        return false
    }

    fun unequipRing(index: Int): Boolean {
        val result = equipmentManager.unequipRing(index)

        if (result != null) {
            when (result) {
                is Weapon,
                is Armor -> {
                    inventory.addEquipable(result)
                }
            }
            println("已卸下戒指")
            return true
        }
        
        println("无效的戒指索引")
        return false
    }

    fun getEquippedWeapon(): Weapon? {
        return equipmentManager.getEquippedWeapon()
    }

    fun afterBattle() {
        statuses.clearCombatOnly()
        skillCooldownManager.clear()
    }

    fun tickBattleCooldowns() {
        skillCooldownManager.tickAll()
    }
}