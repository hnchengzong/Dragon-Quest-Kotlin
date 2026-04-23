package io.github.hnchengzong.dragonquest.model.npc.shop

import io.github.hnchengzong.dragonquest.model.npc.NPCType
import io.github.hnchengzong.dragonquest.model.npc.npc
import io.github.hnchengzong.dragonquest.model.npc.quest.ObjectiveType

object ShopNpc {
    val shopkeeper_village = npc {
        type(NPCType.SHOPKEEPER)
        name("洛克菲·科尔")
        description("贩卖各种小商品的精明商人，从特洛镇低价进口，高价贩卖。")
        area("village")
        dialogues(
            "来看看我的商品吧！",
            "都是来自洛特的上等好货",
            "保证物美价廉！",
        )
        shop("村庄商店") {
            item("铁剑", 50, "普通铁制长剑", "weapon")
            item("皮盔", 30, "简单的皮质头盔", "armor")
            item("草药", 10, "恢复少量HP", "consumable")
            item("解毒草", 15, "解除中毒状态", "consumable")
        }
        index(11) // 商人是以1X开头的.
    }

    val shopkeeper_town = npc {
        type(NPCType.SHOPKEEPER)
        name("商人布伦特·科尔")
        description("经营着洛特镇的杂货铺，商品种类丰富")
        area("town")
        dialogues(
            "欢迎光临！这里什么都有！",
            "最近生意不错，要看看新货吗？",
            "有从王都运来的好东西哦。",
            "我卖的东西很适合冒险者哦。"
        )
        shop("洛特镇商店") {
            item("钢斧", 680, "沉重的钢制战斧", "weapon")
            item("暗影匕首", 1350, "黑影的致命匕首", "weapon")
            item("冰霜法杖", 1480, "散发寒气的法杖", "weapon")
            item("风语者之弓", 1710, "能够操控风元素的魔法弓", "weapon")
            item("钢制胸甲", 810, "坚固的钢铁胸甲", "armor")
            item("疾风之靴", 1044, "轻盈如风", "armor")
            item("魔法戒指", 936, "蕴含魔力的戒指", "armor")
            item("生命项链", 1170, "赋予佩戴者生命力的项链", "armor")
            item("草药", 153, "恢复中量HP", "consumable")
            item("解毒草", 126, "解除中毒状态", "consumable")
            item("酒", 108, "恢复20点MP", "consumable")
            item("魔力药水", 81, "恢复魔力的蓝色药水", "consumable")
        }
        index(12)
        quest {
            id("shop_town_001")
            title("清除矿坑威胁")
            description("矿坑被魔物占领了，威胁了我们的货品供给，请帮我清除8只洞穴蝙蝠，我会给你报酬的。")
            objective(ObjectiveType.KILL_ENEMY, "cave_bat", "洞穴蝙蝠", 8)
            reward(gold = 250, exp = 180)
        }
    }

    val shopkeeper_capital = npc {
        type(NPCType.SHOPKEEPER)
        name("王都商人杰斯")
        description("奥尔德隆的高级商人，贩卖稀有物品")
        area("capital")
        dialogues(
            "欢迎来到王都最好的商店！",
            "这些都是从各地收集来的珍品。",
            "只有识货的人才能欣赏这些宝物。"
        )
        shop("王都商店") {
            item("烈焰之刃", 2160, "燃烧着火焰的钢剑", "weapon")
            item("雷锤", 2970, "缠绕着闪电的重型战锤", "weapon")
            item("虚空之刃", 3330, "从虚空中凝聚的能量利爪", "weapon")
            item("圣杖", 2430, "被神圣力量祝福的圣杖", "weapon")
            item("毒鞭", 1890, "涂抹着致命毒液的长鞭", "weapon")
            item("大地之长枪", 3060, "由大地精华凝聚而成的长枪", "weapon")
            item("迅捷短刀", 1224, "轻盈无比的短刀", "weapon")
            item("屠龙者", 5040, "传说中的圣剑，专为屠杀恶龙而铸", "weapon")
            item("火焰之剑", 3150, "一把燃烧着火焰的剑", "weapon")
            item("寒冰法杖", 3780, "散发着寒气的法杖", "weapon")
            item("烈焰铠甲", 2880, "燃烧着火焰的魔法铠甲", "armor")
            item("暗影斗篷", 1764, "能够融入阴影的神秘斗篷", "armor")
            item("冰霜板甲", 3330, "覆盖着永恒冰霜的重型铠甲", "armor")
            item("龙鳞铠甲", 5040, "用龙鳞打造的传说级铠甲", "armor")
            item("迅捷戒指", 2250, "提升行动速度的神秘戒指", "armor")
            item("力量戒指", 2700, "大幅提升攻击力的戒指", "armor")
            item("守护戒指", 2556, "提供强大防御力的戒指", "armor")
            item("多重打击项链", 3510, "让每次攻击变成多次打击", "armor")
            item("行动项链", 4320, "使每回合获得额外行动次数", "armor")
            item("高级草药", 504, "恢复大量HP", "consumable")
            item("灵药", 4680, "恢复大量MP", "consumable")
            item("神之祝福", 5760, "完全恢复HP和MP，解除所有异常状态", "consumable")
            item("力量药水", 216, "临时提升攻击力3回合", "consumable")
            item("防御药水", 216, "临时提升防御力3回合", "consumable")
            item("迅捷药水", 243, "临时提升敏捷和闪避率3回合", "consumable")
            item("敏锐药水", 261, "临时提升暴击率3回合", "consumable")
            item("幻影药水", 279, "临时提升闪避率3回合", "consumable")
            item("铁矿石", 324, "基础的锻造材料", "material")
            item("银矿石", 756, "稀有的银色矿石", "material")
            item("金矿石", 1224, "珍贵的金色矿石", "material")
            item("绿宝石", 2100, "翠绿的宝石", "material")
            item("史莱姆凝胶", 189, "从史莱姆身上获取的粘性物质，没什么用但是很好玩。", "material")
            item("狼牙", 252, "野狼的锋利牙齿", "material")
        }
        index(13)
        quest {
            id("shop_capital_001")
            title("讨伐骷髅军团")
            description("王都附近的墓地出现大量骷髅，我希望你消灭10只骷髅战士。")
            objective(ObjectiveType.KILL_ENEMY, "skeleton", "骷髅战士", 10)
            reward(gold = 500, exp = 400)
        }
    }
}
