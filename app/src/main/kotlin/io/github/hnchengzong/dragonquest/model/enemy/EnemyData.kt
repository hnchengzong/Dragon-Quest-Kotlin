package io.github.hnchengzong.dragonquest.model.enemy

import io.github.hnchengzong.dragonquest.battle.ElementType

object EnemyData {
    // field
    val SLIME = EnemyType(
        name = "史莱姆",
        description = "软软的可爱怪物，谁会不喜欢史莱姆呢？",
        hp = 60,
        attack = 12,
        defense = 1,
        gainExp = 3,
        gainMoney = 2,
        level = 1,
    )

    val RAT = EnemyType(
        name = "魔化鼠",
        description = "在荒野和农田附近成群出没的小型啮齿动物。",
        hp = 45,
        attack = 18,
        defense = 2,
        gainExp = 4,
        gainMoney = 1,
        level = 1,
    )

    val WILD_BOAR = EnemyType(
        name = "野猪",
        description = "脾气暴躁的野猪。",
        hp = 55,
        attack = 20,
        defense = 4,
        gainExp = 4,
        gainMoney = 3,
        level = 2,
    )

    val GIANT_ANT = EnemyType(
        name = "巨蚁",
        description = "荒原地下筑巢的巨大蚂蚁，会搬运一切可食之物。",
        hp = 190,
        attack = 4,
        defense = 10,
        gainExp = 7,
        gainMoney = 4,
        level = 3,
    )

    // forest
    val GOBLIN = EnemyType(
        name = "哥布林",
        description = "非常弱小的盗贼",
        hp = 330,
        attack = 55,
        defense = 22,
        gainExp = 22,
        gainMoney = 5,
        level = 4,
    )

    val MUSHROOM = EnemyType(
        name = "蘑菇怪",
        description = "森林中常见的魔物，烤熟后很美味😋。",
        hp = 220,
        attack = 28,
        defense = 16,
        gainExp = 5,
        gainMoney = 6,
        level = 4,
    )

    val WOLF = EnemyType(
        name = "野狼",
        description = "森林中的凶恶掠食者",
        hp = 260,
        attack = 45,
        defense = 12,
        gainExp = 6,
        gainMoney = 7,
        level = 5,
    )

    val GIANT_BEE = EnemyType(
        name = "巨蜂",
        description = "字面意思，森林中的巨大蜜蜂。",
        hp = 190,
        attack = 38,
        defense = 10,
        gainExp = 6,
        gainMoney = 6,
        level = 4,
    )

    val WEREWOLF = EnemyType(
        name = "狼人",
        description = "森林深处的诅咒生物。",
        hp = 420,
        attack = 58,
        defense = 28,
        gainExp = 15,
        gainMoney = 7,
        level = 10,
    )

    // cave
    val SKELETON = EnemyType(
        name = "骷髅兵",
        description = "骸骨战士。是魔王军的杂兵。",
        hp = 350,
        attack = 48,
        defense = 20,
        gainExp = 9,
        gainMoney = 9,
        level = 7,
    )

    val GHOST = EnemyType(
        name = "幽灵",
        description = "未能安息的灵魂，触碰会感到冰冷。有时你能从那寒冷听到悲鸣。",
        hp = 240,
        attack = 42,
        defense = 6,
        gainExp = 9,
        gainMoney = 9,
        level = 8,
    )


    val POISON_SPIDER = EnemyType(
        name = "剧毒蜘蛛",
        description = "洞穴和森林中织网的毒蛛，被咬后会中毒。",
        hp = 310,
        attack = 46,
        defense = 18,
        gainExp = 10,
        gainMoney = 9,
        level = 9,
    )

    val BAT = EnemyType(
        name = "吸血蝙蝠",
        description = "洞穴生物，群居。",
        hp = 230,
        attack = 38,
        defense = 8,
        gainExp = 7,
        gainMoney = 8,
        level = 7,
    )

    val CAVE_WORM = EnemyType(
        name = "洞穴蠕虫",
        description = "藏身于洞穴中的巨型蠕虫，会突然从脚下钻出。十分恶心。",
        hp = 300,
        attack = 42,
        defense = 12,
        gainExp = 7,
        gainMoney = 9,
        level = 8,
    )

    // hills
    val ROCK_GOLEM = EnemyType(
        name = "岩石巨人",
        description = "由山石构成的巨像。它们为什么有生命呢？",
        hp = 950,
        attack = 28,
        defense = 75,
        gainExp = 42,
        gainMoney = 20,
        level = 18,
    )

    val GOLEM = EnemyType(
        name = "石魔偶",
        description = "由岩石拼凑而成的魔像。",
        hp = 620,
        attack = 58,
        defense = 45,
        gainExp = 21,
        gainMoney = 18,
        level = 13,
    )

    val TROLL = EnemyType(
        name = "巨魔",
        description = "体型巨大、皮肤呈灰色的山地怪物，有强大的再生能力。",
        hp = 740,
        attack = 82,
        defense = 30,
        gainExp = 30,
        gainMoney = 20,
        level = 16,
    )

    val BANDIT = EnemyType(
        name = "山贼",
        description = "盘踞在丘陵地带的盗贼，手持短刀和盾牌。",
        hp = 500,
        attack = 60,
        defense = 28,
        gainExp = 21,
        gainMoney = 30,
        level = 11,
    )

    // mine
    val CAVE_BAT = EnemyType(
        name = "矿洞蝙蝠",
        description = "在矿坑深处群居的变异蝙蝠，翅膀边缘锋利如刀。",
        hp = 550,
        attack = 75,
        defense = 30,
        gainExp = 27,
        gainMoney = 20,
        level = 24,
    )

    val SHADOW_GHOST = EnemyType(
        name = "冤魂",
        description = "死于矿难的矿工怨魂，在黑暗的巷道中游荡。",
        hp = 620,
        attack = 82,
        defense = 42,
        gainExp = 42,
        gainMoney = 30,
        level = 26,
    )

    val BURROWER = EnemyType(
        name = "掘地虫",
        description = "巨大的甲虫，擅长在矿渣中挖洞伏击猎物。",
        hp = 740,
        attack = 86,
        defense = 48,
        gainExp = 36,
        gainMoney = 40,
        level = 25,
    )

    val MINE_TROLL = EnemyType(
        name = "矿坑巨魔",
        description = "占据废弃矿道的独眼巨魔，力大无穷，喜欢敲碎闯入者的骨头。",
        hp = 1380,
        attack = 128,
        defense = 56,
        gainExp = 72,
        gainMoney = 50,
        level = 30,
    )

    // desert
    val DESERT_SCORPION = EnemyType(
        name = "沙漠蝎",
        description = "巨大的毒蝎，尾刺可让旅人麻痹，在沙漠中迅速移动。",
        hp = 480,
        attack = 60,
        defense = 28,
        gainExp = 21,
        gainMoney = 35,
        level = 26,
    )

    val SAND_WORM = EnemyType(
        name = "沙虫",
        description = "沙漠深处的巨型蠕虫，潜藏在沙下伏击猎物。",
        hp = 1000,
        attack = 102,
        defense = 34,
        gainExp = 63,
        gainMoney = 45,
        level = 32,
    )

    // tundra
    val FROST_SLIME = EnemyType(
        name = "冰霜史莱姆",
        description = "被寒气侵染的史莱姆，触碰就会被冻伤。",
        hp = 410,
        attack = 52,
        defense = 34,
        gainExp = 18,
        gainMoney = 50,
        level = 19,
    )

    val YETI = EnemyType(
        name = "雪怪",
        description = "苔原和雪山中出没的白色巨兽，力大无穷，皮糙肉厚。",
        hp = 690,
        attack = 82,
        defense = 48,
        gainExp = 30,
        gainMoney = 56,
        level = 25,
    )

    // mountains
    val GRIFFIN = EnemyType(
        name = "狮鹫",
        description = "群山的猛禽，是天空的霸主。",
        hp = 950,
        attack = 112,
        defense = 38,
        gainExp = 72,
        gainMoney = 70,
        level = 34,
    )

    // forest2
    val FALLEN_ELF = EnemyType(
        name = "堕落精灵",
        description = "被邪气侵蚀的精灵，手持黑弓。",
        hp = 620,
        attack = 82,
        defense = 34,
        gainExp = 33,
        gainMoney = 75,
        level = 36,
    )

    val THORN_VINE = EnemyType(
        name = "荆棘藤蔓",
        description = "被邪气激活的植物，会缠绕并吸取敌人的生命。",
        hp = 860,
        attack = 94,
        defense = 52,
        gainExp = 48,
        gainMoney = 89,
        level = 38,
    )

    val FALLEN_ELF_MAGE = EnemyType(
        name = "精灵法师",
        description = "曾守护自然的精灵贤者，如今被邪气扭曲。",
        hp = 950,
        attack = 102,
        defense = 48,
        gainExp = 63,
        gainMoney = 80,
        level = 42,
    )

    val NIGHT_STALKER = EnemyType(
        name = "暗夜猎手",
        description = "被邪气侵蚀的精灵刺客，潜伏在树冠中。",
        hp = 880,
        attack = 120,
        defense = 42,
        gainExp = 60,
        gainMoney = 100,
        level = 40,
    )

    // volcano
    val LAVA_GOLEM = EnemyType(
        name = "熔岩人",
        description = "岩浆和岩石构成的巨人，每走一步都会留下燃烧的脚印。",
        hp = 1020,
        attack = 120,
        defense = 52,
        gainExp = 60,
        gainMoney = 131,
        level = 60,
    )


    val FLAME_GHOST = EnemyType(
        name = "火焰灵",
        description = "火山地带飘荡的不死火焰，触碰会灼烧你的灵魂。",
        hp = 690,
        attack = 94,
        defense = 28,
        gainExp = 54,
        gainMoney = 140,
        level = 62,
    )

    val CERBERUS = EnemyType(
        name = "地狱犬",
        description = "看守魔界之门的三头魔犬，口中喷吐烈焰。",
        hp = 1520,
        attack = 184,
        defense = 68,
        gainExp = 127,
        gainMoney = 143,
        level = 68,
    )

    // cold
    // val FROST_DRAGON = EnemyType(
    //     name = "冰霜巨龙",
    //     description = "寒渊中栖息的幼年冰龙。",
    //     hp = 1620,
    //     attack = 146,
    //     defense = 94,
    //     gainExp = 135,
    //     gainMoney = 144,
    //     level = 72,
    //     skills = emptyList(),
    //     resistances = mapOf<ElementType, Int>(
    //         ElementType.ICE to 70,
    //         ElementType.FIRE to -30
    //     )
    // )


    // end
    val BLACK_KNIGHT = EnemyType(
        name = "黑色骑士",
        description = "魔王麾下的精英战士，全身穿着黑色铠甲，看不清他们的面容。",
        hp = 1380,
        attack = 160,
        defense = 78,
        gainExp = 90,
        gainMoney = 149,
        level = 75,
    )

    val SHADOW_DRAGON = EnemyType(
        name = "影龙",
        description = "魔王的宠物们，暗影中诞生的幼龙，会吐出腐蚀一切的龙息。",
        hp = 2020,
        attack = 210,
        defense = 105,
        gainExp = 165,
        gainMoney = 165,
        level = 80,
    )

    val NECROMANCER = EnemyType(
        name = "死灵法师",
        description = "从死亡中汲取力量的巫师，能召唤骷髅兵。",
        hp = 1280,
        attack = 128,
        defense = 60,
        gainExp = 97,
        gainMoney = 178,
        level = 78,
    )

    fun getAllEnemies(): List<EnemyType> = listOf(
        SLIME, RAT, WILD_BOAR, GIANT_ANT,
        GOBLIN, MUSHROOM, WOLF, GIANT_BEE, WEREWOLF,
        SKELETON, GHOST, POISON_SPIDER, BAT, CAVE_WORM,
        ROCK_GOLEM, GOLEM, TROLL, BANDIT,
        CAVE_BAT, SHADOW_GHOST, BURROWER, MINE_TROLL,
        DESERT_SCORPION, SAND_WORM,
        FROST_SLIME, YETI,
        GRIFFIN,
        FALLEN_ELF, THORN_VINE, FALLEN_ELF_MAGE, NIGHT_STALKER,
        LAVA_GOLEM, FLAME_GHOST, CERBERUS,
        BLACK_KNIGHT, SHADOW_DRAGON, NECROMANCER
    )

    fun getEnemyByName(name: String): EnemyType? {
        return when (name) {
            "slime" -> SLIME
            "rat" -> RAT
            "wild_boar" -> WILD_BOAR
            "giant_ant" -> GIANT_ANT
            "goblin" -> GOBLIN
            "mushroom" -> MUSHROOM
            "wolf" -> WOLF
            "giant_bee" -> GIANT_BEE
            "werewolf" -> WEREWOLF
            "skeleton" -> SKELETON
            "ghost" -> GHOST
            "poison_spider" -> POISON_SPIDER
            "bat" -> BAT
            "cave_worm" -> CAVE_WORM
            "rock_golem" -> ROCK_GOLEM
            "golem" -> GOLEM
            "troll" -> TROLL
            "bandit" -> BANDIT
            "cave_bat" -> CAVE_BAT
            "shadow_ghost" -> SHADOW_GHOST
            "burrower" -> BURROWER
            "mine_troll" -> MINE_TROLL
            "desert_scorpion" -> DESERT_SCORPION
            "sand_worm" -> SAND_WORM
            "frost_slime" -> FROST_SLIME
            "yeti" -> YETI
            "griffin" -> GRIFFIN
            "fallen_elf" -> FALLEN_ELF
            "thorn_vine" -> THORN_VINE
            "fallen_elf_mage" -> FALLEN_ELF_MAGE
            "night_stalker" -> NIGHT_STALKER
            "lava_golem" -> LAVA_GOLEM
            "flame_ghost" -> FLAME_GHOST
            "cerberus" -> CERBERUS
            // "frost_dragon" -> FROST_DRAGON
            "black_knight" -> BLACK_KNIGHT
            "shadow_dragon" -> SHADOW_DRAGON
            "necromancer" -> NECROMANCER
            else -> null
        }
    }
}