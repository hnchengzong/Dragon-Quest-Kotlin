package io.github.hnchengzong.dragonquest.model.boss

import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.model.enemy.EnemyType
import io.github.hnchengzong.dragonquest.model.player.skill.Skill
import io.github.hnchengzong.dragonquest.model.player.skill.SkillType

object BossData {

    val FROST_DRAGON = EnemyType(
        name = "冰霜巨龙",
        description = "千年冰晶凝聚而成的远古巨龙。为已经隐世的神明守护秘密",
        hp = 1800,
        attack = 350,
        defense = 360,
        mp = 1500,
        intelligence = 400,
        agility = 300,
        gainExp = 8000,
        gainMoney = 30000,
        level = 85,
        skills = listOf(
            Skill(
                name = "绝对之零",
                description = "喷出寒冷的龙息",
                damage = 600,
                mpCost = 250,
                cooldown = 4,
                type = SkillType.MAGIC,
                hasStunEffect = false,
                healAmount = 0
            ),
            Skill(
                name = "冰封爪击",
                description = "附带冰冻效果的强力爪击",
                damage = 800,
                mpCost = 150,
                cooldown = 3,
                type = SkillType.PHYSICAL,
                hasStunEffect = true,
                healAmount = 0
            ),
        ),
        resistances = mapOf(
            ElementType.ICE to 80,
            ElementType.FIRE to -40,
            ElementType.LIGHTNING to 20
        )
    )

    val SKY_EMPEROR = EnemyType(
        name = "主宰",
        description = "幻想，力量，魔法，暗影......要结束这个循环吗？",
        hp = 12000,
        attack = 620,
        defense = 500,
        mp = 2800,
        intelligence = 950,
        agility = 990,
        gainExp = 20000,
        gainMoney = 35000,
        level = 120,
        skills = listOf(
            Skill(
                name = "雷霆之怒",
                description = "神明的怒火",
                damage = 1100,
                mpCost = 280,
                cooldown = 4,
                type = SkillType.MAGIC,
                hasStunEffect = true,
                healAmount = 0
            ),
            Skill(
                name = "惩击",
                description = "造物主的审判",
                damage = 1850,
                mpCost = 580,
                cooldown = 3,
                type = SkillType.PHYSICAL,
                hasStunEffect = false,
                healAmount = 0
            ),
        ),
        resistances = mapOf(
            ElementType.LIGHTNING to 90,
            ElementType.WIND to 70,
            ElementType.EARTH to -30,
            ElementType.HOLY to 50
        )
    )

    val DRAGON_LORD = EnemyType(
        name = "魔王",
        description = "邪恶的魔王，同时又果断而残酷,他是世界的最大威胁...吗?",
        hp = 4000,
        attack = 400,
        defense = 200,
        mp = 1800,
        intelligence = 500,
        agility = 400,
        gainExp = 5000,
        gainMoney = 50000,
        level = 99,
        skills = listOf(
            Skill(
                name = "龙息",
                description = "能喷出毁灭性的龙息",
                damage = 1200,
                mpCost = 300,
                cooldown = 5,
                type = SkillType.MAGIC,
                hasStunEffect = false,
                healAmount = 0
            ),
            Skill(
                name = "强力攻击",
                description = "充满暴力和毁灭性的物理攻击",
                damage = 600,
                mpCost = 110,
                cooldown = 2,
                type = SkillType.PHYSICAL,
                hasStunEffect = true,
                healAmount = 0
            ),
        ),
        resistances = mapOf(
            ElementType.DARK to 70,
            ElementType.HOLY to -50,
            ElementType.FIRE to 40
        )
    )

    private val bossMap = mapOf(
        "frost_dragon" to FROST_DRAGON,
        "sky_emperor" to SKY_EMPEROR,
        "dragon_lord" to DRAGON_LORD
    )

    fun getBossById(bossId: String): EnemyType? {
        return bossMap[bossId]
    }

    fun getAllBosses(): Map<String, EnemyType> {
        return bossMap
    }
}