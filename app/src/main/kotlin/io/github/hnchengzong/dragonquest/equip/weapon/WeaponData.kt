package io.github.hnchengzong.dragonquest.equip.weapon

import io.github.hnchengzong.dragonquest.battle.ElementType

object WeaponData {

    val IRON_SWORD = WeaponBuilder(
        id = 1001,
        name = "铁剑",
        attack = 8
    )
        .description("铁匠铺最常见的铁剑，新手入门装备")
        .value(120)
        .category(WeaponCategory.SWORD)
        .levelRequirement(1)
        .critical(0.05)
        .build()

    val STEEL_AXE = WeaponBuilder(
        id = 1002,
        name = "钢斧",
        attack = 12
    )
        .description("沉重的钢斧，伤害高但速度较慢")
        .value(220)
        .category(WeaponCategory.AXE)
        .levelRequirement(5)
        .critical(0.08)
        .build()

    val HUNTER_BOW = WeaponBuilder(
        id = 1003,
        name = "猎人长弓",
        attack = 10
    )
        .description("森林猎人常用的弓，射程较远")
        .value(180)
        .category(WeaponCategory.BOW)
        .levelRequirement(4)
        .critical(0.12)
        .build()

    val APPRENTICE_STAFF = WeaponBuilder(
        id = 1004,
        name = "学徒法杖",
        attack = 5
    )
        .description("魔法学徒的基础法杖，附带微弱魔力")
        .value(200)
        .category(WeaponCategory.STAFF)
        .defense(2)
        .levelRequirement(3)
        .critical(0.05, 1.6)
        .specialEffect("小幅提升法术威力")
        .build()

    val SHARP_DAGGER = WeaponBuilder(
        id = 1005,
        name = "锋利匕首",
        attack = 7
    )
        .description("短小锋利，易于偷袭")
        .value(150)
        .category(WeaponCategory.DAGGER)
        .levelRequirement(2)
        .critical(0.15)
        .specialEffect("背刺时伤害提升")
        .build()

    val GOLDEN_HAMMER = WeaponBuilder(
        id = 1006,
        name = "黄金战锤",
        attack = 15
    )
        .description("由黄金铸造，极其耐用")
        .value(500)
        .category(WeaponCategory.HAMMER)
        .defense(5)
        .levelRequirement(10)
        .build()

    val FLAME_BLADE = WeaponBuilder(
        id = 1007,
        name = "烈焰之刃",
        attack = 22
    )
        .description("燃烧着永恒火焰的魔剑")
        .value(680)
        .category(WeaponCategory.SWORD)
        .levelRequirement(15)
        .elementType(ElementType.FIRE)
        .critical(0.10, 1.8)
        .specialEffect("攻击时有20%概率附加灼烧效果")
        .effect {
            extraAttack(5)
            hitRate(0.05)
        }
        .build()

    val FROST_SPEAR = WeaponBuilder(
        id = 1008,
        name = "寒霜长枪",
        attack = 20
    )
        .description("散发着极寒之气的冰枪")
        .value(620)
        .category(WeaponCategory.SPEAR)
        .levelRequirement(14)
        .elementType(ElementType.ICE)
        .critical(0.08, 1.7)
        .specialEffect("攻击时有15%概率冻结敌人1回合")
        .effect {
            extraAttack(3)
            dodgeRate(-0.05)
        }
        .build()

    val THUNDER_WHIP = WeaponBuilder(
        id = 1009,
        name = "雷霆鞭",
        attack = 18
    )
        .description("缠绕着闪电的魔法鞭")
        .value(580)
        .category(WeaponCategory.WHIP)
        .levelRequirement(13)
        .elementType(ElementType.LIGHTNING)
        .critical(0.12, 1.9)
        .specialEffect("攻击时有25%概率麻痹敌人")
        .effect {
            extraAttack(4)
            hitRate(0.10)
        }
        .build()

    val VOID_DAGGER = WeaponBuilder(
        id = 1010,
        name = "虚空匕首",
        attack = 16
    )
        .description("来自虚空的诡异匕首")
        .value(720)
        .category(WeaponCategory.DAGGER)
        .levelRequirement(16)
        .elementType(ElementType.DARK)
        .critical(0.20, 2.0)
        .specialEffect("攻击时吸取5点HP")
        .effect {
            extraAttack(6)
            dodgeRate(0.15)
            hpRegen(-2)
        }
        .build()

    val HOLY_MACE = WeaponBuilder(
        id = 1011,
        name = "神圣钉头锤",
        attack = 19
    )
        .description("被圣光祝福的战锤")
        .value(650)
        .category(WeaponCategory.HAMMER)
        .levelRequirement(14)
        .elementType(ElementType.HOLY)
        .critical(0.07, 1.75)
        .specialEffect("对不死系敌人造成双倍伤害")
        .effect {
            extraDefense(8)
            manaRegen(3)
        }
        .build()

    val WIND_BOW = WeaponBuilder(
        id = 1012,
        name = "疾风之弓",
        attack = 17
    )
        .description("蕴含风元素力量的长弓")
        .value(550)
        .category(WeaponCategory.BOW)
        .levelRequirement(12)
        .elementType(ElementType.WIND)
        .critical(0.15, 1.85)
        .specialEffect("攻击无视10%防御力")
        .effect {
            extraAttack(2)
            hitRate(0.12)
            dodgeRate(0.08)
        }
        .build()

    val POISON_BLADE = WeaponBuilder(
        id = 1013,
        name = "剧毒之刃",
        attack = 21
    )
        .description("涂抹致命毒液的邪剑")
        .value(690)
        .category(WeaponCategory.SWORD)
        .levelRequirement(15)
        .elementType(ElementType.POISON)
        .critical(0.09, 1.7)
        .specialEffect("攻击必定使敌人中毒3回合")
        .effect {
            extraAttack(7)
            hpRegen(-3)
        }
        .build()

    fun getAllWeapons() = listOf(
        IRON_SWORD, STEEL_AXE, HUNTER_BOW, APPRENTICE_STAFF,
        SHARP_DAGGER, GOLDEN_HAMMER, FLAME_BLADE, FROST_SPEAR,
        THUNDER_WHIP, VOID_DAGGER, HOLY_MACE, WIND_BOW, POISON_BLADE
    )
}