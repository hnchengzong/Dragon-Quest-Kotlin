package io.github.hnchengzong.dragonquest.fishing

import io.github.hnchengzong.dragonquest.equip.material.MaterialType
import kotlin.random.Random

data class Fish(
    val name: String,
    val description: String,
    val value: Int,
    val exp: Int,
    val rarity: Int,
    val materialId: Int? = null
)

object FishingCatalog {

    val SMALL_FISH = Fish(
        name = "小鱼",
        description = "普通的小鱼，肉质鲜嫩。",
        value = 3,
        exp = 1,
        rarity = 1
    )

    val CARP = Fish(
        name = "鲤鱼",
        description = "常见的淡水鱼，体型适中。",
        value = 4,
        exp = 3,
        rarity = 2
    )

    val TROUT = Fish(
        name = "鳟鱼",
        description = "溪流中的美味，肉质紧实。",
        value = 5,
        exp = 6,
        rarity = 2
    )

    val CATFISH = Fish(
        name = "鲶鱼",
        description = "底栖鱼类，体型较大。",
        value = 10,
        exp = 8,
        rarity = 3
    )

    val GOLDEN_FISH = Fish(
        name = "金鳞鱼",
        description = "罕见的金色鱼类，闪闪发光。",
        value = 30,
        exp = 20,
        rarity = 4,
        materialId = 15
    )

    val ANCIENT_FISH = Fish(
        name = "古鱼",
        description = "传说中的古老鱼类，是造物主的失败作，极其稀有。",
        value = 80,
        exp = 40,
        rarity = 5,
        materialId = 16
    )

    private val fishList = listOf(
        SMALL_FISH, CARP, TROUT, CATFISH, GOLDEN_FISH, ANCIENT_FISH
    )

    fun getRandomFish(): Fish {
        val roll = Random.nextInt(100)
        return when {
            roll < 40 -> SMALL_FISH
            roll < 65 -> CARP
            roll < 80 -> TROUT
            roll < 90 -> CATFISH
            roll < 97 -> GOLDEN_FISH
            else -> ANCIENT_FISH
        }
    }

    fun getAllFish(): List<Fish> = fishList
}
