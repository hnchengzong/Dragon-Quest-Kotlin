package io.github.hnchengzong.dragonquest.core

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.ui.Game
import io.github.hnchengzong.dragonquest.ui.NewGameSetup
import io.github.hnchengzong.dragonquest.ui.LoadGameMenu
import io.github.hnchengzong.dragonquest.save.SaveConverter

object GameCoordinator {
    
    fun startNewGame() {
        val player = NewGameSetup.createPlayer()
        val game = Game(player)
        game.start()
    }
    
    fun loadGame() {
        val saveData = LoadGameMenu.selectSave() ?: return
        
        val player = SaveConverter.saveDataToPlayer(saveData)
        
        val game = Game(player, saveData.currentAreaId, 
            saveData.defeatedBosses, saveData.completedQuests, saveData.completedEvents)
        game.start()
    }
}