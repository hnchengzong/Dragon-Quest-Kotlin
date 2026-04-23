package io.github.hnchengzong.dragonquest.save

import kotlinx.serialization.json.Json
import java.io.File

object SaveSystem {
    
    private val saveDir = File("saves")
    private val json = Json { 
        prettyPrint = true
        encodeDefaults = true
        ignoreUnknownKeys = true
    }
    
    init {
        if (!saveDir.exists()) {
            saveDir.mkdirs()
        }
    }
    
    fun saveGame(saveData: SaveData, isManual: Boolean = false): Boolean {
        cleanOldSaves(saveData.playerName, isManual)
        
        val suffix = if (isManual) "manual" else "auto"
        val timeStr = saveData.saveTime.replace(":", "-").replace("T", "_")
        val fileName = "${saveData.playerName}_${suffix}_${timeStr}.json"
        val saveFile = File(saveDir, fileName)
        
        val jsonString = json.encodeToString(SaveData.serializer(), saveData)
        saveFile.writeText(jsonString)
        
        println("游戏已保存到: ${saveFile.name}")
        return true
    }
    
    fun listSaves(): List<File> {
        if (!saveDir.exists()) return emptyList()
        
        return saveDir.listFiles { file ->
            file.isFile && file.extension == "json"
        }?.sortedByDescending { it.lastModified() } ?: emptyList()
    }
    
    fun loadSave(fileName: String): SaveData? {
        val saveFile = File(saveDir, fileName)
        if (!saveFile.exists()) {
            println("存档不存在: $fileName")
            return null
        }
        
        val content = saveFile.readText()
        val saveData = json.decodeFromString<SaveData>(content)
        
        println("已加载存档: ${saveFile.name}")
        return saveData
    }
    
    fun deleteSave(fileName: String): Boolean {
        val saveFile = File(saveDir, fileName)
        if (!saveFile.exists()) {
            println("存档不存在: $fileName")
            return false
        }
        
        saveFile.delete()
        println("已删除存档: $fileName")
        return true
    }
    
    private fun cleanOldSaves(playerName: String, isManual: Boolean) {
        val suffix = if (isManual) "manual" else "auto"
        val oldSaves = saveDir.listFiles { file ->
            file.isFile && file.extension == "json" && 
            file.name.startsWith("${playerName}_${suffix}_")
        } ?: return
        
        oldSaves.forEach { it.delete() }
    }
}