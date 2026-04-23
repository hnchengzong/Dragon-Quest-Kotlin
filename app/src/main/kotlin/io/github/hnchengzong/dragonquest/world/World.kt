package io.github.hnchengzong.dragonquest.world

import io.github.hnchengzong.dragonquest.model.player.Player

data class Area(
    val id: String,
    val name: String,
    val description: String,
    val minLevel: Int = 1,
    val hasShop: Boolean = false,
    val enemyTypes: List<String> = emptyList(),
    val connectedArea: List<String> = emptyList(),
    val index: Int = 0,
    val minEnemyCount: Int = 1,
    val maxEnemyCount: Int = 3,
    val isBossArea: Boolean = false,
    val bossEnemyType: String? = null,
)

class AreaBuilder {
    private var id: String = ""
    private var name: String = ""
    private var description: String = ""
    private var minLevel: Int = 1
    private var hasShop: Boolean = false
    private val enemyTypes: MutableList<String> = mutableListOf()
    private val connectedArea: MutableList<String> = mutableListOf()
    private var index: Int = 0
    private var minEnemyCount: Int = 1
    private var maxEnemyCount: Int = 3
    private var isBossArea: Boolean = false
    private var bossEnemyType: String? = null

    fun id(id: String): AreaBuilder {
        this.id = id
        return this
    }

    fun name(name: String): AreaBuilder {
        this.name = name
        return this
    }

    fun description(description: String): AreaBuilder {
        this.description = description
        return this
    }

    fun minLevel(level: Int): AreaBuilder {
        this.minLevel = level
        return this
    }

    fun hasShop(hasShop: Boolean = true): AreaBuilder {
        this.hasShop = hasShop
        return this
    }

    fun enemies(vararg enemyIds: String): AreaBuilder {
        this.enemyTypes.addAll(enemyIds)
        return this
    }

    fun enemies(enemies: List<String>): AreaBuilder {
        this.enemyTypes.addAll(enemies)
        return this
    }

    fun connectsTo(vararg areaIds: String): AreaBuilder {
        this.connectedArea.addAll(areaIds)
        return this
    }

    fun connectsTo(areas: List<String>): AreaBuilder {
        this.connectedArea.addAll(areas)
        return this
    }

    fun index(index: Int): AreaBuilder {
        this.index = index
        return this
    }

    fun enemyCount(min: Int, max: Int): AreaBuilder {
        this.minEnemyCount = min
        this.maxEnemyCount = max
        return this
    }

    fun isBossArea(isBoss: Boolean = true, bossType: String? = null): AreaBuilder {
        this.isBossArea = isBoss
        this.bossEnemyType = bossType
        return this
    }

    fun build(): Area {
        require(id.isNotEmpty()) { "Area ID cannot be empty" }
        require(name.isNotEmpty()) { "Area name cannot be empty" }
        require(index > 0) { "Area index must be positive" }

        if (isBossArea) {
            require(bossEnemyType != null) { "Boss area must have a boss type" }
        }

        return Area(
            id = id,
            name = name,
            description = description,
            minLevel = minLevel,
            hasShop = hasShop,
            enemyTypes = enemyTypes.toList(),
            connectedArea = connectedArea.toList(),
            index = index,
            minEnemyCount = minEnemyCount,
            maxEnemyCount = maxEnemyCount,
            isBossArea = isBossArea,
            bossEnemyType = bossEnemyType
        )
    }
}

fun area(block: AreaBuilder.() -> Unit): Area {
    val builder = AreaBuilder()
    block(builder)
    return builder.build()
}

class World(val player: Player) {
    private val allMaps = WorldBuilder.worldBuilder()
    var currentArea: Area = allMaps["village"] ?: throw IllegalStateException("Village area not found")

    fun isAvailableID(areaId: String): Boolean {
        val area = allMaps[areaId] ?: return false
        return player.level >= area.minLevel
    }

    fun isAvailableIndex(index: Int): Boolean {
        val area = allMaps.values.find { it.index == index } ?: return false
        return player.level >= area.minLevel
    }

    fun isSafe(): Boolean = currentArea.enemyTypes.isEmpty() && !currentArea.isBossArea

    fun getMaxAllIndex(): Int = allMaps.size

    fun moveToByIndex(index: Int): Boolean {
        val target = allMaps.values.find { it.index == index } ?: return false

        if (!isAvailableIndex(index)) {
            println("等级限制，你至少需要 ${target.minLevel} 等级!")
            return false
        }
        currentArea = target
        println("你来到了 ${target.name}")
        return true
    }

    fun moveToByID(areaId: String): Boolean {
        val target = allMaps[areaId] ?: return false

        if (!isAvailableID(areaId)) {
            println("等级不足，需要至少等级 ${target.minLevel}!")
            return false
        }
        currentArea = target
        println("你来到了 ${target.name}")
        return true
    }
}

