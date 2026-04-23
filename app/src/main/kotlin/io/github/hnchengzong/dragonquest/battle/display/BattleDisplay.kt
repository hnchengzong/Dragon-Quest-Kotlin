package io.github.hnchengzong.dragonquest.battle.display

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import io.github.hnchengzong.dragonquest.battle.BattleState
import io.github.hnchengzong.dragonquest.battle.StatusEffectType

object BattleDisplay {

    fun printBattleStart(enemies: List<Enemy>) {
        val enemyNames = if (enemies.size == 1) {
            enemies[0].name
        } else {
            "${enemies.size}个敌人: ${enemies.joinToString(", ") { it.name }}"
        }
        println("\n⚔ 遭遇 $enemyNames")
    }

    fun displayRoundInfo(round: Int) {
        println("\n═══ 第 $round 回合 ═══")
    }

    fun displayBattleStatus(player: Player, enemies: List<Enemy>, pState: BattleState) {
        val hpText = if (pState.hasRequiem() && player.hp <= 0) "HP:0(镇魂)" else "${player.hp}/${player.hpMax}"
        val mpText = "${player.mp}/${player.mpMax}"
        
        val aliveEnemies = enemies.filter { it.isAlive }
        val enemyText = if (aliveEnemies.isNotEmpty()) {
            aliveEnemies.joinToString(" | ") { "${it.name}:${it.currentHp}/${it.maxHp}" }
        } else {
            "已击败"
        }
        
        println("\n[你 HP:$hpText MP:$mpText]")
        println("[敌人] $enemyText")
    }

    fun getStatusEffectName(type: StatusEffectType): String {
        return when (type) {
            StatusEffectType.BURN -> "灼烧"
            StatusEffectType.POISON -> "中毒"
            StatusEffectType.FREEZE -> "冻结"
            StatusEffectType.STUN -> "眩晕"
            StatusEffectType.WEAKNESS -> "虚弱"
            StatusEffectType.REQUIEM -> "镇魂曲"
        }
    }
}