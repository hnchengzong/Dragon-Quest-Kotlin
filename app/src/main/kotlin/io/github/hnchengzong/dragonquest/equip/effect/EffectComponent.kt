package io.github.hnchengzong.dragonquest.equip.effect

data class EffectComponent(
    val hitRate: Double = 0.0,
    val dodgeRate: Double = 0.0,
    val lifeSteal: Double = 0.0,
    val manaRegen: Int = 0,
    val hpRegen: Int = 0,
    val extraAttack: Int = 0,
    val extraDefense: Int = 0,
    val extraActions: Int = 0,
    val extraAttacks: Int = 0,
) {
    fun hasEffects() = hitRate > 0 || dodgeRate > 0 || lifeSteal > 0 || 
                       manaRegen > 0 || hpRegen > 0 || extraAttack > 0 || extraDefense > 0 ||
                       extraActions > 0 || extraAttacks > 0

    fun getEffectDescription(): List<String> {
        val effects = mutableListOf<String>()
        if (hitRate > 0) effects.add("命中率 +${hitRate * 100}%")
        if (dodgeRate > 0) effects.add("闪避率 +${dodgeRate * 100}%")
        if (lifeSteal > 0) effects.add("吸血 ${lifeSteal * 100}%")
        if (manaRegen > 0) effects.add("每回合回复 $manaRegen MP")
        if (hpRegen > 0) effects.add("每回合回复 $hpRegen HP")
        if (extraAttack > 0) effects.add("攻击力 +$extraAttack")
        if (extraDefense > 0) effects.add("防御力 +$extraDefense")
        if (extraActions > 0) effects.add("每回合额外行动 +$extraActions")
        if (extraAttacks > 0) effects.add("每次攻击多段打击 +$extraAttacks")
        return effects
    }
}
