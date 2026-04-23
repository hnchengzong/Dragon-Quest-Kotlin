package io.github.hnchengzong.dragonquest.model.npc

import io.github.hnchengzong.dragonquest.model.npc.inn.InnNpc
import io.github.hnchengzong.dragonquest.model.npc.shop.ShopNpc
import io.github.hnchengzong.dragonquest.model.npc.skill.SkillMerchant
import io.github.hnchengzong.dragonquest.model.npc.quest.ObjectiveType

object NpcData {

    val villageChief: NpcWithComponents = npc {
        type(NPCType.SPECIAL)
        name("村长格雷")
        description("在卡纳村生活了一辈子，从未去过远方。现在仍尽职尽责地履行村长的职责。")
        area("village")
        dialogues(
            "咳...咳咳...我没事，上了年纪就是这样。",
            "小心点，年轻人。外面的世界现在很危险，到处都是魔物。",
            "如果你需要武器，可以找洛克菲，他很精明。",
            "祝你好运！卡纳永远庇护你！"
        )
        index(31) // 其余NPC从31开始递增。
        quest {
            id("chief_quest_001")
            title("清除威胁")
            description("荒野出现了很多魔物，我希望你能帮忙清除5只史莱姆保护村民。")
            objective(ObjectiveType.KILL_ENEMY, "slime", "史莱姆", 5)
            reward(gold = 100, exp = 50)
        }
    }

    val villager_old = npc {
        type(NPCType.VILLAGER)
        name("老村民沃尔夫")
        description("在村口晒太阳的老人，经常一动不动的坐着。")
        area("village")
        dialogues(
            "年轻人就是有活力啊。",
            "我年轻时也曾冒险，现在只能在这里回忆了。",
            "听说西边的群山里有秘密。但恐怕只有洛特，甚至是奥尔德隆的高级冒险者才能攀登吧。",
            "我听说西方是精灵们居住的地方。",
            "北边是寒冷的苔原，一直通到极寒的寒渊。听说那儿有极光，有深不见底的裂缝，对岸是神明的居所，可惜我到艾洛村就止步不前了。",
            "丘陵的南部据说以前是一片沃土，后来魔王袭击，就成了沙漠。一直向南方出发，经过火山似乎就是魔王城了。",
            "一直向西，经过森林和丘陵就是洛特镇了，继续向西就是奥尔德隆。"

        )
        index(32)
    }

    val villager_child = npc {
        type(NPCType.VILLAGER)
        name("顽皮的孩子")
        description("在村里跑来跑去的小孩")
        area("village")
        dialogues(
            "我也要像卡纳一样成为一名伟大的勇者啊",
            "我也想出去冒险，但可惜妈妈总是觉得危险。",
            "我的父亲温特可是个伟大的英雄哦，他是王都的骑士长哦！现在应该在巡视",
            "你们都做什么啊？外面的世界都有什么啊？",
            "我好想出去看看，但妈妈说就连东北边的田野都是危险的。",
            "唉，爸爸，你怎么一直都不回来。"
        )
        index(33)
    }

    val townGuard = npc {
        type(NPCType.VILLAGER)
        name("洛特镇卫兵")
        description("守护洛特镇的年轻卫兵")
        area("town")
        dialogues(
            "洛特镇欢迎所有守法的旅人。",
            "最近矿坑不太平，你可得小心点。",
            "港口那边很热闹，你可以去那逛逛。"
        )
        index(34)
        quest {
            id("guard_town_001")
            title("巡逻丘陵地带")
            description("丘陵地区出现了一群强盗，希望你能消灭那6个强盗维护商路安全。")
            objective(ObjectiveType.KILL_ENEMY, "bandit", "强盗", 6)
            reward(gold = 300, exp = 220)
        }
    }

    val townMerchant = npc {
        type(NPCType.VILLAGER)
        name("旅行商人")
        description("从各地来到洛特镇的行商")
        area("town")
        dialogues(
            "我从王都来，那边可真儿气派。",
            "我听说沙漠那边有个绿洲，在东南边。但似乎没有人亲眼见过。",
            "听说火山深处，魔王城前有一个被称作终焉的地方，被魔王的亲信把守着。"
        )
        index(35)
    }

    val capitalNoble = npc {
        type(NPCType.VILLAGER)
        name("贵族侍从克雷恩")
        description("奥尔德隆一名贵族的随从")
        area("capital")
        dialogues(
            "王都是王国的心脏，自然是繁华无比。",
            "主人正在筹备宴会，没时间见你。",
            "从港口来的商船每天都会为这里带来各地的珍宝。"
        )
        index(36)
        quest {
            id("noble_capital_001")
            title("清理墓地亡灵")
            description("王都墓地的亡灵越来越猖獗，请消灭8只幽灵净化这片区域。")
            objective(ObjectiveType.KILL_ENEMY, "ghost", "幽灵", 8)
            reward(gold = 450, exp = 350)
        }
    }

    val capitalScholar = npc {
        type(NPCType.VILLAGER)
        name("学者")
        description("在王都图书馆研究的学者")
        area("capital")
        dialogues(
            "我在研究古代历史，这里有很多珍贵文献。",
            "传说卡纳打败魔王并建立了这个国家，这不一定是假的。",
            "卡纳村真是人才辈出啊，莱尔和温特可以说是卡纳村最厉害的一位了。",
            "在魔王袭击这里的时候，莱尔和韦尔斯、温特联手击退了魔王，虽然温特牺牲了，韦尔斯和莱尔也深受重伤。",
            "奇怪，不知为何魔王总是两百年就会出现一次。",
            "传说西方的群山里，世界的最高点住着一名强大的存在。他是世界上最强的人类。",
            "寒渊的冰霜巨龙是诸神的守护者...世上怎么可能有神明存在啊！",
            "洛特镇南边曾经是伊尔顿————最繁华的地区。可惜魔王摧毁了它。"
        )
        index(37)
    }

    val oasisTraveler = npc {
        type(NPCType.VILLAGER)
        name("沙漠旅者")
        description("在绿洲休息的旅行者，满身沙尘")
        area("oasis")
        dialogues(
            "这片绿洲是沙漠中的生命之源。",
            "我几乎穿越了整个沙漠才到达这里。",
            "西边的火山区域非常危险，要小心。",
            "唉，过去这里可是伊尔顿的中心地区。现在......",
        )
        index(38)
    }

    val village2_elf = npc {
        type(NPCType.VILLAGER)
        name("精灵奈菲莉")
        description("活泼可爱的小姑娘，她的笑容让人安心。")
        area("village2")
        dialogues(
            "冒险者，外面的世界是什么样的呀？",
            "要不要尝尝我烤的浆果派？",
            "我觉得你一定能打败魔王的。",
        )
    }


    val oasisHermit = npc {
        type(NPCType.VILLAGER)
        name("隐士")
        description("居住在世界边缘的神秘老人")
        area("hermit")
        dialogues(
            "我已经在这里生活了很多年。",
            "这是考验。",
            "不要被幻象迷惑。",
            "这些是徒劳的。",
            "只是一个又一个的循环。",
            "都是棋子。",
            "是的，他目睹了这一切，却无能为力。"
        )
        index(40)
    }

    val village3_elder = npc {
        type(NPCType.VILLAGER)
        name("艾洛村长者")
        description("面容憔悴的老人，为村庄的粮食短缺而担忧")
        area("village3")
        dialogues(
            "今年的收成太差了...",
            "如果你能带来些粮食回来，我们会非常感激。",
        )
        index(41)
        // quest {
        //     id("village3_fish_quest")
        //     title("粮食援助")
        //     description("艾洛村粮食不足，请从小溪钓5条鱼来帮助村民。")
        //     objective(ObjectiveType.COLLECT_ITEM, "小鱼", "小鱼", 5)
        //     reward(gold = 80, exp = 60)
        // }
    }

    val village3_child = npc {
        type(NPCType.VILLAGER)
        name("饥饿的孩子")
        description("瘦弱的小孩，眼神中充满渴望")
        area("village3")
        dialogues(
            "我好饿...",
            "好像吃鱼啊...",
            "您能给我些食物吗？求求了。"
        )
        index(42)
    }

    val innkeeper_village = InnNpc.innkeeper_village
    val innkeeper_town = InnNpc.innkeeper_town
    val innkeeper_capital = InnNpc.innkeeper_capital
    val innkeeper_village2: NpcWithComponents = InnNpc.innkeeper_village2
    val innkeeper_village3 = InnNpc.innkeeper_village3

    val shopkeeper_village = ShopNpc.shopkeeper_village
    val shopkeeper_town = ShopNpc.shopkeeper_town
    val shopkeeper_capital = ShopNpc.shopkeeper_capital

    val skillMerchant_village = SkillMerchant.merchant_village
    val skillMerchant_town = SkillMerchant.merchant_town
    val skillMerchant_capital = SkillMerchant.merchant_capital
    val skillMerchant_oasis = SkillMerchant.merchant_oasis

    val allNpcs = listOf(
        villageChief, villager_old, villager_child,
        innkeeper_village, shopkeeper_village, skillMerchant_village,
        townGuard, townMerchant,
        innkeeper_town, shopkeeper_town, skillMerchant_town,
        capitalNoble, capitalScholar,
        innkeeper_capital, shopkeeper_capital, skillMerchant_capital,
        innkeeper_village2, innkeeper_village3,
        oasisTraveler, oasisHermit, skillMerchant_oasis,
        village3_elder, village3_child
    )

    fun getNpcsByArea(areaId: String): List<NpcWithComponents> {
        return allNpcs.filter { it.npc.area == areaId }
    }

    fun getNpcByIndex(index: Int): NpcWithComponents? {
        return allNpcs.find { it.npc.index == index }
    }
}