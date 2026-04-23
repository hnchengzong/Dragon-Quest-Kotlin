package io.github.hnchengzong.dragonquest.ui.menu

import io.github.hnchengzong.dragonquest.util.Input

abstract class BaseMenu {
    
    protected abstract val title: String
    protected abstract val options: List<String>
    
    protected open fun onEnter() {}
    protected open fun onExit() {}
    protected abstract fun handleChoice(choice: Int): Boolean
    
    fun enter(): Boolean {
        onEnter()
        var running = true
        
        while (running) {
            display()
            val choice = Input.readIntOrDefault(0)
            
            if (choice == 99) {
                onExit()
                return false
            }
            
            running = handleChoice(choice)
        }
        
        onExit()
        return true
    }
    
    private fun display() {
        println("\n━━━━━━━━━━━ $title ━━━━━━━━━━━")
        options.forEachIndexed { index, option ->
            println("${index + 1}. $option")
        }
        println("0. 返回")
        println("99. 返回主菜单")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        print("请选择: ")
    }
}