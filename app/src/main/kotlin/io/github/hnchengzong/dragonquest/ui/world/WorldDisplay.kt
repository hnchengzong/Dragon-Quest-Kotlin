package io.github.hnchengzong.dragonquest.ui.world

import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.world.World
import io.github.hnchengzong.dragonquest.world.WorldBuilder.byId

object WorldDisplay {

    fun showWorldMap(world: World, player: Player) {
        println("\n━━━━━━━━━━━━━━ 世界地图 ━━━━━━━━━━━━━━")

        val currentLoc = world.currentArea
        println("📍 当前位置: ${currentLoc.name}")
        println()

        val allAreas = byId.values.sortedBy { it.index }
        allAreas.forEach { area ->
            val unlock = if (player.level >= area.minLevel) "✅" else "🔒"
            val marker = if (area.id == currentLoc.id) "📍" else ""
            println("${area.index}. $unlock $marker ${area.name} (Lv.${area.minLevel})")
        }

        println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
        println("输入编号前往对应地点，或输入 0 返回.")
        print("请选择: ")
    }

    fun showCurrentArea(world: World, player: Player) {
        println("\n━━━━━━━━━━━━━━ ${world.currentArea.name} ━━━━━━━━━━━━━━")
        println(world.currentArea.description)
        if (world.currentArea.enemyTypes.isNotEmpty()) {
            println("⚔️ 可能出现怪物: ${world.currentArea.enemyTypes.joinToString(", ")}。")
        }
        println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━")
    }
}