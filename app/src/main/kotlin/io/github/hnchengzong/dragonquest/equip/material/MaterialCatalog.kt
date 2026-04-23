package io.github.hnchengzong.dragonquest.equip.material

import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.equip.EquipmentBuilder

object MaterialCatalog {
    
    val IRON_ORE = EquipmentBuilder.createMaterial(
        id = 1,
        name = "铁矿石",
        description = "普通的铁矿石，可用于锻造武器",
        type = MaterialType.ORE,
        value = 10,
        rarity = 1
    )

    val STEEL_INGOT = EquipmentBuilder.createMaterial(
        id = 2,
        name = "钢锭",
        description = "精炼的钢材，品质优良",
        type = MaterialType.ORE,
        value = 30,
        rarity = 2
    )

    val MITHRIL_ORE = EquipmentBuilder.createMaterial(
        id = 3,
        name = "秘银矿石",
        description = "稀有的秘银矿，传说级材料",
        type = MaterialType.ORE,
        value = 100,
        rarity = 4
    )

    val RUBY = Material(
        id = 4,
        name = "红宝石",
        description = "闪耀的红宝石，蕴含火元素力量",
        type = MaterialType.GEM,
        value = 80,
        rarity = 3,
        elementType = ElementType.FIRE
    )

    val SAPPHIRE = Material(
        id = 5,
        name = "蓝宝石",
        description = "深邃的蓝宝石，蕴含水元素力量",
        type = MaterialType.GEM,
        value = 80,
        rarity = 3,
        elementType = ElementType.ICE
    )

    val EMERALD = Material(
        id = 6,
        name = "祖母绿",
        description = "翠绿的宝石，蕴含风元素力量",
        type = MaterialType.GEM,
        value = 80,
        rarity = 3,
        elementType = ElementType.WIND
    )

    val DRAGON_SCALE = Material(
        id = 7,
        name = "龙鳞",
        description = "巨龙的鳞片，坚不可摧",
        type = MaterialType.MONSTER_PART,
        value = 200,
        rarity = 5,
        elementType = ElementType.FIRE
    )

    val PHOENIX_FEATHER = Material(
        id = 8,
        name = "凤凰羽毛",
        description = "传说中的凤凰之羽，拥有重生之力",
        type = MaterialType.SPECIAL,
        value = 500,
        rarity = 5,
        elementType = ElementType.HOLY
    )

    val SILK_CLOTH = EquipmentBuilder.createMaterial(
        id = 9,
        name = "丝绸",
        description = "精致的丝绸布料",
        type = MaterialType.CLOTH,
        value = 20,
        rarity = 1
    )

    val MAGIC_CRYSTAL = EquipmentBuilder.createMaterial(
        id = 10,
        name = "魔法水晶",
        description = "蕴含强大魔力的水晶",
        type = MaterialType.SPECIAL,
        value = 150,
        rarity = 4
    )

    val SHADOW_ESSENCE = Material(
        id = 11,
        name = "暗影精华",
        description = "从虚空中提取的黑暗能量",
        type = MaterialType.SPECIAL,
        value = 180,
        rarity = 4,
        elementType = ElementType.DARK
    )

    val THUNDER_STONE = Material(
        id = 12,
        name = "雷霆石",
        description = "蕴含着雷电之力的奇石",
        type = MaterialType.ORE,
        value = 120,
        rarity = 3,
        elementType = ElementType.LIGHTNING
    )

    val POISON_FANG = Material(
        id = 13,
        name = "毒牙",
        description = "剧毒生物的獠牙",
        type = MaterialType.MONSTER_PART,
        value = 90,
        rarity = 3,
        elementType = ElementType.POISON
    )

    val EARTH_CORE = Material(
        id = 14,
        name = "大地核心",
        description = "地心深处的岩石精华",
        type = MaterialType.ORE,
        value = 140,
        rarity = 4,
        elementType = ElementType.EARTH
    )

    val ANGEL_WING = Material(
        id = 15,
        name = "天使之翼",
        description = "神圣天使掉落的羽毛",
        type = MaterialType.MONSTER_PART,
        value = 350,
        rarity = 5,
        elementType = ElementType.HOLY
    )

    val DEMON_HORN = Material(
        id = 16,
        name = "恶魔之角",
        description = "深渊恶魔的犄角",
        type = MaterialType.MONSTER_PART,
        value = 280,
        rarity = 5,
        elementType = ElementType.DARK
    )

    val SILVER_ORE = Material(
        id = 17,
        name = "银矿石",
        description = "稀有的银色矿石",
        type = MaterialType.ORE,
        value = 756,
        rarity = 3
    )

    val GOLD_ORE = Material(
        id = 18,
        name = "金矿石",
        description = "珍贵的金色矿石",
        type = MaterialType.ORE,
        value = 1224,
        rarity = 4
    )

    val JADE = Material(
        id = 19,
        name = "绿宝石",
        description = "翠绿的宝石",
        type = MaterialType.GEM,
        value = 2100,
        rarity = 4
    )

    val SLIME_GEL = Material(
        id = 20,
        name = "史莱姆凝胶",
        description = "从史莱姆身上获取的粘性物质，没什么用但是很好玩。",
        type = MaterialType.MONSTER_PART,
        value = 189,
        rarity = 1
    )

    val WOLF_FANG = Material(
        id = 21,
        name = "狼牙",
        description = "野狼的锋利牙齿",
        type = MaterialType.MONSTER_PART,
        value = 252,
        rarity = 2
    )

    val allMaterials = listOf(
        IRON_ORE, STEEL_INGOT, MITHRIL_ORE,
        RUBY, SAPPHIRE, EMERALD,
        DRAGON_SCALE, PHOENIX_FEATHER,
        SILK_CLOTH, MAGIC_CRYSTAL,
        SHADOW_ESSENCE, THUNDER_STONE,
        POISON_FANG, EARTH_CORE,
        ANGEL_WING, DEMON_HORN,
        SILVER_ORE, GOLD_ORE, JADE,
        SLIME_GEL, WOLF_FANG
    )

    fun getMaterialById(id: Int): Material? {
        return allMaterials.find { it.id == id }
    }
    
    fun getMaterialByName(name: String): Material? {
        return allMaterials.find { it.name == name }
    }
}