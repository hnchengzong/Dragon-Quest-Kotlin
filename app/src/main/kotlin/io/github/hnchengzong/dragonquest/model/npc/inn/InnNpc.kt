package io.github.hnchengzong.dragonquest.model.npc.inn

import io.github.hnchengzong.dragonquest.model.npc.NPCType
import io.github.hnchengzong.dragonquest.model.npc.npc
import io.github.hnchengzong.dragonquest.model.npc.quest.ObjectiveType

object InnNpc {
    val innkeeper_village = npc {
        type(NPCType.INNKEEPER)
        name("旅馆老板奥德里克")
        description("经营着村中破败的小旅馆。旅客总是很少。")
        area("village")
        dialogues(
            "要休息吗？住一晚只需40金币哦。",
            "我们这里提供村子里最好的服务！",
            "唉，生意不景气啊！",
            "好久没见到你这样的年轻人了。",
            "自从魔王入侵后，生意就越来越难做了。"
        )
        inn("村庄旅馆", 40)
        index(1)
        quest {
            id("inn_village_001")
            title("清理地下室的老鼠")
            description("我讨厌该死的老鼠，特别是被魔化的，请帮忙清理5只魔化鼠。")
            objective(ObjectiveType.KILL_ENEMY, "rat", "魔化鼠", 5)
            reward(gold = 50, exp = 30)
        }
        quest {
            id("inn_village_002")
            title("收集铁矿石")
            description("我比较喜欢矿石之类的玩意儿，请帮我收集3个铁矿石。会给你报酬的。")
            objective(ObjectiveType.COLLECT_ITEM, "铁矿石", "铁矿石", 3)
            reward(gold = 80, exp = 40)
        }
    }

    val innkeeper_town = npc {
        type(NPCType.INNKEEPER)
        name("洛特镇旅馆老板")
        description("经营着城镇旅馆。生意繁忙。")
        area("town")
        dialogues(
            "需要休息吗？住一晚只要20金币。",
            "我们这里提供城里最好的服务！",
            "等等，马上就来！",
            "请把行李放到这边。",
            "你说王城是什么？就是奥尔德隆。我有时也叫它王都，都是一个意思了！"
        )
        inn("城镇旅馆", 20)
        index(2)
        quest {
            id("inn_town_001")
            title("驱赶哥布林")
            description("附近的哥布林经常抢劫商路，害的我这儿的客人都减少了，请消灭6只哥布林。")
            objective(ObjectiveType.KILL_ENEMY, "goblin", "哥布林", 6)
            reward(gold = 100, exp = 60)
        }
        quest {
            id("inn_town_002")
            title("采购丝绸")
            description("我听说王城有上好的丝绸，请帮我收集4块丝绸。")
            objective(ObjectiveType.COLLECT_ITEM, "丝绸", "丝绸", 4)
            reward(gold = 120, exp = 50)
        }
    }

    val innkeeper_capital = npc {
        type(NPCType.INNKEEPER)
        name("王都旅馆老板")
        description("经营着王都的旅馆，对冒险者有优惠")
        area("capital")
        dialogues(
            "您需要休息吗？住一晚只需要10金币。",
            "我们会为您提供最好的服务！",
            "欢迎来到王都！",
            "请您到这边来。",
            "唉，这可恶的魔王！"
        )
        inn("首都旅馆", 10)
        index(3)
        quest {
            id("inn_capital_001")
            title("清除骷髅威胁")
            description("有人目击到王都附近的墓穴出现了骷髅，请消灭6只骷髅以保安全。")
            objective(ObjectiveType.KILL_ENEMY, "skeleton", "骷髅", 6)
            reward(gold = 150, exp = 80)
        }
        quest {
            id("inn_capital_002")
            title("收集魔法水晶")
            description("旅馆的魔法核心需要补充能量，请帮我收集2个魔法水晶。")
            objective(ObjectiveType.COLLECT_ITEM, "魔法水晶", "魔法水晶", 2)
            reward(gold = 200, exp = 100)
        }
    }

    val innkeeper_village2 = npc {
        type(NPCType.INNKEEPER)
        name("精灵老板娘艾芙琳")
        description("经营着萨兰村的旅馆，其他精灵常常到这里喝酒聚会，仿佛灾难从未降临似的。并不需要付钱，精灵们也很久没有和外界联系了。")
        area("village2")
        dialogues(
            "需要休息吗？不收你钱，毕竟你是这几年唯一来到这里的人。",
            "你是从哪里来的？这山可不好攀登。",
            "你是卡纳村的吗？不愧是卡纳的后人啊。",
            "呵呵，说起魔王，不知道现在能不能出现像卡纳一样英勇的勇者了。",
            "可惜，魔王只是表面上最大的威胁。他只是那些幕后黑手的傀儡而已。",
            "你要来一杯吗？这可是富含mana的酒哦。"
        )
        inn("萨兰旅馆", 0)
        index(4)
        quest {
            id("inn_village2_001")
            title("净化堕落精灵")
            description("森林中的堕落精灵威胁着村庄的安全，请消灭7只堕落精灵。他们已经自甘堕落、无药可救了。")
            objective(ObjectiveType.KILL_ENEMY, "fallen_elf", "堕落精灵", 7)
            reward(gold = 180, exp = 120)
        }
        quest {
            id("inn_village2_002")
            title("收集祖母绿")
            description("现在精灵们流行收集宝石，请帮我收集3颗祖母绿......只是为了卖货哦。")
            objective(ObjectiveType.COLLECT_ITEM, "祖母绿", "祖母绿", 3)
            reward(gold = 250, exp = 90)
        }
    }

    val innkeeper_village3 = npc {
        type(NPCType.INNKEEPER)
        name("冻土老板李奇")
        description("经营着艾洛村的旅馆，大门紧闭，年久失修。在这里住不需要花费钱，毕竟")
        area("village3")
        dialogues(
            "这里早就已经关门了！不过你想住这里就住这里吧。",
            "这该死的寒冬，这些年越来越冷了......",
            "以前这里还没这么冷。还有零零散散的旅行者来去观赏那个裂缝。也不怕恶龙袭击！",
            "魔王？寒冬已经够受的了，我们可没有精力管这个。魔王估计也看不上这地方。",
            "说起魔王，听传闻他似乎去过寒渊。",
            "唉，粮食也不够了。我还是尽早离开这里吧。"
        )
        inn("废弃旅馆", 0)
        index(5)
        quest {
            id("inn_village3_001")
            title("猎杀雪怪")
            description("雪怪经常在附近出没，威胁我家人的安全，请消灭4只雪怪。")
            objective(ObjectiveType.KILL_ENEMY, "yeti", "雪怪", 4)
            reward(gold = 160, exp = 100)
        }
        quest {
            id("inn_village3_002")
            title("收集钢锭")
            description("我需要一些钢锭，别问为什么。请帮我收集5个钢锭。")
            objective(ObjectiveType.COLLECT_ITEM, "钢锭", "钢锭", 5)
            reward(gold = 140, exp = 70)
        }
    }
}
