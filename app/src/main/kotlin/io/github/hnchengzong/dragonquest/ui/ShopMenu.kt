package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.equip.shop.VillageShopCatalog
import io.github.hnchengzong.dragonquest.equip.shop.ArmorShopCatalog
import io.github.hnchengzong.dragonquest.equip.shop.MaterialShopCatalog
import io.github.hnchengzong.dragonquest.model.npc.shop.ShopComponent
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.equip.shop.sellMaterial

fun buyItems(shopComponent: ShopComponent, player: Player) {
    while (true) {
        println("\n━━━━━━━━━━━ 商店 ━━━━━━━━━━━")
        shopComponent.shopItems.forEachIndexed { index, item ->
            println("${index + 1}. ${item.name} - ${item.price} 金币 (${item.description})")
        }
        println("0. 返回")

        val choice = Input.readIntOrDefault(0)
        if (choice == 0) break

        val selectedItem = shopComponent.shopItems.getOrNull(choice - 1) ?: run {
            println("无效选择！")
            continue
        }

        if (selectedItem.price > player.money) {
            println("金币不足！需要 ${selectedItem.price} 金币。")
            continue
        }

        val maxCanBuy = if (selectedItem.price > 0) player.money / selectedItem.price else 99
        print("购买数量（1-$maxCanBuy，0取消）：")
        val quantity = Input.readIntInRange(0, maxCanBuy, 0)
        if (quantity == 0) continue

        val totalPrice = selectedItem.price * quantity
        player.money -= totalPrice

        repeat(quantity) {
            when (selectedItem.itemType) {
                "weapon" -> {
                    val weapon =
                        io.github.hnchengzong.dragonquest.equip.weapon.WeaponCatalog.getWeaponByName(selectedItem.name)
                            ?: io.github.hnchengzong.dragonquest.equip.weapon.WeaponData.getAllWeapons().find { it.name == selectedItem.name }
                    if (weapon != null) player.inventory.addEquipable(weapon)
                }

                "armor" -> {
                    val armor =
                        io.github.hnchengzong.dragonquest.equip.armor.ElementalArmors.getArmorByName(selectedItem.name)
                            ?: io.github.hnchengzong.dragonquest.equip.armor.ArmorCatalog.getArmorByName(selectedItem.name)
                    if (armor != null) player.inventory.addEquipable(armor)
                }

                "material" -> {
                    val material =
                        io.github.hnchengzong.dragonquest.equip.material.MaterialCatalog.getMaterialByName(selectedItem.name)
                    if (material != null) player.inventory.addMaterial(material)
                }

                else -> {
                    when (val item = VillageShopCatalog.getItemByName(selectedItem.name)) {
                        is io.github.hnchengzong.dragonquest.equip.weapon.Weapon,
                        is io.github.hnchengzong.dragonquest.equip.armor.Armor -> player.inventory.addEquipable(item)

                        is io.github.hnchengzong.dragonquest.equip.GameItem -> player.inventory.addItem(item)
                    }
                }
            }
        }

        println("购买了 $quantity 个 ${selectedItem.name}！")
        println("剩余金币: ${player.money}")
    }
}

fun sellItems(player: Player) {
    var running = true
    while (running) {
        println("\n━━━━━━━━━━━ 出售物品 ━━━━━━━━━━━")
        println("1. 出售普通物品")
        println("2. 出售材料")
        println("0. 返回")
        print("请选择：")

        when (Input.readIntOrDefault(0)) {
            1 -> sellRegularItems(player)
            2 -> sellMaterials(player)
            0 -> running = false
        }
    }
}

private fun sellRegularItems(player: Player) {
    val inventory = player.inventory
    if (inventory.isEmpty()) {
        println("背包是空的，没有物品可以出售。")
        return
    }

    println("\n━━━━━━━━━━━ 出售普通物品 ━━━━━━━━━━━")

    val items = inventory.getAllItems()
    if (items.isEmpty()) {
        println("没有普通物品可以出售。")
        return
    }

    items.keys.forEachIndexed { index, item ->
        val quantity = items[item] ?: 0
        val quantityText = if (quantity > 1) " x$quantity" else ""
        val sellPrice = item.price / 2
        println("${index + 1}. ${item.name}${quantityText} - 出售价格: $sellPrice 金币")
    }
    println("0. 返回")
    print("请选择要出售的物品：")

    val choice = Input.readIntOrDefault(0)
    if (choice == 0) return

    val selectedItem = items.keys.elementAtOrNull(choice - 1)
    if (selectedItem == null) {
        println("无效选择！")
        return
    }

    val quantity = items[selectedItem] ?: 0

    if (quantity == 1) {
        val sellPrice = selectedItem.price / 2
        inventory.removeItem(selectedItem, 1)
        player.money += sellPrice
        println("成功出售 1 个 ${selectedItem.name}！")
        println("获得 $sellPrice 金币，当前金币: ${player.money}")
        return
    }

    println("当前拥有: $quantity 个")
    print("请输入出售数量（1-$quantity，0取消）：")

    val sellQuantity = Input.readIntInRange(0, quantity, 0)
    if (sellQuantity == 0) return

    val sellPrice = selectedItem.price / 2
    val totalMoney = sellPrice * sellQuantity

    inventory.removeItem(selectedItem, sellQuantity)
    player.money += totalMoney
    println("成功出售 $sellQuantity 个 ${selectedItem.name}！")
    println("获得 $totalMoney 金币，当前金币: ${player.money}")
}

private fun sellMaterials(player: Player) {
    val materials = player.inventory.getAllMaterials()

    if (materials.isEmpty()) {
        println("\n没有材料可以出售")
        return
    }

    println("\n━━━━━━━━━━━ 出售材料 ━━━━━━━━━━━")
    materials.keys.forEachIndexed { index, material ->
        val quantity = materials[material] ?: 0
        println("${index + 1}. ${material.name} x$quantity - 单价: ${material.value}")
    }
    println("0. 返回")
    print("请选择：")

    val choice = Input.readIntOrDefault(0)
    if (choice == 0) return

    val selected = materials.keys.elementAtOrNull(choice - 1) ?: run {
        println("无效选择")
        return
    }

    val quantity = materials[selected] ?: 0
    println("当前拥有: $quantity 个")
    print("出售数量（1-$quantity，0取消）：")

    val sellQty = Input.readIntInRange(0, quantity, 0)
    if (sellQty == 0) return

    repeat(sellQty) {
        player.sellMaterial(selected)
    }
}
