package io.github.hnchengzong.dragonquest.ui.menu

object MainMenu {
    
    fun display(isSafe: Boolean) {
        println("\n━━━━━━━━━━━ 勇者冒险 ━━━━━━━━━━━")
        println("1. 查看状态")
        println("2. 查看当前位置")
        println("3. 查看世界地图")
        println("4. 探索区域")
        
        if (!isSafe) {
            println("5. 寻找敌人")
        }
        
        println(if (!isSafe) "6. 人物交互" else "5. 人物交互")
        println(if (!isSafe) "7. 查看背包" else "6. 查看背包")
        println(if (!isSafe) "8. 装备管理" else "7. 装备管理")
        println(if (!isSafe) "9. 手动存档" else "8. 手动存档")
        println(if (!isSafe) "10. 设置" else "9. 设置")
        
        println("0. 返回主菜单")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        print("请选择：")
    }
}