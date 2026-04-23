package io.github.hnchengzong.dragonquest.fishing

import io.github.hnchengzong.dragonquest.config.GameConstants
import io.github.hnchengzong.dragonquest.equip.item.ConsumableCatalog
import io.github.hnchengzong.dragonquest.model.npc.quest.ObjectiveType
import io.github.hnchengzong.dragonquest.model.npc.quest.QuestManager
import io.github.hnchengzong.dragonquest.model.player.Player
import io.github.hnchengzong.dragonquest.util.Input
import kotlin.random.Random

object FishingSystem {

    fun startFishing(player: Player) {
        println("\n━━━━━━━━━━━ 钓鱼 ━━━━━━━━━━━")
        println("你坐在溪边，将鱼竿抛入水中...")
        println()

        print("等待中")
        for (i in 1..6) {
            Thread.sleep(1000)
            print(".")
        }
        println()

        if (Random.nextInt(100) < 20) {
            println("\n鱼儿没有上钩...")
            return
        }

        println("\n有鱼上钩了！")

        val fish = FishingCatalog.getRandomFish()
        player.money += fish.value
        player.experience += fish.exp

        println("\n🎣 钓到了 ${fish.name}！")
        println("   ${fish.description}")
        println("   价值: ${fish.value} 金币")
        println("   经验: +${fish.exp}")

        if (fish.materialId != null) {
            val material =
                io.github.hnchengzong.dragonquest.equip.material.MaterialCatalog.allMaterials.find { it.id == fish.materialId }
            if (material != null) {
                player.inventory.addMaterial(material)
                println("   获得材料: ${material.name}")
            }
        }

        QuestManager.updateProgress("village3_fish_quest", ObjectiveType.COLLECT_ITEM, fish.name, 1)

        if (Random.nextInt(100) < 30) {
            val bonusGold = Random.nextInt(3, 12)
            player.money += bonusGold
            println("\n💰 额外收获: +$bonusGold 金币")
        }

        if (Random.nextInt(100) < 15) {
            val herb = ConsumableCatalog.herb
            player.inventory.addItem(herb)
            println("🌿 意外发现: ${herb.name}")
        }

        println("\n当前金币: ${player.money}")
    }
}