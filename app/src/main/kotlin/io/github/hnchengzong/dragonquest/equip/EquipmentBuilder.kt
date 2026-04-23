package io.github.hnchengzong.dragonquest.equip

import io.github.hnchengzong.dragonquest.battle.ElementType
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.armor.Armor
import io.github.hnchengzong.dragonquest.equip.material.Material
import io.github.hnchengzong.dragonquest.equip.material.MaterialType
import io.github.hnchengzong.dragonquest.equip.effect.EffectComponent

object EquipmentBuilder {
    
    fun createWeapon(
        id: Int,
        name: String,
        description: String = "",
        attack: Int = 0,
        price: Int = 0,
        elementType: ElementType = ElementType.PHYSICAL,
        extraAttacks: Int = 0,
        dodgeRate: Double = 0.0,
        hitRate: Double = 0.0,
        extraActions: Int = 0,
        extraAttackCount: Int = 0
    ): Weapon {
        val equipData = EquipData(
            type = EquipType.WEAPON,
            name = name,
            description = description,
            value = price,
            attack = attack
        )
        
        val effectComponent = buildEffectComponent(extraAttacks, dodgeRate, hitRate, extraActions, extraAttackCount)
        
        return Weapon(
            id = id,
            equipData = equipData,
            attack = attack,
            elementType = elementType,
            effectComponent = effectComponent
        )
    }
    
    fun createArmor(
        name: String,
        description: String = "",
        defense: Int = 0,
        price: Int = 0,
        equipType: EquipType = EquipType.CHEST,
        elementalResistances: Map<ElementType, Int> = emptyMap(),
        extraActions: Int = 0,
        extraDefense: Int = 0
    ): Armor {
        val equipData = EquipData(
            type = equipType,
            name = name,
            description = description,
            value = price,
            defense = defense
        )
        
        val effectComponent = if (extraActions > 0 || extraDefense > 0) {
            EffectComponent(extraActions = extraActions, extraDefense = extraDefense)
        } else null
        
        return Armor(
            equipData = equipData,
            defense = defense,
            elementalResistances = elementalResistances,
            effectComponent = effectComponent
        )
    }
    
    fun createMaterial(
        id: Int,
        name: String,
        description: String = "",
        type: MaterialType,
        value: Int = 0,
        rarity: Int = 1
    ): Material {
        return Material(
            id = id,
            name = name,
            description = description,
            type = type,
            value = value,
            rarity = rarity
        )
    }
    
    private fun buildEffectComponent(extraAttacks: Int, dodgeRate: Double, hitRate: Double, extraActions: Int, extraAttackCount: Int): EffectComponent? {
        if (extraAttacks <= 0 && dodgeRate <= 0.0 && hitRate <= 0.0 && extraActions <= 0 && extraAttackCount <= 0) return null
        
        return EffectComponent(
            hitRate = hitRate,
            dodgeRate = dodgeRate,
            extraAttack = extraAttacks,
            extraActions = extraActions,
            extraAttacks = extraAttackCount
        )
    }
}