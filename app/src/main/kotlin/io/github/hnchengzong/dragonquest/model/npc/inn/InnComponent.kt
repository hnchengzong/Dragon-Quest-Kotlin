package io.github.hnchengzong.dragonquest.model.npc.inn

class InnComponent(val innName: String, val innPrice: Int) {
    fun displayInnInfo() {
        println("旅店名: $innName")
        println("价格: $innPrice")
    }
}