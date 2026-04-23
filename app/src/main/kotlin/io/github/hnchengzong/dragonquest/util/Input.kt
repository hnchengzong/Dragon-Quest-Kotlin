package io.github.hnchengzong.dragonquest.util

object Input {
    fun readInt(): Int? = readlnOrNull()?.trim()?.toIntOrNull()
    
    fun readIntOrDefault(default: Int): Int = readInt() ?: default
    
    fun readIntInRange(min: Int, max: Int, default: Int = -1): Int {
        val input = readInt() ?: return default
        return if (input in min..max) input else default
    }
    
    fun readPositiveInt(default: Int = 0): Int {
        val input = readInt() ?: return default
        return if (input > 0) input else default
    }
    
    fun readString(): String? = readlnOrNull()?.trim()
    
    fun readStringOrDefault(default: String): String = readString() ?: default
    
    fun readAnyKey() {
        println("\n按回车键继续...")
        readlnOrNull()
    }
}