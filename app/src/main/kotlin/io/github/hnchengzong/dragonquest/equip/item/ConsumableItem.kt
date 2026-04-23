package io.github.hnchengzong.dragonquest.equip.item

import io.github.hnchengzong.dragonquest.equip.GameItem
import io.github.hnchengzong.dragonquest.equip.ItemType

enum class ItemUsage {
    COMBAT_ONLY,
    NON_COMBAT_ONLY,
    BOTH
}

enum class BuffType {
    ATTACK_BOOST,
    DEFENSE_BOOST,
    AGILITY_BOOST,
    INTELLIGENCE_BOOST,
    CRITICAL_RATE_BOOST,
    DODGE_RATE_BOOST
}

data class TemporaryBuff(
    val effectType: BuffType,
    val value: Int,
    val duration: Int
)

data class ConsumableItem(
    override val name: String,
    override val description: String,
    override val price: Int,
    val usage: ItemUsage,
    val healHp: Int = 0,
    val healMp: Int = 0,
    val cureStatus: Boolean = false,
    val temporaryBuff: TemporaryBuff? = null
) : GameItem {
    override val itemType: ItemType = ItemType.CONSUMABLE
}

object ConsumableCatalog {
    val basicHerb = ConsumableItem(
        name = "草药",
        description = "恢复少量HP",
        price = 10,
        usage = ItemUsage.BOTH,
        healHp = 30
    )

    val herb = ConsumableItem(
        name = "中级草药",
        description = "恢复90点HP",
        price = 153,
        usage = ItemUsage.BOTH,
        healHp = 90
    )

    val advancedHerb = ConsumableItem(
        name = "高级草药",
        description = "恢复大量HP",
        price = 504,
        usage = ItemUsage.BOTH,
        healHp = 270
    )

    val antidote = ConsumableItem(
        name = "解毒草",
        description = "解除中毒状态",
        price = 15,
        usage = ItemUsage.BOTH,
        cureStatus = true
    )

    val ether = ConsumableItem(
        name = "酒",
        description = "恢复60点MP",
        price = 108,
        usage = ItemUsage.BOTH,
        healMp = 60
    )


    val MP_POTION = ConsumableItem(
        name = "魔力药水",
        description = "恢复魔力的蓝色药水",
        price = 81,
        usage = ItemUsage.BOTH,
        healMp = 75
    )

    val ELIXIR = ConsumableItem(
        name = "灵药",
        description = "恢复大量MP",
        price = 4680,
        usage = ItemUsage.BOTH,
        healMp = 300
    )

    val DIVINE_BLESSING = ConsumableItem(
        name = "神之祝福",
        description = "完全恢复HP和MP，解除所有异常状态",
        price = 5760,
        usage = ItemUsage.BOTH,
        healHp = 9999,
        healMp = 9999,
        cureStatus = true
    )

    val STRENGTH_POTION = ConsumableItem(
        name = "力量药水",
        description = "临时提升攻击力3回合",
        price = 216,
        usage = ItemUsage.COMBAT_ONLY,
        temporaryBuff = TemporaryBuff(BuffType.ATTACK_BOOST, 30, 3)
    )

    val IRON_SKIN_POTION = ConsumableItem(
        name = "防御药水",
        description = "临时提升防御力3回合",
        price = 216,
        usage = ItemUsage.COMBAT_ONLY,
        temporaryBuff = TemporaryBuff(BuffType.DEFENSE_BOOST, 24, 3)
    )

    val SWIFT_POTION = ConsumableItem(
        name = "迅捷药水",
        description = "临时提升敏捷和闪避率3回合",
        price = 243,
        usage = ItemUsage.COMBAT_ONLY,
        temporaryBuff = TemporaryBuff(BuffType.AGILITY_BOOST, 18, 3)
    )

    val SHARP_EYE_POTION = ConsumableItem(
        name = "敏锐药水",
        description = "临时提升暴击率3回合",
        price = 261,
        usage = ItemUsage.COMBAT_ONLY,
        temporaryBuff = TemporaryBuff(BuffType.CRITICAL_RATE_BOOST, 45, 3)
    )

    val PHANTOM_POTION = ConsumableItem(
        name = "幻影药水",
        description = "临时提升闪避率3回合",
        price = 279,
        usage = ItemUsage.COMBAT_ONLY,
        temporaryBuff = TemporaryBuff(BuffType.DODGE_RATE_BOOST, 60, 3)
    )

    val allConsumables = listOf(
        basicHerb, herb, advancedHerb, antidote, ether,
        MP_POTION, ELIXIR, DIVINE_BLESSING,
        STRENGTH_POTION, IRON_SKIN_POTION, SWIFT_POTION,
        SHARP_EYE_POTION, PHANTOM_POTION
    )

    fun getItemByName(name: String): ConsumableItem? {
        return allConsumables.find { it.name == name }
    }
}
