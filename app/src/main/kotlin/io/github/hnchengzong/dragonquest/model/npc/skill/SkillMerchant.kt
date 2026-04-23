package io.github.hnchengzong.dragonquest.model.npc.skill

import io.github.hnchengzong.dragonquest.config.GameSkills
import io.github.hnchengzong.dragonquest.model.npc.NPCType
import io.github.hnchengzong.dragonquest.model.npc.npc
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input

data class SkillOffer(
    val skill: io.github.hnchengzong.dragonquest.model.player.skill.Skill,
    val price: Int
)

object SkillMerchant {

    private fun displaySkillShop(player: Player, offers: List<SkillOffer>) {
        println("\n━━━━━━━━━━━  技能商店 ━━━━━━━━━━━ ")
        println("你的金币: ${player.money}")
        println()

        offers.forEachIndexed { index, offer ->
            val learned = if (player.skills.contains(offer.skill)) " [已学会]" else ""
            val canAfford = if (player.money >= offer.price) "" else " [金币不足]"
            println("${index + 1}. ${offer.skill.name} - ${offer.price}金币$learned$canAfford")
            println("   ${offer.skill.description}")
        }
        println("0. 离开")
        println()
    }

    fun openShop(player: Player, offers: List<SkillOffer>) {
        while (true) {
            displaySkillShop(player, offers)

            val choice = Input.readIntInRange(0, offers.size, 0)
            if (choice == 0) {
                println("感谢光临！")
                break
            }

            val selected = offers[choice - 1]

            if (player.skills.contains(selected.skill)) {
                println("你已经学会了这个技能！")
                continue
            }

            if (player.money < selected.price) {
                println("金币不足！需要${selected.price}金币。")
                continue
            }

            player.money -= selected.price
            player.learnSkill(selected.skill)
            println("花费${selected.price}金币学习了${selected.skill.name}！")
        }
    }

    val merchant_village = npc {
        type(NPCType.SPECIAL)
        name("导师科林")
        description("传授基础战斗技能的导师")
        area("village")
        dialogues(
            "想要变强吗？我来教你一些实用的技能。",
            "每个技能都需要付出代价，但回报是巨大的。",
            "先从基础的开始吧。",
            "不知道莱尔那家伙过的怎么样。"
        )
        index(21) // 技能商人以2X开头
    }

    val merchant_town = npc {
        type(NPCType.SPECIAL)
        name("琼斯")
        description("精通元素魔法的魔导师")
        area("town")
        dialogues(
            "元素的力量无穷无尽。",
            "火、雷、冰...每种元素都有其独特之处。",
            "它们是如此美妙！",
            "只需稍稍组合便能迸发强大的力量。"
        )
        index(22)
    }

    val merchant_capital = npc {
        type(NPCType.SPECIAL)
        name("莱尔")
        description("王都最强大的魔法师")
        area("capital")
        dialogues(
            "欢迎来到王都魔法学院。",
            "这里的知识是其他地方无法获得的。",
            "你是卡纳村的，不错。卡纳也是我的故乡啊。",
            "咳...没事，是之前战斗留下的小伤。",
            "你应该见到我的弟弟科林了吧，他虽然魔法天赋不高，人却很好。",
            "镇魂曲...那是传说中的神技，不是什么人都能学会的，也因此没多少人愿意学。",
            "镇魂曲啊，据说是天上的诸神们创造的，而我们学会的只是劣化版本。",
            "唉，温特啊。",
        )
        index(23)
    }

    val merchant_oasis = npc {
        type(NPCType.SPECIAL)
        name("神秘法师")
        description("游历各地的神秘法师")
        area("oasis")
        dialogues(
            "他们在注视......",
            "沙漠中隐藏着古老的智慧。",
            "你所见的，是真实的吗？是虚假的吗？",
            "地上的罪恶不会被掩盖。"
        )
        index(24)
    }

    fun getVillageOffers(): List<SkillOffer> = listOf(
        SkillOffer(GameSkills.SLASH, 180),
        SkillOffer(GameSkills.HEAL, 350)
    )

    fun getTownOffers(): List<SkillOffer> = listOf(
        SkillOffer(GameSkills.FIREBALL, 720),
        SkillOffer(GameSkills.THUNDER, 1080),
        SkillOffer(GameSkills.POISON_CLOUD, 900),
        SkillOffer(GameSkills.ICE_BLAST, 1260)
    )

    fun getCapitalOffers(): List<SkillOffer> = listOf(
        SkillOffer(GameSkills.STUN_STRIKE, 1440),
        SkillOffer(GameSkills.FLAME_WAVE, 1980),
        SkillOffer(GameSkills.LIGHTNING_CHAIN, 2160),
        SkillOffer(GameSkills.HOLY_LIGHT, 2340),
        SkillOffer(GameSkills.VOID_TOUCH, 2700),
        SkillOffer(GameSkills.EARTHQUAKE, 2520),
        SkillOffer(GameSkills.REQUIEM, 3600)
    )

    fun getOasisOffers(): List<SkillOffer> = listOf(
        SkillOffer(GameSkills.PURIFY, 1260),
        SkillOffer(GameSkills.WIND_SLASH, 1008),
        SkillOffer(GameSkills.BERSERK, 1620),
        SkillOffer(GameSkills.SHIELD_WALL, 1512)
    )
}