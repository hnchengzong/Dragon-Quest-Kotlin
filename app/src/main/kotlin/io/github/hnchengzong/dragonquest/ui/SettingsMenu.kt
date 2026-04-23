package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.save.SaveSystem
import io.github.hnchengzong.dragonquest.ui.menu.BaseMenu
import io.github.hnchengzong.dragonquest.util.Input

object SettingsMenu : BaseMenu() {
    
    private var autoSave: io.github.hnchengzong.dragonquest.save.AutoSave? = null
    
    override val title = "设置"
    override val options = listOf(
        "自动存档",
        "查看图鉴",
        "删除存档"
    )
    
    fun show(autoSave: io.github.hnchengzong.dragonquest.save.AutoSave? = null): Boolean {
        this.autoSave = autoSave
        return enter()
    }
    
    override fun handleChoice(choice: Int): Boolean {
        return when (choice) {
            1 -> toggleAutoSave()
            2 -> EncyclopediaMenu.enter()
            3 -> deleteSaveFile()
            0 -> false
            else -> { println("无效选择"); true }
        }
    }
    
    private fun toggleAutoSave(): Boolean {
        val autoSave = this.autoSave ?: run {
            println("功能不可用")
            return true
        }
        autoSave.enabled = !autoSave.enabled
        println("自动存档已${if (autoSave.enabled) "开启" else "关闭"}")
        return true
    }
    
    private fun deleteSaveFile(): Boolean {
        val saves = SaveSystem.listSaves()
        
        if (saves.isEmpty()) {
            println("\n没有可删除的存档")
            return true
        }
        
        println("\n━━━━━━━━━━━ 删除存档 ━━━━━━━━━━━")
        saves.forEachIndexed { index, file ->
            println("${index + 1}. ${file.name}")
        }
        println("0. 取消")
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        print("请选择要删除的存档: ")
        
        val choice = Input.readIntOrDefault(0)
        
        if (choice < 1 || choice > saves.size) {
            println("已取消删除")
            return true
        }
        
        val selectedFile = saves[choice - 1]
        println("\n确定要删除存档 \"${selectedFile.name}\" 吗？")
        print("确认删除？(1-是 0-否): ")
        
        val confirm = Input.readIntOrDefault(0)
        if (confirm == 1) {
            SaveSystem.deleteSave(selectedFile.name)
        } else {
            println("已取消删除")
        }
        
        return true
    }
}