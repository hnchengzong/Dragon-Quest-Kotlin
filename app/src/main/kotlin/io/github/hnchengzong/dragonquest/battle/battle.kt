package io.github.hnchengzong.dragonquest.battle

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.player.getTotalElementalResistance
import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import io.github.hnchengzong.dragonquest.ui.battle.BattleSkillMenu
import io.github.hnchengzong.dragonquest.ui.battle.BattleItemMenu
import io.github.hnchengzong.dragonquest.equip.item.ConsumableItem
import io.github.hnchengzong.dragonquest.equip.item.ItemUsage
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor
import io.github.hnchengzong.dragonquest.battle.display.BattleDisplay
import io.github.hnchengzong.dragonquest.battle.action.BattleActions
import io.github.hnchengzong.dragonquest.model.player.skill.SkillType
import io.github.hnchengzong.dragonquest.model.player.skill.Skill
import io.github.hnchengzong.dragonquest.config.GameSkills
import io.github.hnchengzong.dragonquest.config.GameConstants
import io.github.hnchengzong.dragonquest.util.Input
import kotlin.random.Random

enum class BattleAction(val key: Int, val description: String) {
    RUN(0, "逃跑"),
    ATTACK(1, "攻击"),
    DEFEND(2, "防御（防御力×2.5）"),
    DODGE(3, "闪避（提升闪避率）"),
    SKILL(4, "技能"),
    MAGIC(5, "魔法"),
    ITEM(6, "道具"),
    SKIP(7, "跳过回合");

    companion object {
        fun fromKey(key: Int): BattleAction? = values().find { it.key == key }
    }
}

enum class BattleResult {
    VICTORY,
    DEFEAT,
    ESCAPED,
    INVALID_ACTION
}

object BattleSystem {


    fun startBattle(player: Player, enemies: List<Enemy>): BattleResult {
        if (enemies.isEmpty()) return BattleResult.VICTORY

        BattleDisplay.printBattleStart(enemies)

        val pState = BattleState()
        val eStates = enemies.associateWith { BattleState() }

        initResistances(player, pState.calculator)
        initEquipmentEffects(player, pState)

        enemies.forEach { enemy ->
            eStates[enemy]?.let { initState ->
                initEnemyResistances(enemy, initState.calculator)
            }
        }

        var round = 1

        while (enemies.any { it.isAlive } && (player.hp > 0 || pState.hasRequiem())) {
            BattleDisplay.displayRoundInfo(round)
            BattleDisplay.displayBattleStatus(player, enemies, pState)

            handlePlayerTurn(player, enemies, pState, eStates)?.let { return it }

            checkBattleEnd(enemies, player, pState)?.let { return it }

            handleEnemyTurn(enemies, player, pState, eStates)

            checkBattleEnd(enemies, player, pState)?.let { return it }

            pState.startTurn()
            eStates.values.forEach { it.startTurn() }

            applyStatusDamageToPlayer(player, pState.calculator)
            applyEquipmentRegen(player)

            enemies.forEach { enemy ->
                eStates[enemy]?.calculator?.let { calc ->
                    applyStatusDamageToEnemy(enemy, calc)
                }
            }

            player.tickBattleCooldowns()

            round++
        }

        val result = determineFinalResult(enemies)

        if (result == BattleResult.VICTORY || result == BattleResult.ESCAPED) {
            player.afterBattle()
        }

        return result
    }

    private fun initResistances(player: Player, calc: BattleCalculator) {
        ElementType.values().forEach { element ->
            calc.setResistance(element, player.getTotalElementalResistance(element))
        }
    }

    private fun initEquipmentEffects(player: Player, pState: BattleState) {
        var extraActions = 1  // 默认1次行动，动数。
        var extraAttacks = 1  // 默认1次攻击，选择攻击时攻击的次数。

        val weapon = player.getEquippedWeapon()
        weapon?.effectComponent?.let { effect ->
            extraActions += effect.extraActions
            extraAttacks += effect.extraAttacks
        }

        player.equipmentManager.getAllEquipment().values.flatten().forEach { item ->
            when (item) {
                is Weapon -> {
                    item.effectComponent?.let { effect ->
                    }
                }

                is Armor -> {
                    item.effectComponent?.let { effect ->
                        if (effect.dodgeRate > 0) {
                            pState.dodgeBonus = (pState.dodgeBonus + effect.dodgeRate).coerceAtMost(0.95)
                        }
                    }
                }
            }
        }

        pState.extraActions = extraActions
        pState.extraAttacks = extraAttacks
    }

    private fun applyEquipmentRegen(player: Player) {
        player.equipmentManager.getAllEquipment().values.flatten().forEach { item ->
            when (item) {
                is Weapon -> {
                    item.effectComponent?.let { effect ->
                        if (effect.hpRegen > 0) {
                            player.hp = minOf(player.hpMax, player.hp + effect.hpRegen)
                        }
                        if (effect.manaRegen > 0) {
                            player.mp = minOf(player.mpMax, player.mp + effect.manaRegen)
                        }
                    }
                }

                is Armor -> {
                    item.effectComponent?.let { effect ->
                        if (effect.hpRegen > 0) {
                            player.hp = minOf(player.hpMax, player.hp + effect.hpRegen)
                        }
                        if (effect.manaRegen > 0) {
                            player.mp = minOf(player.mpMax, player.mp + effect.manaRegen)
                        }
                    }
                }
            }
        }
    }

    private fun initEnemyResistances(enemy: Enemy, calc: BattleCalculator) {
        ElementType.values().forEach { element ->
            calc.setResistance(element, enemy.getResistance(element))
        }
    }

    private fun determineFirstTurn(player: Player, enemy: Enemy): Boolean {
        val playerCalc = BattleCalculator()
        return playerCalc.determineInitiative(player.agility, enemy.agility)
    }

    private fun applyStatusDamageToPlayer(player: Player, calc: BattleCalculator) {
        calc.activeStatusEffects().forEach { effect ->
            val damage = calc.calculateStatusDamage(effect)
            if (damage > 0) {
                player.hp = maxOf(0, player.hp - damage)
                println("${BattleDisplay.getStatusEffectName(effect.type)}造成${damage}伤害！剩余HP:${player.hp}/${player.hpMax}")
            }
        }
    }

    private fun applyStatusDamageToEnemy(enemy: Enemy, calc: BattleCalculator) {
        calc.activeStatusEffects().forEach { effect ->
            val damage = calc.calculateStatusDamage(effect)
            if (damage > 0) {
                enemy.currentHp = maxOf(0, enemy.currentHp - damage)
                println("${BattleDisplay.getStatusEffectName(effect.type)}对${enemy.name}造成${damage}伤害！剩余HP:${enemy.currentHp}/${enemy.maxHp}")
            }
        }
    }

    private fun handlePlayerTurn(
        player: Player,
        enemies: List<Enemy>,
        pState: BattleState,
        eStates: Map<Enemy, BattleState>
    ): BattleResult? {
        if (player.hp <= 0 && !pState.hasRequiem()) return null
        if (pState.isControlled()) {
            println("你被控制了，无法行动！")
            return null
        }

        repeat(pState.extraActions) { actionIndex ->
            if (player.hp <= 0 && !pState.hasRequiem()) return null
            if (enemies.none { it.isAlive }) return null

            if (actionIndex > 0) {
                println("\n>>> 额外行动 $actionIndex <<<")
            }

            while (true) {
                val action = getPlayerAction()
                when (val result = handlePlayerAction(action, player, enemies, pState, eStates)) {
                    BattleResult.INVALID_ACTION -> {
                        continue
                    }

                    null -> {
                        break
                    }

                    else -> {
                        return result
                    }
                }
            }
        }

        return null
    }

    private fun handlePlayerAction(
        action: BattleAction?,
        player: Player,
        enemies: List<Enemy>,
        pState: BattleState,
        eStates: Map<Enemy, BattleState>
    ): BattleResult? {
        when (action) {
            BattleAction.RUN -> return handleRunAction(player, enemies)
            BattleAction.ATTACK -> handleAttackAction(player, enemies, pState)
            BattleAction.DEFEND -> handleDefendAction(pState)
            BattleAction.DODGE -> handleDodgeAction(player, enemies, pState)
            BattleAction.SKILL -> handleSkillAction(player, enemies, pState, eStates)
            BattleAction.MAGIC -> handleSkillAction(player, enemies, pState, eStates)
            BattleAction.ITEM -> handleItemAction(player, enemies)
            BattleAction.SKIP -> handleSkipAction()
            null -> {
                println("无效的选择！")
                return BattleResult.INVALID_ACTION
            }
        }
        return null
    }

    private fun handleRunAction(player: Player, enemies: List<Enemy>): BattleResult? {
        val escapeChance = calculateEscapeChance(player, enemies.first { it.isAlive })
        val success = Random.nextDouble() < escapeChance

        if (success) {
            println("✓逃跑成功！")
            return BattleResult.ESCAPED
        } else {
            println("✗逃跑失败")
            return null
        }
    }

    private fun calculateEscapeChance(player: Player, enemy: Enemy): Double {
        val baseChance = 0.3
        val agilityFactor = (player.agility - enemy.agility) / 100.0
        var chance = (baseChance + agilityFactor).coerceIn(0.1, 0.9)
        if (enemy.currentHp.toDouble() / enemy.maxHp < 0.3) chance += 0.2
        return chance.coerceAtMost(0.95)
    }

    private fun selectTarget(enemies: List<Enemy>): Enemy? {
        val aliveEnemies = enemies.filter { it.isAlive }
        if (aliveEnemies.isEmpty()) return null

        while (true) {
            println("\n选择目标：")
            aliveEnemies.forEachIndexed { index, enemy ->
                println("  ${index + 1} - ${enemy.name} (HP: ${enemy.currentHp}/${enemy.maxHp})")
            }
            println("  0 - 返回")
            print("选择目标编号: ")

            val input = Input.readInt() ?: continue

            if (input == 0) return null

            if (input in 1..aliveEnemies.size) {
                return aliveEnemies[input - 1]
            }

            println("无效的目标选择，请重新选择！")
        }
    }

    private fun handleAttackAction(player: Player, enemies: List<Enemy>, pState: BattleState) {
        val target = selectTarget(enemies) ?: return
        BattleActions.handleAttackAction(player, target, pState)
    }

    private fun handleDefendAction(pState: BattleState) {
        BattleActions.handleDefendAction(pState)
    }

    private fun handleDodgeAction(player: Player, enemies: List<Enemy>, pState: BattleState) {
        BattleActions.handleDodgeAction(player, enemies, pState)
    }

    private fun handleSkillAction(
        player: Player,
        enemies: List<Enemy>,
        playerState: BattleState,
        eStates: Map<Enemy, BattleState>
    ) {
        val target = selectTarget(enemies) ?: return

        val skillMenu = BattleSkillMenu(player, target)
        val skillIndex = skillMenu.selectSkill() ?: return

        val skill = player.skills.getOrNull(skillIndex) ?: run {
            println("无效的技能选择！")
            return
        }

        if (!player.skillCooldownManager.isReady(skill.name)) {
            println("技能 ${skill.name} 还在冷却中！")
            return
        }

        if (player.mp < skill.mpCost) {
            println("MP不足！")
            return
        }

        player.mp -= skill.mpCost
        player.skillCooldownManager.setCooldown(skill.name, skill.cooldown)

        when (skill.type) {
            SkillType.PHYSICAL -> {
                val baseDamage = if (skill.damageMultiplier > 0) {
                    (player.attack * skill.damageMultiplier).toInt() + skill.damage
                } else {
                    skill.damage
                }
                val totalAttack =
                    playerState.calculator.calculateTotalAttack(baseDamage, player.intelligence, ElementType.PHYSICAL)
                val damageResult =
                    playerState.calculator.calculateDamage(totalAttack, target.defense, ElementType.PHYSICAL)

                target.currentHp = maxOf(0, target.currentHp - damageResult.damage)

                val critText = if (damageResult.isCritical) "★暴击" else ""
                println("⚔${skill.name}→${target.name}-${damageResult.damage}${critText}")
                println("  [${target.name} HP:${target.currentHp}/${target.maxHp}]")

                if (skill.hasStunEffect) {
                    eStates[target]?.calculator?.addStatusEffect(StatusEffect(StatusEffectType.STUN, duration = 2))
                    println("  →附加眩晕效果（2回合）！")
                }
            }

            SkillType.MAGIC -> {
                val baseDamage = if (skill.damageMultiplier > 0) {
                    (player.attack * skill.damageMultiplier).toInt() + skill.damage
                } else {
                    skill.damage
                }
                val totalAttack =
                    playerState.calculator.calculateTotalAttack(baseDamage, player.intelligence, ElementType.MAGIC)
                val damageResult =
                    playerState.calculator.calculateDamage(totalAttack, target.defense, ElementType.MAGIC)

                target.currentHp = maxOf(0, target.currentHp - damageResult.damage)

                val critText = if (damageResult.isCritical) "★暴击" else ""
                println("✨${skill.name}→${target.name}-${damageResult.damage}${critText}")
                println("  [${target.name} HP:${target.currentHp}/${target.maxHp}]")
            }

            SkillType.SUPPORT -> {
                if (skill.healAmount > 0) {
                    player.hp = minOf(player.hpMax, player.hp + skill.healAmount)
                    println("💚${skill.name}+HP:${skill.healAmount}")
                    println("  [你 HP:${player.hp}/${player.hpMax}]")
                } else {
                    GameSkills.applySkillEffect(skill, playerState)
                    println("💫${skill.name} ${skill.description}")
                }
            }
        }
    }

    private fun handleItemAction(player: Player, enemies: List<Enemy>) {
        val itemMenu = BattleItemMenu(player, enemies.first { it.isAlive })
        val itemIndex = itemMenu.selectCombatItem() ?: return

        val inventory = player.inventory
        val allItems = inventory.getAllItems()
        val combatItems = allItems.filterKeys { item ->
            item is ConsumableItem && (item.usage == ItemUsage.COMBAT_ONLY || item.usage == ItemUsage.BOTH)
        }

        val selectedItem = combatItems.keys.toList()[itemIndex] as ConsumableItem
        inventory.removeItem(selectedItem)

        when {
            selectedItem.healHp > 0 -> {
                player.hp = minOf(player.hpMax, player.hp + selectedItem.healHp)
                println("使用了 ${selectedItem.name}！恢复了 ${selectedItem.healHp} 点HP！")
            }

            selectedItem.healMp > 0 -> {
                player.mp = minOf(player.mpMax, player.mp + selectedItem.healMp)
                println("使用了 ${selectedItem.name}！恢复了 ${selectedItem.healMp} 点MP！")
            }

            selectedItem.cureStatus -> {
                println("使用了 ${selectedItem.name}！解除了异常状态！")
            }

            else -> {
                println("使用了 ${selectedItem.name}！")
            }
        }
    }

    private fun handleSkipAction() {
        BattleActions.handleSkipAction()
    }

    private fun handleEnemyTurn(
        enemies: List<Enemy>,
        player: Player,
        pState: BattleState,
        eStates: Map<Enemy, BattleState>
    ) {
        val aliveEnemies = enemies.filter { it.isAlive }
        if (aliveEnemies.isEmpty()) return

        for (enemy in aliveEnemies) {
            val eState = eStates[enemy] ?: BattleState()

            if (eState.isControlled()) {
                println("${enemy.name} 被控制，无法行动！")
                continue
            }

            if (enemy.skills.isNotEmpty() && enemy.currentMp > 0) {
                val availableSkills = enemy.skills.filter { enemy.currentMp >= it.mpCost }
                if (availableSkills.isNotEmpty() && Random.nextDouble() < GameConstants.Battle.ENEMY_SKILL_USE_CHANCE) {
                    val skill = availableSkills.random()
                    if (enemy.useMp(skill.mpCost)) {
                        executeEnemySkill(enemy, player, pState, eState, skill)
                        continue
                    }
                }
            }

            executeEnemyNormalAttack(enemy, player, pState, eState)
        }
    }

    private fun executeEnemySkill(
        enemy: Enemy,
        player: Player,
        pState: BattleState,
        eState: BattleState,
        skill: Skill
    ) {
        if (pState.shouldDodge()) {
            println("💨你闪避了${enemy.name}的${skill.name}！")
            Thread.sleep(500)
            return
        }

        val elementType = when (skill.type) {
            SkillType.MAGIC -> ElementType.MAGIC
            else -> ElementType.PHYSICAL
        }

        val totalAttack = eState.calculator.calculateTotalAttack(
            skill.damage,
            enemy.intelligence,
            elementType
        )

        val effectiveDefense = eState.getEffectiveDefense(player.defense)
        val damageResult = eState.calculator.calculateDamage(totalAttack, effectiveDefense, elementType)

        player.hp -= damageResult.damage

        val critText = if (damageResult.isCritical) "★暴击" else ""
        println("⚔${enemy.name}使用${skill.name}→你-${damageResult.damage}${critText}")
        println("  [你 HP:${player.hp}/${player.hpMax}]")
        Thread.sleep(500)
    }

    private fun executeEnemyNormalAttack(enemy: Enemy, player: Player, pState: BattleState, eState: BattleState) {
        if (pState.shouldDodge()) {
            println("💨你闪避了${enemy.name}的攻击！")
            Thread.sleep(500)
            return
        }

        val totalAttack = eState.calculator.calculateTotalAttack(enemy.attack, enemy.intelligence, ElementType.PHYSICAL)

        val effectiveDefense = eState.getEffectiveDefense(player.defense)
        val damageResult = eState.calculator.calculateDamage(totalAttack, effectiveDefense, ElementType.PHYSICAL)

        player.hp -= damageResult.damage

        val critText = if (damageResult.isCritical) "★暴击" else ""
        println("⚔${enemy.name}攻击→你-${damageResult.damage}${critText}")
        println("  [你 HP:${player.hp}/${player.hpMax}]")
        Thread.sleep(500)
    }

    private fun checkBattleEnd(enemies: List<Enemy>, player: Player, pState: BattleState): BattleResult? {
        val aliveEnemies = enemies.filter { it.isAlive }

        if (aliveEnemies.isEmpty()) {
            val totalExp = enemies.sumOf { it.gainExp }
            val totalMoney = enemies.sumOf { it.gainMoney }

            println("\n✓胜利! 获得EXP:$totalExp 金币:$totalMoney")
            player.experience += totalExp
            player.money += totalMoney

            return BattleResult.VICTORY
        }

        if (player.hp <= 0 && !pState.hasRequiem()) {
            println("\n✗失败...")
            return BattleResult.DEFEAT
        }

        if (player.hp <= 0 && pState.hasRequiem()) {
            println("\n镇魂曲保护着你，你暂时不会死亡！")
        }

        return null
    }

    private fun getPlayerAction(): BattleAction? {
        println("\n请选择行动：")
        BattleAction.values().forEach { action ->
            println("  ${action.key} - ${action.description}")
        }
        print("你的选择: ")

        val key = Input.readInt() ?: return null
        return BattleAction.fromKey(key)
    }

    private fun determineFinalResult(enemies: List<Enemy>): BattleResult {
        return if (enemies.any { it.isAlive }) BattleResult.DEFEAT else BattleResult.VICTORY
    }
}