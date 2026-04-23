package io.github.hnchengzong.dragonquest.world

import io.github.hnchengzong.dragonquest.model.enemy.Enemy
import io.github.hnchengzong.dragonquest.model.enemy.EnemyData
import io.github.hnchengzong.dragonquest.model.enemy.EnemyData.getEnemyByName
import kotlin.random.Random

object EnemyGenerator {
    
    fun generate(currentArea: Area): List<Enemy> {
        if (currentArea.enemyTypes.isEmpty()) return emptyList()

        if (currentArea.isBossArea && currentArea.bossEnemyType != null) {
            val bossType = getEnemyByName(currentArea.bossEnemyType) ?: return emptyList()
            return listOf(Enemy(bossType))
        }

        val enemyCount = Random.nextInt(currentArea.minEnemyCount, currentArea.maxEnemyCount + 1)
        
        return List(enemyCount) {
            val randomName = currentArea.enemyTypes.random()
            val enemyType = getEnemyByName(randomName) 
                ?: getEnemyByName(currentArea.enemyTypes.first())
                ?: EnemyData.SLIME
            Enemy(enemyType)
        }
    }
}