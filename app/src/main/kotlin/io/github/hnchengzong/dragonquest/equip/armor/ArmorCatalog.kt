package io.github.hnchengzong.dragonquest.equip.armor

import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.battle.ElementType

object ArmorCatalog {
    val LEATHER_HELM = armor(EquipType.HEADGEAR, "皮盔", 3) {
        description("简单的皮质头盔")
        value(30)
        levelRequirement(1)
    }

    val LEATHER_HELMET = armor(EquipType.HEADGEAR, "皮头盔", 15) {
        description("强化的皮质头盔")
        value(90)
        levelRequirement(5)
        effect {
            extraDefense(3)
        }
    }

    val STEEL_CHESTPLATE = armor(EquipType.CHEST, "钢甲", 54) {
        description("坚固的钢铁胸甲")
        value(810)
        levelRequirement(8)
        effect {
            extraDefense(9)
        }
    }

    val SHADOW_CLOAK = armor(EquipType.CHEST, "暗影斗篷", 36) {
        description("能够融入阴影的神秘斗篷")
        value(1764)
        levelRequirement(10)
        effect {
            dodgeRate(0.15)
            hpRegen(6)
        }
    }

    val FLAME_ARMOR = armor(EquipType.CHEST, "烈焰铠甲", 75) {
        description("燃烧着火焰的魔法铠甲")
        value(2880)
        levelRequirement(15)
        resistance(ElementType.FIRE, 30)
        resistance(ElementType.ICE, -10)
        effect {
            extraDefense(15)
            hpRegen(9)
        }
    }

    val WIND_BOOTS = armor(type = EquipType.SHOES, name = "疾风之靴", defense = 24) {
        description("轻盈如风的魔法靴")
        value(1044)
        levelRequirement(7)
        effect {
            dodgeRate(0.12)
            hitRate(0.08)
            extraActions(1)
        }
    }

    val DRAGON_SCALE_SHIELD = armor(EquipType.CHEST, "龙鳞铠甲", 105) {
        description("用龙鳞打造的传说级铠甲")
        value(5040)
        levelRequirement(20)
        resistance(ElementType.FIRE, 40)
        resistance(ElementType.ICE, 40)
        resistance(ElementType.LIGHTNING, 40)
        effect {
            extraDefense(30)
            hpRegen(15)
            manaRegen(6)
        }
    }

    val MAGIC_RING = armor(EquipType.RING, "魔法戒指", 6) {
        description("蕴含魔力的戒指")
        value(936)
        levelRequirement(5)
        effect {
            manaRegen(15)
            extraAttack(6)
        }
    }

    val LIFE_NECKLACE = armor(EquipType.NECKLACE, "生命项链", 9) {
        description("赋予佩戴者生命力的项链")
        value(1170)
        levelRequirement(8)
        effect {
            hpRegen(24)
            extraDefense(12)
        }
    }

    val FROST_PLATE = armor(EquipType.CHEST, "冰霜板甲", 84) {
        description("覆盖着永恒冰霜的重型铠甲")
        value(3330)
        levelRequirement(16)
        resistance(ElementType.ICE, 35)
        resistance(ElementType.FIRE, -15)
        effect {
            extraDefense(24)
            hpRegen(-6)
            manaRegen(9)
        }
    }

    val THUNDER_GAUNTLETS = armor(EquipType.RING, "雷霆护手", 30) {
        description("金属护手")
        value(1890)
        levelRequirement(12)
        resistance(ElementType.LIGHTNING, 25)
        effect {
            extraAttack(15)
            hitRate(0.10)
        }
    }

    val VOID_ROBE = armor(EquipType.CHEST, "虚空长袍", 45) {
        description("诡异法袍")
        value(3960)
        levelRequirement(18)
        resistance(ElementType.DARK, 30)
        resistance(ElementType.HOLY, -20)
        effect {
            extraDefense(12)
            manaRegen(24)
            dodgeRate(0.10)
            hpRegen(-15)
        }
    }

    val HOLY_VESTMENTS = armor(EquipType.CHEST, "圣光法衣", 60) {
        description("被神圣力量祝福的祭司法衣")
        value(3690)
        levelRequirement(17)
        resistance(ElementType.HOLY, 35)
        resistance(ElementType.DARK, 25)
        effect {
            extraDefense(18)
            manaRegen(18)
            hpRegen(12)
        }
    }

    val POISON_MASK = armor(EquipType.HEADGEAR, "剧毒面具", 24) {
        description("散发着毒气的诡异面具")
        value(2700)
        levelRequirement(13)
        resistance(ElementType.POISON, 40)
        effect {
            extraDefense(6)
            dodgeRate(0.08)
            hpRegen(-9)
            manaRegen(6)
        }
    }

    val EARTHEN_HELM = armor(EquipType.HEADGEAR, "大地头盔", 36) {
        description("由岩石精华凝聚而成的头盔")
        value(2250)
        levelRequirement(11)
        resistance(ElementType.EARTH, 30)
        resistance(ElementType.WIND, -10)
        effect {
            extraDefense(21)
            hpRegen(9)
            hitRate(-0.05)
        }
    }

    val SWIFT_RING = armor(EquipType.RING, "迅捷戒指", 3) {
        description("提升行动速度的神秘戒指")
        value(2250)
        levelRequirement(10)
        effect {
            extraActions(1)
            dodgeRate(0.10)
            hitRate(0.08)
        }
    }

    val POWER_RING = armor(EquipType.RING, "力量戒指", 3) {
        description("大幅提升攻击力的戒指")
        value(2700)
        levelRequirement(12)
        effect {
            extraAttack(24)
            extraAttacks(1)
        }
    }

    val DEFENSE_RING = armor(EquipType.RING, "守护戒指", 3) {
        description("提供强大防御力的戒指")
        value(2556)
        levelRequirement(11)
        effect {
            extraDefense(30)
            hpRegen(15)
        }
    }

    val MULTI_ATTACK_NECKLACE = armor(EquipType.NECKLACE, "多重打击项链", 12) {
        description("让每次攻击变成多次打击的项链")
        value(3510)
        levelRequirement(14)
        effect {
            extraAttacks(2)
            extraAttack(15)
            hitRate(0.12)
        }
    }

    val ACTION_NECKLACE = armor(EquipType.NECKLACE, "行动项链", 15) {
        description("每回合获得额外行动次数的珍贵项链")
        value(4320)
        levelRequirement(16)
        effect {
            extraActions(2)
            manaRegen(12)
            dodgeRate(0.08)
        }
    }

    val VAMPIRE_NECKLACE = armor(EquipType.NECKLACE, "吸血鬼项链", 9) {
        description("从敌人身上吸取生命的邪恶项链")
        value(3780)
        levelRequirement(15)
        effect {
            lifeSteal(0.15)
            hpRegen(18)
            extraAttack(18)
        }
    }

    val allArmors = listOf(
        LEATHER_HELM, LEATHER_HELMET, STEEL_CHESTPLATE, SHADOW_CLOAK,
        FLAME_ARMOR, WIND_BOOTS, DRAGON_SCALE_SHIELD,
        MAGIC_RING, LIFE_NECKLACE, FROST_PLATE,
        THUNDER_GAUNTLETS, VOID_ROBE, HOLY_VESTMENTS,
        POISON_MASK, EARTHEN_HELM, SWIFT_RING, POWER_RING,
        DEFENSE_RING, MULTI_ATTACK_NECKLACE, ACTION_NECKLACE,
        VAMPIRE_NECKLACE
    )

    fun getArmorByName(name: String): Armor? {
        return allArmors.find { it.name == name }
    }
}