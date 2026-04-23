package io.github.hnchengzong.dragonquest.equip.weapon

import io.github.hnchengzong.dragonquest.battle.ElementType

object ElementalWeapons { // 只存放着部分元素武器

    val FIRE_SWORD = WeaponBuilder(101, "火焰之剑", 25)
        .description("燃烧着火焰的剑")
        .value(500)
        .category(WeaponCategory.SWORD)
        .levelRequirement(5)
        .elementType(ElementType.FIRE)
        .build()

    val ICE_STAFF = WeaponBuilder(102, "寒冰法杖", 20)
        .description("散发着寒气的法杖")
        .value(600)
        .category(WeaponCategory.STAFF)
        .levelRequirement(7)
        .elementType(ElementType.ICE)
        .build()

    val LIGHTNING_DAGGER = WeaponBuilder(103, "闪电匕首", 18)
        .description("闪烁着电光的匕首")
        .value(450)
        .category(WeaponCategory.DAGGER)
        .levelRequirement(6)
        .elementType(ElementType.LIGHTNING)
        .build()

    val POISON_WHIP = WeaponBuilder(104, "毒液鞭", 15)
        .description("涂抹剧毒的鞭子")
        .value(400)
        .category(WeaponCategory.WHIP)
        .levelRequirement(4)
        .elementType(ElementType.POISON)
        .build()

    val allElementalWeapons = listOf(FIRE_SWORD, ICE_STAFF, LIGHTNING_DAGGER, POISON_WHIP)
}
