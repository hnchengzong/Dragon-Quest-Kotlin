package io.github.hnchengzong.dragonquest.battle.action

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import io.github.hnchengzong.dragonquest.battle.BattleState
import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.battle.display.BattleDisplay

object BattleActions {

    fun handleAttackAction(player: Player, target: Enemy, pState: BattleState) {
        val weapon = player.getEquippedWeapon()
        val elementType = weapon?.elementType ?: ElementType.PHYSICAL
        val totalAttack = pState.calculator.calculateTotalAttack(player.attack, player.intelligence, elementType)
        
        val lifeSteal = weapon?.effectComponent?.lifeSteal ?: 0.0

        repeat(pState.extraAttacks.coerceAtLeast(1)) { attackIndex ->
            if (!target.isAlive) return

            val damageResult = pState.calculator.calculateDamage(totalAttack, target.defense, elementType)
            target.currentHp = maxOf(0, target.currentHp - damageResult.damage)

            var actualDamage = damageResult.damage
            
            if (lifeSteal > 0 && damageResult.damage > 0) {
                val healAmount = (damageResult.damage * lifeSteal).toInt().coerceAtLeast(1)
                player.hp = minOf(player.hpMax, player.hp + healAmount)
                println("  →吸血回复$healAmount HP")
            }

            val critText = if (damageResult.isCritical) "★暴击" else ""
            val multiText = if (pState.extraAttacks > 1) "[${attackIndex + 1}/${pState.extraAttacks}]" else ""
            println("⚔攻击→${target.name}-${actualDamage}${critText}${multiText}")
            println("  [${target.name} HP:${target.currentHp}/${target.maxHp}]")

            damageResult.appliedEffects.forEach { effect ->
                println("  →附加${BattleDisplay.getStatusEffectName(effect.type)}效果！")
            }
            
            Thread.sleep(500)
        }
    }

    fun handleDefendAction(pState: BattleState) {
        pState.defendRounds = 1
        println("🛡防御姿态（本回合防御力×2.5）")
    }

    fun handleDodgeAction(player: Player, enemies: List<Enemy>, pState: BattleState) {
        val aliveEnemies = enemies.filter { it.isAlive }
        if (aliveEnemies.isEmpty()) return

        val avgTotalStats = aliveEnemies
            .map { it.agility + it.attack + it.defense + it.intelligence }
            .average()

        if (avgTotalStats == 0.0) {
            pState.dodgeBonus = 0.5
            println("💨闪避姿态（闪避率50%）")
            return
        }

        val baseChance = player.agility.toDouble() / avgTotalStats
        val enhancedChance = (baseChance * 2).coerceAtMost(0.9)

        pState.dodgeBonus = enhancedChance
        println("💨闪避姿态（闪避率${(enhancedChance * 100).toInt()}%）")
    }

    fun handleSkipAction() {
        println("⏸ 跳过回合")
    }
}