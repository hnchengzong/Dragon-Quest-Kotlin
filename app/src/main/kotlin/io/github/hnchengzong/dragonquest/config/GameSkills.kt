package io.github.hnchengzong.dragonquest.config

import io.github.hnchengzong.dragonquest.battle.StatusEffect
import io.github.hnchengzong.dragonquest.battle.StatusEffectType
import io.github.hnchengzong.dragonquest.battle.BattleState
import io.github.hnchengzong.dragonquest.model.player.skill.Skill
import io.github.hnchengzong.dragonquest.model.player.skill.SkillType
import kotlin.random.Random

object GameSkills {

    val SLASH = Skill(
        name = "劈砍",
        type = SkillType.PHYSICAL,
        damage = 30,
        damageMultiplier = 1.2,
        cooldown = 0,
        description = "造成120%攻击力的物理伤害+30"
    )

    val FIREBALL = Skill(
        name = "火球术",
        type = SkillType.MAGIC,
        mpCost = 10,
        damage = 60,
        damageMultiplier = 1.0,
        cooldown = 2,
        description = "造成100%攻击力+60的火属性伤害"
    )

    val THUNDER = Skill(
        name = "雷电",
        type = SkillType.MAGIC,
        mpCost = 20,
        damage = 75,
        damageMultiplier = 1.1,
        cooldown = 3,
        description = "造成110%攻击力+75的雷属性伤害"
    )

    val HEAL = Skill(
        name = "治疗术",
        type = SkillType.SUPPORT,
        mpCost = 15,
        healAmount = 120,
        cooldown = 3,
        description = "恢复120点HP"
    )

    val POISON_CLOUD = Skill(
        name = "毒雾",
        type = SkillType.MAGIC,
        mpCost = 12,
        damage = 30,
        damageMultiplier = 0.8,
        cooldown = 3,
        description = "造成80%攻击力+30的伤害并使敌人中毒3回合"
    )

    val STUN_STRIKE = Skill(
        name = "重击",
        type = SkillType.PHYSICAL,
        mpCost = 8,
        damage = 45,
        damageMultiplier = 1.3,
        cooldown = 4,
        description = "造成130%攻击力+45的伤害并眩晕敌人2回合",
        hasStunEffect = true
    )

    val REQUIEM = Skill(
        name = "镇魂曲",
        type = SkillType.SUPPORT,
        mpCost = 30,
        cooldown = 5,
        description = "3回合内获得不死状态"
    )

    val PURIFY = Skill(
        name = "净化",
        type = SkillType.SUPPORT,
        mpCost = 10,
        cooldown = 3,
        description = "解除自身所有异常状态"
    )

    val ICE_BLAST = Skill(
        name = "冰爆",
        type = SkillType.MAGIC,
        mpCost = 18,
        damage = 54,
        damageMultiplier = 0.9,
        cooldown = 3,
        description = "造成90%攻击力+54的冰属性伤害并有几率冻结敌人"
    )

    val FLAME_WAVE = Skill(
        name = "烈焰波",
        type = SkillType.MAGIC,
        mpCost = 25,
        damage = 90,
        damageMultiplier = 1.15,
        cooldown = 4,
        description = "造成115%攻击力+90的火属性伤害并附加灼烧效果2回合"
    )

    val LIGHTNING_CHAIN = Skill(
        name = "连锁闪电",
        type = SkillType.MAGIC,
        mpCost = 28,
        damage = 75,
        damageMultiplier = 1.0,
        cooldown = 4,
        description = "造成100%攻击力+75的雷属性伤害并麻痹敌人1回合"
    )

    val HOLY_LIGHT = Skill(
        name = "圣光术",
        type = SkillType.MAGIC,
        mpCost = 22,
        damage = 84,
        damageMultiplier = 1.05,
        cooldown = 3,
        description = "造成105%攻击力+84的神圣属性伤害，对不死系敌人额外加伤"
    )

    val VOID_TOUCH = Skill(
        name = "虚空之触",
        type = SkillType.MAGIC,
        mpCost = 30,
        damage = 105,
        damageMultiplier = 1.2,
        cooldown = 5,
        description = "造成120%攻击力+105的暗属性伤害"
    )

    val EARTHQUAKE = Skill(
        name = "地震术",
        type = SkillType.MAGIC,
        mpCost = 32,
        damage = 90,
        damageMultiplier = 1.1,
        cooldown = 5,
        description = "造成110%攻击力+90的地属性伤害并降低敌人防御力"
    )

    val WIND_SLASH = Skill(
        name = "风刃斩",
        type = SkillType.PHYSICAL,
        mpCost = 15,
        damage = 36,
        damageMultiplier = 1.25,
        cooldown = 3,
        description = "造成125%攻击力+36的风属性物理伤害"
    )

    val BERSERK = Skill(
        name = "狂暴",
        type = SkillType.SUPPORT,
        mpCost = 20,
        cooldown = 6,
        description = "提升攻击力，持续3回合"
    )

    val SHIELD_WALL = Skill(
        name = "盾墙",
        type = SkillType.SUPPORT,
        mpCost = 18,
        cooldown = 5,
        description = "提升防御力，持续3回合"
    )

    val TIME_STOP = Skill(
        name = "时间静止",
        type = SkillType.SUPPORT,
        mpCost = 50,
        cooldown = 10,
        description = "使敌人无法行动2回合"
    )

    fun getAllSkills(): List<Skill> = listOf(
        SLASH, FIREBALL, THUNDER, HEAL,
        POISON_CLOUD, STUN_STRIKE, REQUIEM, PURIFY, ICE_BLAST,
        FLAME_WAVE, LIGHTNING_CHAIN, HOLY_LIGHT, VOID_TOUCH,
        EARTHQUAKE, WIND_SLASH, BERSERK, SHIELD_WALL, TIME_STOP
    )

    fun applySkillEffect(skill: Skill, pState: BattleState) {
        when (skill.name) {
            "毒雾" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.POISON, duration = 3, power = 5)
                )
            }

            "重击" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.STUN, duration = 2)
                )
            }

            "镇魂曲" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.REQUIEM, duration = 3)
                )
            }

            "冰爆" -> {
                if (Random.nextInt(100) < 40) {
                    pState.calculator.addStatusEffect(
                        StatusEffect(StatusEffectType.FREEZE, duration = 1)
                    )
                }
            }

            "净化" -> {
                pState.calculator.clearAllStatusEffects()
            }

            "烈焰波" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.BURN, duration = 2, power = 8)
                )
            }

            "连锁闪电" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.STUN, duration = 1)
                )
            }

            "地震术" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.WEAKNESS, duration = 2, power = 10)
                )
            }

            "狂暴" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.WEAKNESS, duration = -3, power = -15)
                )
            }

            "盾墙" -> {
                pState.defenseBonusRounds = 3
                pState.defenseBonusAmount = 30
                println("🛡防御力提升30点，持续3回合！")
            }

            "时间静止" -> {
                pState.calculator.addStatusEffect(
                    StatusEffect(StatusEffectType.STUN, duration = 2)
                )
            }
        }
    }
}