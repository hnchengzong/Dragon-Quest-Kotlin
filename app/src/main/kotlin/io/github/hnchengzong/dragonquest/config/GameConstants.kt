package io.github.hnchengzong.dragonquest.config

object GameConstants {
    
    object Exploration {
        const val TREASURE_CHANCE = 30
        const val EVENT_CHANCE = 20
        const val NPC_CHANCE = 20
        const val MATERIAL_CHANCE = 15
        const val NOTHING_CHANCE = 15
    }
    
    object Battle {
        const val CRITICAL_HIT_CHANCE = 0.05
        const val ESCAPE_BASE_CHANCE = 0.5
        const val ENEMY_SKILL_USE_CHANCE = 0.6
        const val DEFENSE_MULTIPLIER = 2.5
        const val DODGE_MAX_CHANCE = 0.9
    }
    
    object Leveling {
        const val EXP_MULTIPLIER = 1.5
        const val MAX_LEVEL = 99
    }
    
    object Save {
        const val AUTO_SAVE_INTERVAL_SECONDS = 300
        const val MAX_SAVE_SLOTS = 10
    }
}