package io.github.hnchengzong.dragonquest.equip.weapon

import io.github.hnchengzong.dragonquest.equip.EquipData
import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.CriticalComponent
import io.github.hnchengzong.dragonquest.equip.effect.EffectComponent
import io.github.hnchengzong.dragonquest.equip.upgrade.UpgradeComponent
import io.github.hnchengzong.dragonquest.equip.upgrade.MaterialEnhancementComponent

enum class WeaponCategory(val displayName: String) {
    SWORD("剑"),
    AXE("斧"),
    SPEAR("枪"),
    BOW("弓"),
    STAFF("法杖"),
    DAGGER("匕首"),
    HAMMER("锤"),
    WAND("魔杖"),
    CLAW("爪"),
    WHIP("鞭")
}


class WeaponBuilder(
    private val id: Int,
    private val name: String,
    private val attack: Int,
) {
    private var description: String = ""
    private var value: Int = 0
    private var category: WeaponCategory = WeaponCategory.SWORD
    private var levelRequirement: Int = 1
    private var defense: Int = 0
    private var criticalRate: Double = 0.0
    private var criticalDamage: Double = 1.5
    private var specialEffect: String? = null
    private var elementType: io.github.hnchengzong.dragonquest.battle.ElementType =
        io.github.hnchengzong.dragonquest.battle.ElementType.PHYSICAL
    private var effectComponent: EffectComponent? = null
    private var upgradeComponent: UpgradeComponent? = null

    fun description(desc: String): WeaponBuilder {
        this.description = desc
        return this
    }

    fun value(v: Int): WeaponBuilder {
        this.value = v
        return this
    }

    fun category(cat: WeaponCategory): WeaponBuilder {
        this.category = cat
        return this
    }

    fun levelRequirement(level: Int): WeaponBuilder {
        this.levelRequirement = level
        return this
    }

    fun defense(def: Int): WeaponBuilder {
        this.defense = def
        return this
    }

    fun critical(rate: Double, damage: Double = 1.5): WeaponBuilder {
        this.criticalRate = rate
        this.criticalDamage = damage
        return this
    }

    fun specialEffect(effect: String): WeaponBuilder {
        this.specialEffect = effect
        return this
    }

    fun elementType(type: io.github.hnchengzong.dragonquest.battle.ElementType): WeaponBuilder {
        this.elementType = type
        return this
    }

    fun effect(block: EffectBuilder.() -> Unit): WeaponBuilder {
        val builder = EffectBuilder()
        block(builder)
        this.effectComponent = builder.build()
        return this
    }

    fun upgradable(
        maxLevel: Int = 10,
        attackPerLevel: Int = 2,
        defensePerLevel: Int = 1,
        skills: Map<Int, String> = emptyMap(),
        extraAttacksPerLevel: Int = 0
    ): WeaponBuilder {
        this.upgradeComponent = UpgradeComponent(
            maxLevel = maxLevel,
            currentLevel = 0,
            attackPerLevel = attackPerLevel,
            defensePerLevel = defensePerLevel,
            extraAttacksPerLevel = extraAttacksPerLevel,
            skillUnlockLevels = skills
        )
        return this
    }

    fun build(): Weapon {
        val equipData = EquipData(
            type = EquipType.WEAPON,
            name = name,
            description = description,
            value = value,
            attack = attack,
            defense = defense,
        )

        val criticalComponent = if (criticalRate > 0 || criticalDamage != 1.5) {
            CriticalComponent(criticalRate = criticalRate, criticalDamage = criticalDamage)
        } else null

        return Weapon(
            id = id,
            equipData = equipData,
            attack = attack,
            defense = defense,
            category = category,
            levelRequirement = levelRequirement,
            criticalComponent = criticalComponent,
            specialEffect = specialEffect,
            elementType = elementType,
            effectComponent = effectComponent,
            upgradeComponent = upgradeComponent,
        )
    }

    class EffectBuilder {
        private var hitRate: Double = 0.0
        private var dodgeRate: Double = 0.0
        private var lifeSteal: Double = 0.0
        private var manaRegen: Int = 0
        private var hpRegen: Int = 0
        private var extraAttack: Int = 0
        private var extraDefense: Int = 0
        private var extraActions: Int = 0
        private var extraAttacks: Int = 0

        fun hitRate(rate: Double): EffectBuilder {
            this.hitRate = rate
            return this
        }

        fun dodgeRate(rate: Double): EffectBuilder {
            this.dodgeRate = rate
            return this
        }

        fun lifeSteal(rate: Double): EffectBuilder {
            this.lifeSteal = rate
            return this
        }

        fun manaRegen(amount: Int): EffectBuilder {
            this.manaRegen = amount
            return this
        }

        fun hpRegen(amount: Int): EffectBuilder {
            this.hpRegen = amount
            return this
        }

        fun extraAttack(amount: Int): EffectBuilder {
            this.extraAttack = amount
            return this
        }

        fun extraDefense(amount: Int): EffectBuilder {
            this.extraDefense = amount
            return this
        }

        fun extraActions(amount: Int): EffectBuilder {
            this.extraActions = amount
            return this
        }

        fun extraAttacks(amount: Int): EffectBuilder {
            this.extraAttacks = amount
            return this
        }

        fun build(): EffectComponent {
            return EffectComponent(
                hitRate = hitRate,
                dodgeRate = dodgeRate,
                lifeSteal = lifeSteal,
                manaRegen = manaRegen,
                hpRegen = hpRegen,
                extraAttack = extraAttack,
                extraDefense = extraDefense,
                extraActions = extraActions,
                extraAttacks = extraAttacks
            )
        }
    }
}

class Weapon(
    val id: Int,
    val equipData: EquipData,
    val attack: Int,
    val defense: Int = 0,
    val category: WeaponCategory = WeaponCategory.SWORD,
    val levelRequirement: Int = 1,
    val criticalComponent: CriticalComponent? = null,
    val specialEffect: String? = null,
    val elementType: io.github.hnchengzong.dragonquest.battle.ElementType = io.github.hnchengzong.dragonquest.battle.ElementType.PHYSICAL,
    val effectComponent: EffectComponent? = null,
    val upgradeComponent: UpgradeComponent? = null,
    val materialEnhancement: MaterialEnhancementComponent? = null,
) {
    val name: String get() = equipData.name
    val description: String get() = equipData.description
    val value: Int get() = equipData.value

    val totalAttack: Int
        get() {
            var base = attack
            base += upgradeComponent?.totalAttackBonus ?: 0
            base += effectComponent?.extraAttack ?: 0
            base += materialEnhancement?.attackBonus ?: 0
            return base
        }

    val totalDefense: Int
        get() {
            var base = defense
            base += upgradeComponent?.totalDefenseBonus ?: 0
            base += effectComponent?.extraDefense ?: 0
            base += materialEnhancement?.defenseBonus ?: 0
            return base
        }

    fun getActualAttack(): Int {
        return criticalComponent?.calculateCriticalDamage(totalAttack) ?: totalAttack
    }

    fun canEquip(playerLevel: Int): Boolean {
        return playerLevel >= levelRequirement
    }

    fun canUpgrade(): Boolean {
        return upgradeComponent?.canUpgrade() ?: false
    }

    fun upgrade(): Boolean {
        return upgradeComponent?.upgrade() ?: false
    }

    fun getUpgradeCost(): Int {
        return upgradeComponent?.getUpgradeCost() ?: 0
    }

    fun addAttackBonus(bonus: Int) {
        materialEnhancement?.addAttackBonus(bonus)
    }

    fun addDefenseBonus(bonus: Int) {
        materialEnhancement?.addDefenseBonus(bonus)
    }

    fun addElementalPower(power: Int) {
        materialEnhancement?.addElementalPower(power)
    }

    fun addSpecialEffect(effect: String) {
        materialEnhancement?.addSpecialEffect(effect)
    }

    fun displayInfo() {
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        println("  【${category.displayName}】$name")
        println("  描述: $description")
        println("  攻击力: +$totalAttack")
        if (totalDefense > 0) println("  防御力: +$totalDefense")

        criticalComponent?.let {
            if (it.criticalRate > 0) println("  暴击率: ${it.criticalRate * 100}%")
            if (it.criticalDamage != 1.5) println("  暴击伤害: ${it.criticalDamage}x")
        }

        upgradeComponent?.let {
            println("  ${it.getLevelDescription()}")
        }

        println("  等级要求: $levelRequirement")

        effectComponent?.let {
            if (it.hasEffects()) {
                println("  特殊效果:")
                it.getEffectDescription().forEach { effect ->
                    println("    - $effect")
                }
            }
        }

        if (specialEffect != null) println("  装备效果: $specialEffect")
        println("  价值: $value 金币")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    }

    override fun toString(): String {
        val upgradeInfo = upgradeComponent?.let { "+${it.currentLevel}" } ?: ""
        return "【${category.displayName}】$name$upgradeInfo (攻击:+$totalAttack, 价值:$value)"
    }
}