package io.github.hnchengzong.dragonquest.equip.upgrade

class MaterialEnhancementComponent(
    var attackBonus: Int = 0,
    var defenseBonus: Int = 0,
    var elementalPower: Int = 0,
    val specialEffects: MutableList<String> = mutableListOf()
) {
    fun addAttackBonus(bonus: Int) {
        attackBonus += bonus
    }

    fun addDefenseBonus(bonus: Int) {
        defenseBonus += bonus
    }

    fun addElementalPower(power: Int) {
        elementalPower += power
    }

    fun addSpecialEffect(effect: String) {
        if (!specialEffects.contains(effect)) {
            specialEffects.add(effect)
        }
    }
}
