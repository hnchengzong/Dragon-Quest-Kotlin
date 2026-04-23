package io.github.hnchengzong.dragonquest.world

data class GameEvent(
    val id: String,
    val title: String,
    val description: String,
    val areaId: String,
    val choices: List<EventChoice>,
    val isDangerous: Boolean = false
)

data class EventChoice(
    val text: String,
    val resultText: String,
    val effects: List<Effect>
)

sealed interface Effect {
    data class GainGold(val amount: Int) : Effect
    data class LoseGold(val amount: Int) : Effect
    data class GainHp(val amount: Int) : Effect
    data class LoseHp(val amount: Int) : Effect
    data class GainExp(val amount: Int) : Effect
    data class MarkEventComplete(val eventId: String) : Effect
}

object EventRegistry {

    private val events = mutableListOf<GameEvent>()

    fun register(event: GameEvent) {
        events.add(event)
    }

    fun getEventsByArea(areaId: String): List<GameEvent> {
        return events.filter { it.areaId == areaId }
    }

    fun getSafeEventsByArea(areaId: String): List<GameEvent> {
        return events.filter { it.areaId == areaId && !it.isDangerous }
    }

    fun initDefaultEvents() {
        register(
            GameEvent(
                id = "trap_treasure_field",
                title = "神秘的箱子",
                description = "你在草丛中发现了一个奇怪的箱子。",
                areaId = "field",
                isDangerous = true,
                choices = listOf(
                    EventChoice(
                        text = "直接打开",
                        resultText = "宝箱有陷阱！但里面确实有几个金币。",
                        effects = listOf(
                            Effect.LoseHp(20),
                            Effect.GainGold(50),
                            Effect.MarkEventComplete("trap_treasure_field")
                        )
                    ),
                    EventChoice(
                        text = "仔细检查",
                        resultText = "你发现了陷阱并离开",
                        effects = listOf(
                            Effect.GainExp(10),
                            Effect.MarkEventComplete("trap_treasure_field")
                        )
                    ),
                    EventChoice(
                        text = "离开",
                        resultText = "你选择了安全，转身离开。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "field_wandering_poet",
                title = "流浪诗人",
                description = "一位吟游诗人在路边弹奏着竖琴，吟唱史诗。",
                areaId = "field",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "聆听史诗",
                        resultText = "诗人讲述了出生自卡纳村的开国大臣罗恩的传说，以及他如何为卡纳立下汗马功劳，又听信谗言而谋反，最后被处决的故事。你的心灵受到了启发。",
                        effects = listOf(
                            Effect.GainExp(18),
                            Effect.MarkEventComplete("field_wandering_poet")
                        )
                    ),
                    EventChoice(
                        text = "赠送金币（30金币）",
                        resultText = "诗人为你的慷慨所感动，唱了一首专属于你的赞歌。你的精神似乎也恢复了不少",
                        effects = listOf(
                            Effect.LoseGold(30),
                            Effect.GainExp(72),
                            Effect.GainHp(80),
                            Effect.MarkEventComplete("field_wandering_poet")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "field_old_soldier",
                title = "老兵的回忆",
                description = "一位独眼老兵坐在路边，他的身上布满了伤痕。",
                areaId = "field",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "倾听战斗经历",
                        resultText = "老兵分享了他在保卫洛特镇的战斗经验，这些都是军人们用生命换来的经验。",
                        effects = listOf(
                            Effect.GainExp(25),
                            Effect.MarkEventComplete("field_old_soldier")
                        )
                    ),
                    EventChoice(
                        text = "提供食物（50金币）",
                        resultText = "老兵感激地接受了你的款待，并传授了你一些独门绝技。",
                        effects = listOf(
                            Effect.GainGold(50),
                            Effect.GainExp(75),
                            Effect.MarkEventComplete("field_old_soldier")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "lost_traveler_forest",
                title = "迷路的旅人",
                description = "一位旅人被强盗抢劫，向你求助。",
                areaId = "forest",
                isDangerous = true,
                choices = listOf(
                    EventChoice(
                        text = "给予帮助（消耗50金币）",
                        resultText = "旅人感激地接受了你的帮助，并告诉你他经商的经验。",
                        effects = listOf(
                            Effect.LoseGold(50),
                            Effect.GainExp(50),
                            Effect.MarkEventComplete("lost_traveler_forest")
                        )
                    ),
                    EventChoice(
                        text = "拒绝",
                        resultText = "你直接拒绝并离开了。毕竟你没有必要帮助他。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "forest_ancient_spring",
                title = "神秘泉水",
                description = "森林深处有一汪清澈的泉水，水面闪烁着奇异的光芒。",
                areaId = "forest",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "饮用泉水",
                        resultText = "泉水甘甜无比，你感到全身充满了活力。",
                        effects = listOf(
                            Effect.GainHp(100),
                            Effect.GainExp(20),
                            Effect.MarkEventComplete("forest_ancient_spring")
                        )
                    ),
                    EventChoice(
                        text = "装一瓶带走",
                        resultText = "你将泉水装入瓶中，这或许能卖个好价钱。",
                        effects = listOf(
                            Effect.GainGold(90),
                            Effect.GainExp(20),
                            Effect.MarkEventComplete("forest_ancient_spring")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "village_story2",
                title = "卡纳雕像",
                description = "在这偏僻贫穷的村庄中，树立着一座气派的雕像。",
                areaId = "village",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "驻足观看",
                        resultText = "看到卡纳的英姿，这使你充满了决心。",
                        effects = listOf(
                            Effect.GainExp(30),
                            Effect.MarkEventComplete("village_story2")
                        )
                    ),
                    EventChoice(
                        text = "直接离开",
                        resultText = "你还有其他事要做，就直接离开了。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "village_story",
                title = "村民的故事",
                description = "一位老人向你讲述村子过去的传说。",
                areaId = "village",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "认真聆听",
                        resultText = "你听到了关于勇者卡纳消灭恶龙、建立王朝的古老传说。虽然你知道这是虚假的，但还是获得了启发。",
                        effects = listOf(
                            Effect.GainExp(14),
                            Effect.MarkEventComplete("village_story")
                        )
                    ),
                    EventChoice(
                        text = "礼貌离开",
                        resultText = "你向老人点头致意后离开。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "town_rumor",
                title = "洛特镇的传闻",
                description = "酒馆里的人在谈论矿坑的异常动静。",
                areaId = "town",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "打听消息",
                        resultText = "在安全的矿坑区域中，有人听到矿坑深处传来了奇怪的声音，还有人似乎遇到了鬼打墙。",
                        effects = listOf(
                            Effect.GainExp(6),
                            Effect.MarkEventComplete("town_rumor")
                        )
                    ),
                    EventChoice(
                        text = "不感兴趣",
                        resultText = "你继续喝你的酒，没有理会这些传闻。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "capital_news",
                title = "王都的消息",
                description = "守卫告诉你最近不太平静。",
                areaId = "capital",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "询问详情",
                        resultText = "守卫说魔物活动频繁，魔物的势力正不断向四处扩张，你建议做好准备再出发。",
                        effects = listOf(
                            Effect.GainExp(5),
                            Effect.MarkEventComplete("capital_news")
                        )
                    ),
                    EventChoice(
                        text = "表示感谢",
                        resultText = "你感谢守卫的提醒。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "capital_library",
                title = "王都图书馆",
                description = "你的学者朋友邀请你参观珍贵的古籍收藏。",
                areaId = "capital",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "接受邀请",
                        resultText = "你看到了记载着元素反应和仿太的卷轴，对魔法有了更深的理解。",
                        effects = listOf(
                            Effect.GainExp(40),
                            Effect.MarkEventComplete("capital_library")
                        )
                    ),
                    EventChoice(
                        text = "婉言谢绝",
                        resultText = "你感谢学者的善意，但还有其他事情要做。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "oasis_mirage",
                title = "绿洲的幻象",
                description = "在沙漠的酷热中，你似乎看到了绿洲中的奇异景象。",
                areaId = "oasis",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "走近观察",
                        resultText = "那只是海市蜃楼，但你在沙中发现了一些金币。这些东西是从哪里来的呢？",
                        effects = listOf(
                            Effect.GainGold(50),
                            Effect.MarkEventComplete("oasis_mirage")
                        )
                    ),
                    EventChoice(
                        text = "保持警惕",
                        resultText = "你选择相信自己的判断，没有被幻象迷惑。突然，你开始感到开悟。",
                        effects = listOf(
                            Effect.GainExp(240),
                            Effect.MarkEventComplete("oasis_mirage")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "oasis_traveler",
                title = "疲惫的旅者",
                description = "一位旅者在绿洲休息，看起来经历了漫长的旅程。",
                areaId = "oasis",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "分享水源",
                        resultText = "旅者感激地接受了你的帮助，并告诉你沙漠深处的秘密路径。",
                        effects = listOf(
                            Effect.GainExp(55),
                            Effect.MarkEventComplete("oasis_traveler")
                        )
                    ),
                    EventChoice(
                        text = "独自休息",
                        resultText = "你在绿洲补充了水分，准备继续前行。",
                        effects = emptyList()
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "oasis_ruins",
                title = "遗迹的残垣",
                description = "绿洲边缘有一些古老的建筑遗迹，似乎曾是繁华的城市。",
                areaId = "oasis",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "探索遗迹",
                        resultText = "你在废墟中找到了一些有价值的东西。它们也算是记录了这片土地昔日的辉煌。",
                        effects = listOf(
                            Effect.GainExp(45),
                            Effect.GainGold(50),
                            Effect.MarkEventComplete("oasis_ruins")
                        )
                    ),
                    EventChoice(
                        text = "远处观赏",
                        resultText = "你站在远处凝视遗迹，感受着历史的沧桑。一阵风从远处吹来......",
                        effects = listOf(
                            Effect.GainExp(120),
                            Effect.MarkEventComplete("oasis_ruins")
                        )
                    )
                )
            )
        )






        register(
            GameEvent(
                id = "cave_crystal_cavern",
                title = "水晶洞窟",
                description = "洞穴深处有一个巨大的洞窟，四周都是晶莹剔透的水晶。",
                areaId = "cave",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "采集高品质水晶",
                        resultText = "你小心翼翼地采集了几块完美无瑕的水晶，它们价值连城。",
                        effects = listOf(
                            Effect.GainGold(280),
                            Effect.GainExp(40),
                            Effect.MarkEventComplete("cave_crystal_cavern")
                        )
                    ),
                    EventChoice(
                        text = "研究水晶能量",
                        resultText = "你观察到水晶中蕴含的神秘能量，对魔法有了更深的理解。",
                        effects = listOf(
                            Effect.GainExp(210),
                            Effect.MarkEventComplete("cave_crystal_cavern")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "town_orphan",
                title = "孤儿的请求",
                description = "一个瘦小的孤儿拉住你的衣角，眼中含着泪水。",
                areaId = "town",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "给予帮助（50金币）",
                        resultText = "孤儿感激涕零。",
                        effects = listOf(
                            Effect.LoseGold(50),
                            Effect.GainExp(90),
                            Effect.MarkEventComplete("town_orphan")
                        )
                    ),
                    EventChoice(
                        text = "安慰并鼓励",
                        resultText = "你温柔地安慰了孤儿，他露出了久违的笑容。",
                        effects = listOf(
                            Effect.GainExp(30),
                            Effect.GainHp(10),
                            Effect.MarkEventComplete("town_orphan")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "town_alchemist",
                title = "炼金术士的实验",
                description = "一位疯狂的炼金术士正在寻找实验志愿者。",
                areaId = "town",
                isDangerous = true,
                choices = listOf(
                    EventChoice(
                        text = "自愿参与实验",
                        resultText = "虽然过程痛苦，但你的身体发生了奇妙的变化。",
                        effects = listOf(
                            Effect.GainExp(160),
                            Effect.GainHp(140),
                            Effect.MarkEventComplete("town_alchemist")
                        )
                    ),
                    EventChoice(
                        text = "提供材料支持（消耗材料）",
                        resultText = "炼金术士成功完成了实验，作为回报给了经验药剂。",
                        effects = listOf(
                            Effect.GainGold(120),
                            Effect.GainExp(45),
                            Effect.MarkEventComplete("town_alchemist")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "mine_ghost_miner",
                title = "矿工的幽灵",
                description = "在矿坑深处，你看到了一个半透明的矿工身影。",
                areaId = "mine",
                isDangerous = true,
                choices = listOf(
                    EventChoice(
                        text = "与其对话",
                        resultText = "幽灵告诉你宝石的秘密位置，然后消散在空气中。",
                        effects = listOf(
                            Effect.GainGold(360),
                            Effect.GainExp(40),
                            Effect.MarkEventComplete("mine_ghost_miner")
                        )
                    ),
                    EventChoice(
                        text = "为其祈祷安息",
                        resultText = "你为逝去的矿工祈祷，他的灵魂得到了安宁。矿洞似乎也在祝福着你们。",
                        effects = listOf(
                            Effect.GainExp(180),
                            Effect.GainHp(160),
                            Effect.MarkEventComplete("mine_ghost_miner")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "desert_nomad_chief",
                title = "游者",
                description = "沙漠游者的首领邀请你参加他们的篝火聚会。",
                areaId = "desert",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "参加晚会",
                        resultText = "你在篝火旁聆听了这里的过去，以及他们的生存之道，获得了智慧和友谊。",
                        effects = listOf(
                            Effect.GainExp(95),
                            Effect.GainGold(70),
                            Effect.MarkEventComplete("desert_nomad_chief")
                        )
                    ),
                    EventChoice(
                        text = "学习生存技巧",
                        resultText = "首领亲自传授你在这种极端环境中生存的方法。",
                        effects = listOf(
                            Effect.GainExp(180),
                            Effect.MarkEventComplete("desert_nomad_chief")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "mountain_monastery",
                title = "隐士修道院",
                description = "云雾缭绕的山顶上有一座神秘的修道院。",
                areaId = "mountains",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "拜访僧侣",
                        resultText = "僧侣们与你分享修行之道，你的心灵得到了升华。",
                        effects = listOf(
                            Effect.GainExp(430),
                            Effect.GainHp(170),
                            Effect.MarkEventComplete("mountain_monastery")
                        )
                    ),
                    EventChoice(
                        text = "参与晨练",
                        resultText = "你跟随僧侣们进行了清晨的修行，体魄得到了锻炼。",
                        effects = listOf(
                            Effect.GainExp(585),
                            Effect.MarkEventComplete("mountain_monastery")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "tundra_frozen_village",
                title = "冰封村落",
                description = "雪原上有一个被冰雪覆盖的小村庄，村民们生活艰难。",
                areaId = "tundra",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "捐赠物资（180金币）",
                        resultText = "村民们对你的善举感激不尽，长老赠与你祖传的宝物。",
                        effects = listOf(
                            Effect.LoseGold(180),
                            Effect.GainExp(390),
                            Effect.MarkEventComplete("tundra_frozen_village")
                        )
                    ),
                    EventChoice(
                        text = "帮助他们狩猎",
                        resultText = "你帮助村民猎取了足够的食物，他们分享了御寒的技巧。",
                        effects = listOf(
                            Effect.GainExp(375),
                            Effect.LoseHp(180),
                            Effect.MarkEventComplete("tundra_frozen_village")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "volcano_dragon_nest",
                title = "龙巢遗迹",
                description = "火山口附近有一个巨大的巢穴，里面残留着影龙的气息。",
                areaId = "volcano",
                isDangerous = true,
                choices = listOf(
                    EventChoice(
                        text = "搜寻龙蛋化石",
                        resultText = "你找到了珍贵的龙蛋化石，对收藏家来说这是无价的宝物。",
                        effects = listOf(
                            Effect.GainGold(900),
                            Effect.GainExp(120),
                            Effect.MarkEventComplete("volcano_dragon_nest")
                        )
                    ),
                    EventChoice(
                        text = "研究龙族文明和魔法",
                        resultText = "通过遗迹中的壁画和文字，你了解了龙族在人类建立文明以前的辉煌历史，以及突然消失的谜团。",
                        effects = listOf(
                            Effect.GainExp(860),
                            Effect.MarkEventComplete("volcano_dragon_nest")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "capital_secret_passage",
                title = "王都密道",
                description = "在王都的某个角落，你发现了一条隐藏的地下通道。",
                areaId = "capital",
                isDangerous = true,
                choices = listOf(
                    EventChoice(
                        text = "探索密道",
                        resultText = "密道通向一个古老的宝库，你获得了丰厚的战利品。",
                        effects = listOf(
                            Effect.GainGold(450),
                            Effect.GainExp(40),
                            Effect.MarkEventComplete("capital_secret_passage")
                        )
                    ),
                    EventChoice(
                        text = "记录位置后离开",
                        resultText = "你记下了密道的位置，准备日后再来探索。",
                        effects = listOf(
                            Effect.GainExp(30),
                            Effect.MarkEventComplete("capital_secret_passage")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "capital_royal_library",
                title = "皇家图书馆禁书区",
                description = "图书管理员悄悄带你进入了平时不对外开放的禁书区。",
                areaId = "capital",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "研读古代典籍",
                        resultText = "你阅读了记载着失落文明的古籍，知识量暴增。",
                        effects = listOf(
                            Effect.GainExp(180),
                            Effect.MarkEventComplete("capital_royal_library")
                        )
                    ),
                    EventChoice(
                        text = "抄录珍贵文献",
                        resultText = "你抄录了一些珍贵的资料，这些知识价值连城。",
                        effects = listOf(
                            Effect.GainGold(280),
                            Effect.GainExp(90),
                            Effect.MarkEventComplete("capital_royal_library")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "end_broken_statue",
                title = "破碎的神像",
                description = "在魔王城前，你看到一尊被摧毁的古老神像。",
                areaId = "end",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "修复神像",
                        resultText = "你用尽力量修复了神像，神明赐予你祝福。",
                        effects = listOf(
                            Effect.GainExp(1000),
                            Effect.GainHp(1200),
                            Effect.GainGold(2000),
                            Effect.MarkEventComplete("end_broken_statue")
                        )
                    ),
                    EventChoice(
                        text = "在神像前祈祷",
                        resultText = "你虔诚地祈祷，感受到了神圣的力量。",
                        effects = listOf(
                            Effect.GainExp(2000),
                            Effect.GainHp(8000),
                            Effect.MarkEventComplete("end_broken_statue")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "hills_stone_giant_ruins",
                title = "石巨人废墟",
                description = "丘陵地带散落着巨大石块的残骸，似乎是某种古代构造体。",
                areaId = "hills",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "研究构造原理",
                        resultText = "通过分析石块的结构，你对石巨人的攻击和防御有了新认识。",
                        effects = listOf(
                            Effect.GainExp(90),
                            Effect.MarkEventComplete("hills_stone_giant_ruins")
                        )
                    ),
                    EventChoice(
                        text = "收集稀有石材",
                        resultText = "你收集了一些特殊的石材，它们可以用来制作强力装备。",
                        effects = listOf(
                            Effect.GainGold(140),
                            Effect.GainExp(35),
                            Effect.MarkEventComplete("hills_stone_giant_ruins")
                        )
                    )
                )
            )
        )

        register(
            GameEvent(
                id = "forest2_elven_ruins",
                title = "精灵遗迹",
                description = "森林深处隐藏着精灵族留下的古老遗迹。",
                areaId = "forest2",
                isDangerous = false,
                choices = listOf(
                    EventChoice(
                        text = "解读精灵文字",
                        resultText = "你成功解读了部分文字，获得了精灵的智慧传承。",
                        effects = listOf(
                            Effect.GainExp(340),
                            Effect.GainGold(100),
                            Effect.MarkEventComplete("forest2_elven_ruins")
                        )
                    ),
                    EventChoice(
                        text = "寻找隐藏宝藏",
                        resultText = "在遗迹的密室中，你发现了精灵族遗留的财宝。",
                        effects = listOf(
                            Effect.GainGold(560),
                            Effect.GainExp(80),
                            Effect.MarkEventComplete("forest2_elven_ruins")
                        )
                    )
                )
            )
        )
    }
}