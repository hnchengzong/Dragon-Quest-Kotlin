package io.github.hnchengzong.dragonquest.equip.upgrade

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.equip.material.Material
import io.github.hnchengzong.dragonquest.equip.material.MaterialType

fun Player.upgradeWeaponWithMaterial(weapon: Weapon, material: Material): Boolean {
    if (!inventory.hasMaterial(material)) {
        println("你没有 ${material.name}")
        return false
    }

    if (weapon.materialEnhancement == null) {
        println("${weapon.name} 无法进行材料强化")
        return false
    }

    val upgradeSuccess = when (material.type) {
        MaterialType.ORE -> upgradeWeaponDefense(weapon, material)
        MaterialType.GEM -> upgradeWeaponElemental(weapon, material)
        MaterialType.MONSTER_PART -> upgradeWeaponAttack(weapon, material)
        MaterialType.SPECIAL -> upgradeWeaponSpecial(weapon, material)
        MaterialType.CLOTH, MaterialType.LEATHER, MaterialType.WOOD, MaterialType.HERB -> {
            println("${material.name} 不能用于武器强化")
            return false
        }
    }

    if (upgradeSuccess) {
        inventory.removeMaterial(material)
        println("使用 ${material.name} 强化了 ${weapon.name}！")
    }

    return upgradeSuccess
}

private fun upgradeWeaponDefense(weapon: Weapon, material: Material): Boolean {
    val defenseBonus = material.rarity * 2
    weapon.addDefenseBonus(defenseBonus)
    return true
}

private fun upgradeWeaponElemental(weapon: Weapon, material: Material): Boolean {
    val elementPower = material.rarity * 5
    weapon.addElementalPower(elementPower)
    return true
}

private fun upgradeWeaponAttack(weapon: Weapon, material: Material): Boolean {
    val attackBonus = material.rarity * 3
    weapon.addAttackBonus(attackBonus)
    return true
}

private fun upgradeWeaponSpecial(weapon: Weapon, material: Material): Boolean {
    weapon.addSpecialEffect(material.name)
    return true
}