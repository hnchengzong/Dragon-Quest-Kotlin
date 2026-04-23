package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input


fun cheatMenu(player: Player) {
    var running = true
    while (running) {
        showCheatMenu()
        when (val choice = Input.readIntOrDefault(0)) {
            1 -> addValue("经验", 99999) { delta -> player.experience += delta }
            2 -> addValue("金币") { delta -> player.money += delta }
            3 -> addValue("血量上限") { delta -> 
                player.hpMax += delta
                player.hp = player.hpMax 
            }
            4 -> addValue("攻击力") { delta -> player.attack += delta }
            5 -> addValue("防御力") { delta -> player.defense += delta }
            6 -> addValue("魔力上限") { delta -> 
                player.mpMax += delta
                player.mp = player.mpMax 
            }
            7 -> {
                player.hp = player.hpMax
                player.mp = player.mpMax
                println("已恢复全部状态！")
            }
            0 -> running = false
            else -> println("无效选择！")
        }
    }
}

private fun addValue(name: String, maxValue: Int? = null, modifier: (Int) -> Unit) {
    print("请输入${name}增加值（负数为减少）：")
    val delta = Input.readInt() ?: return
    
    val actualDelta = if (maxValue != null && delta > maxValue) {
        println("警告：${name}增加值过大，已限制为 $maxValue")
        maxValue
    } else {
        delta
    }
    
    modifier(actualDelta)
    println("${name}已增加 $actualDelta")
}

fun showCheatMenu() {
    println("\n━━━━━━━━━━━ 作弊菜单 ━━━━━━━━━━━")
    println("1. 增加经验")
    println("2. 增加金币")
    println("3. 增加血量")
    println("4. 增加攻击力")
    println("5. 增加防御力")
    println("6. 增加魔力")
    println("7. 恢复全部状态")
    println("0. 退出")
    print("请选择：")
}