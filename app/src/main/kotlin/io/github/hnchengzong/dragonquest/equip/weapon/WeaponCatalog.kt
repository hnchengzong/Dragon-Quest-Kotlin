package io.github.hnchengzong.dragonquest.equip.weapon

import io.github.hnchengzong.dragonquest.battle.ElementType

object WeaponCatalog {
    val copperSword = weapon(1, "铜剑", 25) {
        description("村庄铁匠打造的入门级武器")
        value(30)
        category(WeaponCategory.SWORD)
        levelRequirement(1)
    }

    val ironSword = weapon(2, "铁剑", 45) {
        description("普通的铁制长剑")
        value(50)
        category(WeaponCategory.SWORD)
        levelRequirement(1)
    }

    val steelAxe = weapon(3, "钢斧", 68) {
        description("沉重的钢制战斧")
        value(680)
        category(WeaponCategory.AXE)
        levelRequirement(5)
    }

    val flameBlade = weapon(4, "烈焰之刃", 105) {
        description("燃烧着火焰的魔法剑")
        value(2160)
        category(WeaponCategory.SWORD)
        levelRequirement(10)
        elementType(ElementType.FIRE)
        critical(0.15, 2.0)
        effect {
            extraAttack(15)
            lifeSteal(0.05)
        }
        upgradable(
            maxLevel = 10,
            attackPerLevel = 9,
            skills = mapOf(
                3 to "火焰斩",
                6 to "烈焰风暴",
                10 to "炎龙破"
            )
        )
    }

    val frostStaff = weapon(5, "冰法杖", 84) {
        description("散发寒气的魔法法杖")
        value(1480)
        category(WeaponCategory.STAFF)
        levelRequirement(8)
        elementType(ElementType.ICE)
        effect {
            manaRegen(9)
            extraAttack(9)
        }
        upgradable(
            maxLevel = 8,
            attackPerLevel = 6,
            skills = mapOf(
                4 to "寒冰箭",
                8 to "绝对零度"
            )
        )
    }

    val shadowDagger = weapon(6, "暗影匕首", 68) {
        description("来自黑暗深处的致命匕首")
        value(1350)
        category(WeaponCategory.DAGGER)
        levelRequirement(7)
        critical(0.25, 2.5)
        effect {
            dodgeRate(0.10)
            hitRate(0.15)
        }
        upgradable(
            maxLevel = 12,
            attackPerLevel = 6,
            defensePerLevel = 0,
            skills = mapOf(
                5 to "背刺",
                9 to "影袭",
                12 to "死亡标记"
            )
        )
    }

    val dragonSlayer = weapon(7, "屠龙者", 150) {
        description("传说中的圣剑，专为屠龙而铸")
        value(5040)
        category(WeaponCategory.SWORD)
        levelRequirement(20)
        critical(0.20, 2.0)
        effect {
            extraAttack(30)
            hpRegen(15)
            lifeSteal(0.08)
        }
        upgradable(
            maxLevel = 15,
            attackPerLevel = 12,
            defensePerLevel = 6,
            skills = mapOf(
                5 to "龙牙斩",
                10 to "神圣审判",
                15 to "龙之终结"
            )
        )
    }

    val windBow = weapon(8, "风之弓", 96) {
        description("能够操控风元素的魔法弓")
        value(1710)
        category(WeaponCategory.BOW)
        levelRequirement(12)
        elementType(ElementType.WIND)
        effect {
            hitRate(0.20)
            dodgeRate(0.08)
            extraAttack(12)
        }
        upgradable(
            maxLevel = 10,
            attackPerLevel = 9,
            skills = mapOf(
                4 to "连射",
                8 to "风之矢雨",
                10 to "穿透射击"
            )
        )
    }

    val thunderHammer = weapon(9, "雷锤", 120) {
        description("缠绕着闪电的重型战锤")
        value(2970)
        category(WeaponCategory.HAMMER)
        levelRequirement(14)
        elementType(ElementType.LIGHTNING)
        critical(0.18, 1.8)
        effect {
            extraAttack(18)
            extraActions(1)
        }
        upgradable(
            maxLevel = 12,
            attackPerLevel = 9,
            extraAttacksPerLevel = 1,
            skills = mapOf(
                4 to "雷击",
                8 to "连锁闪电",
                12 to "雷霆万钧"
            )
        )
    }

    val voidClaw = weapon(10, "虚空之刃", 114) {
        description("从虚空中凝聚的能量利爪")
        value(3330)
        category(WeaponCategory.CLAW)
        levelRequirement(16)
        elementType(ElementType.DARK)
        effect {
            extraAttack(24)
            extraAttacks(2)
            lifeSteal(0.10)
        }
        upgradable(
            maxLevel = 10,
            attackPerLevel = 12,
            skills = mapOf(
                5 to "虚空撕裂",
                10 to "暗影吞噬"
            )
        )
    }

    val holyWand = weapon(11, "圣杖", 90) {
        description("被神圣力量祝福的魔杖")
        value(2430)
        category(WeaponCategory.WAND)
        levelRequirement(11)
        elementType(ElementType.HOLY)
        effect {
            manaRegen(15)
            hpRegen(9)
            extraAttack(12)
        }
        upgradable(
            maxLevel = 8,
            attackPerLevel = 6,
            skills = mapOf(
                3 to "神圣之光",
                6 to "治愈术",
                8 to "天使降临"
            )
        )
    }

    val poisonWhip = weapon(12, "毒鞭", 78) {
        description("涂抹着致命毒液的长鞭")
        value(1890)
        category(WeaponCategory.WHIP)
        levelRequirement(9)
        elementType(ElementType.POISON)
        effect {
            extraAttack(9)
            extraAttacks(1)
            dodgeRate(0.12)
        }
        upgradable(
            maxLevel = 10,
            attackPerLevel = 6,
            skills = mapOf(
                4 to "毒液喷射",
                8 to "剧毒缠绕",
                10 to "死亡之舞"
            )
        )
    }

    val earthSpear = weapon(13, "大地之长枪", 126) {
        description("由岩石精华凝聚而成的长枪")
        value(3060)
        category(WeaponCategory.SPEAR)
        levelRequirement(15)
        elementType(ElementType.EARTH)
        effect {
            extraAttack(21)
            extraDefense(15)
            hitRate(0.10)
        }
        upgradable(
            maxLevel = 12,
            attackPerLevel = 9,
            defensePerLevel = 6,
            skills = mapOf(
                5 to "地震波",
                9 to "岩枪突刺",
                12 to "大地崩裂"
            )
        )
    }

    val swiftDagger = weapon(14, "迅捷短刀", 54) {
        description("轻盈无比的刺客专用短刀")
        value(1224)
        category(WeaponCategory.DAGGER)
        levelRequirement(6)
        critical(0.30, 2.0)
        effect {
            extraActions(1)
            dodgeRate(0.15)
            hitRate(0.20)
        }
        upgradable(
            maxLevel = 15,
            attackPerLevel = 6,
            extraAttacksPerLevel = 1,
            skills = mapOf(
                5 to "快速连击",
                10 to "瞬步刺杀",
                15 to "千刃风暴"
            )
        )
    }

    val phoenixStaff = weapon(15, "凤凰法杖", 135) {
        description("蕴含凤凰之力的传说法杖")
        value(4140)
        category(WeaponCategory.STAFF)
        levelRequirement(18)
        elementType(ElementType.FIRE)
        effect {
            extraAttack(27)
            hpRegen(24)
            manaRegen(18)
            extraActions(1)
        }
        upgradable(
            maxLevel = 10,
            attackPerLevel = 15,
            skills = mapOf(
                4 to "凤凰展翅",
                7 to "浴火重生",
                10 to "涅槃之火"
            )
        )
    }

    val flameSword = weapon(16, "火焰之剑", 105) {
        description("一把燃烧着火焰的剑")
        value(3150)
        category(WeaponCategory.SWORD)
        levelRequirement(16)
        elementType(ElementType.FIRE)
        critical(0.12, 1.8)
        effect {
            extraAttack(18)
            lifeSteal(0.03)
        }
        upgradable(
            maxLevel = 8,
            attackPerLevel = 9,
            skills = mapOf(
                4 to "火焰斩",
                8 to "烈焰风暴"
            )
        )
    }

    val iceStaff = weapon(17, "寒冰法杖", 112) {
        description("散发着寒气的法杖")
        value(3780)
        category(WeaponCategory.STAFF)
        levelRequirement(17)
        elementType(ElementType.ICE)
        effect {
            manaRegen(21)
            extraAttack(15)
            hpRegen(6)
        }
        upgradable(
            maxLevel = 8,
            attackPerLevel = 9,
            skills = mapOf(
                4 to "寒冰箭",
                8 to "绝对零度"
            )
        )
    }

    val allWeapons = listOf(
        copperSword, ironSword, steelAxe, flameBlade, frostStaff,
        shadowDagger, dragonSlayer, windBow, thunderHammer, voidClaw,
        holyWand, poisonWhip, earthSpear, swiftDagger, phoenixStaff,
        flameSword, iceStaff
    ) + ElementalWeapons.allElementalWeapons

    fun getWeaponById(id: Int): Weapon? {
        return allWeapons.find { it.id == id }
    }

    fun getWeaponByName(name: String): Weapon? {
        return allWeapons.find { it.name == name }
    }
}

fun weapon(id: Int, name: String, attack: Int, block: WeaponBuilder.() -> Unit): Weapon {
    val builder = WeaponBuilder(id, name, attack)
    block(builder)
    return builder.build()
}
