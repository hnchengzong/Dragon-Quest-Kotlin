package io.github.hnchengzong.dragonquest.world

object WorldBuilder {

    fun worldBuilder(): Map<String, Area> {
        val areas = listOf(
            area {
                id("village")
                name("卡纳村")
                description("自古以来就是一个宁静而偏远的村庄，但总是英雄辈出。")
                minLevel(1)
                hasShop()
                connectsTo("field", "forest")
                index(1)
            },

            area {
                id("field")
                name("荒野")
                description("开阔的荒野，零星四散着废弃的房屋。")
                minLevel(1)
                enemies("slime", "rat", "wild_boar", "giant_ant")
                connectsTo("village", "forest", "tundra")
                index(2)
                enemyCount(3, 5) // 有意为之
            },

            area {
                id("river")
                name("小溪")
                description("平静的小溪，可以在这里安宁的垂钓。")
                minLevel(1)
                connectsTo("village", "forest", "tundra")
                index(3)
            },

            area {
                id("forest")
                name("森林")
                description("茂密的原始森林，鲜有人迹。")
                minLevel(4)
                enemies("goblin", "mushroom", "wolf", "giant_bee", "werewolf")
                connectsTo("field", "cave", "hills")
                index(4)
                enemyCount(1, 3)
            },

            area {
                id("cave")
                name("洞穴")
                description("位于森林深处，散发幽暗的气息。")
                minLevel(7)
                enemies("skeleton", "ghost", "poison_spider", "bat", "cave_worm")
                connectsTo("forest")
                index(5)
                enemyCount(2, 3)
            },

            area {
                id("hills")
                name("丘陵")
                description("十分崎岖，或许这是卡纳村与世隔离的原因之一？")
                minLevel(11)
                enemies("golem", "troll", "bandit")
                connectsTo("forest", "town", "desert")
                index(6)
                enemyCount(2, 3)
            },

            area {
                id("town")
                name("洛特镇")
                description("王国繁荣的中转站，凭借四通八达的商路成为全国第二大城市。")
                minLevel(11)
                connectsTo("hills", "harbor", "mine")
                index(7)
                hasShop()
            },

            area {
                id("harbor")
                name("港口")
                description("洛特镇的港口，每天船来船往，是王国最繁忙的港口之一。")
                minLevel(11)
                connectsTo("town", "capital", "hermit")
                index(8)
            },

            area {
                id("cave2")
                name("地下洞穴")
                description("散发危险的气息。似乎连接着大陆的另一边。")
                minLevel(15)
                enemies("shadow_ghost", "burrower", "cave_bat")
                connectsTo("cave", "volcano")
                index(9)
                enemyCount(2, 3)
            },

            area {
                id("tundra")
                name("苔原")
                description("寒冷、荒芜、一望无际。")
                minLevel(19)
                enemies("frost_slime", "yeti")
                connectsTo("field", "village3", "cold")
                index(10)
                enemyCount(2, 3)
            },

            area {
                id("capital")
                name("奥尔德隆")
                description("一座拥有千年历史的宏伟城市。恶龙的袭击也不能让其黯然失色。")
                minLevel(22)
                connectsTo("harbor")
                index(11)
                hasShop()
            },

            area {
                id("mine")
                name("矿坑")
                description("曾为洛特镇提供优质的矿石，现在已然被魔物侵占。")
                minLevel(24)
                enemies("cave_bat", "shadow_ghost", "burrower", "mine_troll")
                connectsTo("town")
                index(12)
                enemyCount(2, 3)
            },

            area {
                id("desert")
                name("沙漠")
                description("曾经的沃土，现在被干燥和烈日所统治。")
                minLevel(26)
                enemies("desert_scorpion", "sand_worm")
                connectsTo("hills")
                index(13)
                enemyCount(2, 3)
            },

            area {
                id("oasis")
                name("绿洲")
                description("似乎残留着昔日的欢声笑语。绿洲真的存在吗？")
                minLevel(30)
                connectsTo("desert")
                index(14)
            },

            area {
                id("mountains")
                name("群山")
                description("在卡纳村的西边，高耸入云的山峰们如同守卫一样防止别人进入。它们又是谁的造物呢？")
                minLevel(32)
                enemies("rock_golem", "griffin")
                connectsTo("village", "top", "village2", "forest2")
                index(15)
                enemyCount(2, 3)
            },

            area {
                id("top")
                name("世界之巅")
                description("......你，你不应该来这里的。")
                minLevel(150)
                isBossArea(true, "sky_emperor")
                connectsTo("mountains")
                index(16)
                enemyCount(1, 1)
            },

            area {
                id("forest2")
                name("堕落森林")
                description("被邪气侵蚀的精灵在暗处潜伏，伺机而动。随时准备发出致命一击。")
                minLevel(36)
                enemies("fallen_elf", "thorn_vine", "fallen_elf_mage", "night_stalker")
                connectsTo("mountains", "village2")
                index(17)
                enemyCount(2, 3)
            },

            area {
                id("village2")
                name("萨兰村")
                description("精灵们最后的庇护之地。时间仿佛在这里停滞。")
                minLevel(40)
                connectsTo("forest2", "mountains")
                index(18)
                enemyCount(2, 3)
            },

            area {
                id("Moore")
                name("莫尔")
                description("堕落们的精灵的聚集地，以他们首领的名字来命名。")
                minLevel(52)
                enemies("fallen_elf_mage", "night_stalker", "thorn_vine")
                connectsTo("forest2")
                index(19)
                enemyCount(2, 3)
            },

            area {
                id("cold")
                name("寒渊")
                description("极寒之地，一道深不见底的巨大裂缝将冰原隔成两块。对岸的秘密或许会永远被遗忘。")
                minLevel(52)
                isBossArea(true, "frost_dragon")
                connectsTo("village3", "tundra")
                index(20)
                enemyCount(1, 1)
            },

            area {
                id("village3")
                name("艾洛村")
                description("在极寒之地中苦苦挣扎的小村庄。这些年越来越衰败。")
                minLevel(40)
                connectsTo("tundra", "cold")
                index(21)
                enemyCount(2, 3)
            },

            area {
                id("hermit")
                name("瀑布之后")
                description("隐士藏匿的地方，位于东方边缘，极其偏远。")
                minLevel(60)
                connectsTo("harbor")
                index(22)
                enemyCount(2, 3)
            },

            area {
                id("volcano")
                name("火山")
                description("魔王的熔炉。似乎连岩石也在燃烧。灼热的空气会将一切试图讨伐魔王的勇者烧尽。")
                minLevel(60)
                enemies("lava_golem", "flame_ghost", "cerberus")
                connectsTo("desert", "cave2", "end")
                index(23)
                enemyCount(2, 3)
            },

            area {
                id("end")
                name("终焉")
                description("通向魔王城的唯一道路。被魔王的黑色卫队把守，仿佛世界的末日似的。")
                minLevel(72)
                enemies("black_knight", "shadow_dragon", "necromancer")
                connectsTo("volcano", "evil")
                index(24)
                enemyCount(2, 3)
            },

            area {
                id("evil")
                name("魔王城")
                description("你一定能击败它。")
                minLevel(90)
                isBossArea(true, "dragon_lord")
                connectsTo("end")
                index(25)
                enemyCount(1, 1)
            },

            )

        return areas.associateBy { it.id }
    }

    val allAreas: List<Area> by lazy {
        worldBuilder().values.sortedBy { it.index }
    }

    val byId: Map<String, Area> by lazy {
        worldBuilder()
    }

    val byIndex: Map<Int, Area> by lazy {
        worldBuilder().values.associateBy { it.index }
    }
}