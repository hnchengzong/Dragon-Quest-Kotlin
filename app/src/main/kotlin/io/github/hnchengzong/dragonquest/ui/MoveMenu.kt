package io.github.hnchengzong.dragonquest.ui

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input
import io.github.hnchengzong.dragonquest.world.World
import io.github.hnchengzong.dragonquest.ui.world.WorldDisplay

class MoveMenu(
    private val world: World,
    private val player: Player
) {

    fun enter(): Boolean {
        while (true) {
            WorldDisplay.showWorldMap(world, player)
            when (val target = Input.readIntOrDefault(-1)) {
                99 -> return false
                0 -> break
                in 1..world.getMaxAllIndex() -> {
                    if (world.moveToByIndex(target)) break
                }

                else -> println("无效的移动选项！")
            }
        }
        return true
    }

}