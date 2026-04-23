package io.github.hnchengzong.dragonquest.model.player

fun Player.printStatus() {
    val calc = PlayerCalculator
    println("━━━━━━━━━━━━━━ $name 的状态 ━━━━━━━━━━━━━━")
    println("等级：$level")
    println("生命：$hp / $hpMax")
    println("魔力：$mp / $mpMax")
    println("攻击力：$attack (总: ${calc.totalAttack(this)})")
    println("防御力：$defense (总: ${calc.totalDefense(this)})")
    println("智力：$intelligence")
    println("敏捷：$agility")
    println("持有金币：$money")
    println("经验：$experience / ${calc.expForNextLevel(this)}")

    printEquipment()
    printSkills()
    printStatuses()

    println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n")
}

private fun Player.printEquipment() {
    val allEquip = equipmentManager.getAllEquipment()
    if (allEquip.isEmpty()) {
        println("装备：无")
        return
    }

    println("装备：")
    allEquip.forEach { (type, items) ->
        val itemsStr = items.joinToString(", ") { item ->
            when (item) {
                is io.github.hnchengzong.dragonquest.equip.weapon.Weapon -> item.name
                else -> item.toString()
            }
        }
        println("  ${type.displayName}: $itemsStr")
    }
}

private fun Player.printSkills() {
    if (skills.isEmpty()) {
        println("技能：无")
        return
    }

    println("技能：")
    skills.forEach { skill ->
        val cooldown = skillCooldownManager.getCooldown(skill.name)
        val cooldownStr = if (cooldown > 0) " (CD: $cooldown)" else ""
        val mpStr = if (skill.mpCost > 0) " [MP:${skill.mpCost}]" else ""
        println("  - ${skill.name}$mpStr$cooldownStr")
    }
}

private fun Player.printStatuses() {
    if (statuses.isEmpty()) {
        println("状态：无")
        return
    }

    println("状态：")
    statuses.getActiveStatuses().forEach { (effect, instance) ->
        println("  ${effect.displayName} (剩余${instance.remainingTurns}回合)")
    }
}
