package io.github.hnchengzong.dragonquest.equip.armor

import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.equip.EquipmentBuilder
import io.github.hnchengzong.dragonquest.equip.EquipType

object ElementalArmors {
    
    val fireResistantArmor = EquipmentBuilder.createArmor(
        name = "火焰抗性铠甲",
        description = "能够抵抗火焰伤害的铠甲",
        defense = 15,
        price = 800,
        equipType = EquipType.CHEST,
        elementalResistances = mapOf(ElementType.FIRE to 30)
    )

    val iceResistantArmor = EquipmentBuilder.createArmor(
        name = "寒冰抗性斗篷",
        description = "能够抵抗冰霜伤害的斗篷",
        defense = 12,
        price = 750,
        equipType = EquipType.CHEST,
        elementalResistances = mapOf(ElementType.ICE to 35)
    )

    val multiResistantArmor = EquipmentBuilder.createArmor(
        name = "元素守护甲",
        description = "能够抵抗多种元素伤害的传奇铠甲",
        defense = 20,
        price = 1500,
        equipType = EquipType.CHEST,
        elementalResistances = mapOf(
            ElementType.FIRE to 20,
            ElementType.ICE to 20,
            ElementType.LIGHTNING to 20,
            ElementType.POISON to 20
        )
    )
    
    val allElementalArmors = listOf(fireResistantArmor, iceResistantArmor, multiResistantArmor)

    fun getArmorByName(name: String): Armor? {
        return allElementalArmors.find { it.name == name }
    }
}
