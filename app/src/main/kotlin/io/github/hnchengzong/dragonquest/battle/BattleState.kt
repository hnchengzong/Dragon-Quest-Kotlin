package io.github.hnchengzong.dragonquest.battle

import kotlin.random.Random

class BattleState {
    var defendRounds: Int = 0
    var defenseBonusRounds: Int = 0
    var defenseBonusAmount: Int = 0
    var dodgeBonus: Double = 0.0
    var extraActions: Int = 1
    var extraAttacks: Int = 1
    val calculator = BattleCalculator()

    fun startTurn() {
        if (defendRounds > 0) defendRounds--
        if (defenseBonusRounds > 0) defenseBonusRounds--
        dodgeBonus = 0.0

        val expiredEffects = calculator.tickStatusEffects()
        expiredEffects.forEach { effect ->
            when (effect.type) {
                StatusEffectType.BURN -> println("灼烧效果消失了")
                StatusEffectType.POISON -> println("中毒效果消失了")
                StatusEffectType.FREEZE -> println("冻结效果消失了")
                StatusEffectType.STUN -> println("眩晕效果消失了")
                StatusEffectType.WEAKNESS -> println("虚弱效果消失了")
                StatusEffectType.REQUIEM -> println("镇魂曲效果消失了")
            }
        }
    }

    fun isControlled(): Boolean {
        return calculator.isStunnedOrFrozen()
    }

    fun getEffectiveDefense(baseDefense: Int): Int {
        var effectiveDef = baseDefense
        
        if (defendRounds > 0) {
            effectiveDef = (effectiveDef * 2.5).toInt()
        }
        
        if (defenseBonusRounds > 0) {
            effectiveDef += defenseBonusAmount
        }
        
        return effectiveDef
    }

    fun shouldDodge(): Boolean {
        if (dodgeBonus <= 0.0) return false
        return Random.nextDouble() < dodgeBonus
    }

    fun hasRequiem(): Boolean {
        return calculator.hasActiveEffect(StatusEffectType.REQUIEM)
    }
}