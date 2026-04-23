package io.github.hnchengzong.dragonquest.equip.armor

import io.github.hnchengzong.dragonquest.equip.EquipData
import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.equip.effect.EffectComponent

class ArmorBuilder(
    private val type: EquipType,
    private val name: String,
    private val defense: Int,
) {
    private var description: String = ""
    private var value: Int = 0
    private var levelRequirement: Int = 1
    private var elementalResistances: MutableMap<ElementType, Int> = mutableMapOf()
    private var effectComponent: EffectComponent? = null

    fun description(desc: String): ArmorBuilder {
        this.description = desc
        return this
    }

    fun value(v: Int): ArmorBuilder {
        this.value = v
        return this
    }

    fun levelRequirement(level: Int): ArmorBuilder {
        this.levelRequirement = level
        return this
    }

    fun resistance(element: ElementType, amount: Int): ArmorBuilder {
        this.elementalResistances[element] = amount
        return this
    }

    fun effect(block: EffectBuilder.() -> Unit): ArmorBuilder {
        val builder = EffectBuilder()
        block(builder)
        this.effectComponent = builder.build()
        return this
    }

    fun build(): Armor {
        val equipData = EquipData(
            type = type,
            name = name,
            description = description,
            value = value,
            defense = defense,
        )

        return Armor(
            equipData = equipData,
            defense = defense,
            levelRequirement = levelRequirement,
            elementalResistances = elementalResistances.toMap(),
            effectComponent = effectComponent,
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

data class Armor(
    val equipData: EquipData,
    val defense: Int = 0,
    val levelRequirement: Int = 1,
    val elementalResistances: Map<ElementType, Int> = emptyMap(),
    val effectComponent: EffectComponent? = null,
) {
    val name: String get() = equipData.name
    val description: String get() = equipData.description
    val value: Int get() = equipData.value
    val type: EquipType get() = equipData.type

    val totalDefense: Int
        get() {
            var base = defense
            base += effectComponent?.extraDefense ?: 0
            return base
        }

    fun canEquip(playerLevel: Int): Boolean {
        return playerLevel >= levelRequirement
    }

    fun getResistance(element: ElementType): Int {
        return elementalResistances[element] ?: 0
    }

    fun displayInfo() {
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        println("  【${type.displayName}】$name")
        println("  描述: $description")
        println("  防御力: +$totalDefense")

        if (elementalResistances.isNotEmpty()) {
            println("  元素抗性:")
            elementalResistances.forEach { (element, resist) ->
                println("    - ${element.displayName}: +$resist")
            }
        }

        effectComponent?.let {
            if (it.hasEffects()) {
                println("  特殊效果:")
                it.getEffectDescription().forEach { effect ->
                    println("    - $effect")
                }
            }
        }

        println("  等级要求: $levelRequirement")
        println("  价值: $value 金币")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    }

    override fun toString(): String {
        return "【${type.displayName}】$name (防御:+$totalDefense, 价值:$value)"
    }
}

fun armor(type: EquipType, name: String, defense: Int, block: ArmorBuilder.() -> Unit): Armor {
    val builder = ArmorBuilder(type, name, defense)
    block(builder)
    return builder.build()
}
