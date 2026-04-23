package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.equip.EquipType
import io.github.hnchengzong.dragonquest.equip.weapon.Weapon
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input

class WeaponUpgradeSystem(private val player: Player) {

    fun enter() {
        val upgradableWeapons = getUpgradableWeapons()

        if (upgradableWeapons.isEmpty()) {
            println("\n没有可以强化的武器。")
            return
        }

        println("\n━━━━━━━━━━━ 武器强化 ━━━━━━━━━━━")
        upgradableWeapons.forEachIndexed { index, weapon ->
            val upgradeCost = weapon.getUpgradeCost()
            println("${index + 1}. ${weapon.name} (当前等级: +${weapon.upgradeComponent?.currentLevel}/${weapon.upgradeComponent?.maxLevel}, 升级费用: $upgradeCost)")
        }
        println("0. 返回")

        when (val choice = Input.readIntOrDefault(0)) {
            0 -> return
            else -> {
                val selected = upgradableWeapons.getOrNull(choice - 1) ?: run {
                    println("无效选择！")
                    return
                }
                upgradeWeapon(selected)
            }
        }
    }

    private fun getUpgradableWeapons(): List<Weapon> {
        val weapons = player.equipmentManager.getEquipment(EquipType.WEAPON)
        return weapons.filterIsInstance<Weapon>().filter { it.canUpgrade() }
    }

    private fun upgradeWeapon(weapon: Weapon) {
        val cost = weapon.getUpgradeCost()

        if (player.money < cost) {
            println("金币不足！需要 $cost 金币。")
            return
        }

        val nextSkill = weapon.upgradeComponent?.getNextUnlockedSkill()

        println("\n确定要强化 ${weapon.name} 吗？")
        println("费用: $cost 金币")
        if (nextSkill != null) {
            println("升级后将解锁技能: $nextSkill")
        }
        println("1. 确认强化")
        println("2. 取消")

        val confirm = Input.readIntInRange(1, 2, 2)
        if (confirm != 1) return

        player.money -= cost
        weapon.upgrade()

        println("\n强化成功！")
        println("${weapon.name} 现在是 +${weapon.upgradeComponent?.currentLevel} 等级")
        println("攻击力提升: +${weapon.upgradeComponent?.totalAttackBonus}")
        
        val unlockedSkill = weapon.upgradeComponent?.unlockedSkills?.lastOrNull()
        if (unlockedSkill != null) {
            println("解锁新技能: $unlockedSkill")
        }
    }
}
