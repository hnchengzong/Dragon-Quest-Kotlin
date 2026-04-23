package io.github.hnchengzong.dragonquest.model.npc

import io.github.hnchengzong.dragonquest.model.npc.shop.ShopComponent
import io.github.hnchengzong.dragonquest.model.npc.inn.InnComponent
import io.github.hnchengzong.dragonquest.model.npc.quest.Quest
import io.github.hnchengzong.dragonquest.model.npc.quest.QuestComponent

class NpcBuilder {
    private var type: NPCType = NPCType.VILLAGER
    private var name: String = ""
    private var description: String = ""
    private var area: String = ""
    private var dialogues: MutableList<String> = mutableListOf()
    private var index: Int = 0

    private var shopItems: MutableList<ShopItem> = mutableListOf()
    private var shopName: String = ""

    private var innName: String = ""
    private var innPrice: Int = 0

    private var quests: MutableList<Quest> = mutableListOf()

    fun type(type: NPCType): NpcBuilder {
        this.type = type
        return this
    }

    fun name(name: String): NpcBuilder {
        this.name = name
        return this
    }

    fun description(description: String): NpcBuilder {
        this.description = description
        return this
    }

    fun area(area: String): NpcBuilder {
        this.area = area
        return this
    }

    fun dialogue(dialogue: String): NpcBuilder {
        this.dialogues.add(dialogue)
        return this
    }

    fun dialogues(vararg dialogues: String): NpcBuilder {
        this.dialogues.addAll(dialogues)
        return this
    }

    fun dialogues(dialogues: List<String>): NpcBuilder {
        this.dialogues.addAll(dialogues)
        return this
    }

    fun index(index: Int): NpcBuilder {
        this.index = index
        return this
    }

    fun shop(shopName: String, block: ShopBuilder.() -> Unit): NpcBuilder {
        this.type = NPCType.SHOPKEEPER
        this.shopName = shopName
        val shopBuilder = ShopBuilder()
        block(shopBuilder)
        this.shopItems = shopBuilder.items
        return this
    }

    fun inn(innName: String, price: Int): NpcBuilder {
        this.type = NPCType.INNKEEPER
        this.innName = innName
        this.innPrice = price
        return this
    }

    fun quest(block: QuestBuilder.() -> Unit): NpcBuilder {
        val questBuilder = QuestBuilder()
        block(questBuilder)
        this.quests.add(questBuilder.build())
        return this
    }

    fun build(): NPC {
        require(name.isNotEmpty()) { "NPC name cannot be empty" }
        require(area.isNotEmpty()) { "NPC area cannot be empty" }

        return NPC(
            type = type,
            name = name,
            description = description,
            area = area,
            dialogues = dialogues.toList(),
            index = index
        )
    }

    fun buildWithComponents(): NpcWithComponents {
        val npc = build()
        val shopComponent = createShopComponent()
        val innComponent = createInnComponent()
        val questComponent = createQuestComponent()
        return NpcWithComponents(npc, shopComponent, innComponent, questComponent)
    }

    private fun createShopComponent(): ShopComponent? {
        if (type != NPCType.SHOPKEEPER || shopItems.isEmpty()) return null
        return ShopComponent(shopItems.toList())
    }

    private fun createInnComponent(): InnComponent? {
        if (type != NPCType.INNKEEPER) return null
        return InnComponent(
            innName = innName.ifEmpty { name },
            innPrice = innPrice
        )
    }

    private fun createQuestComponent(): QuestComponent? {
        if (quests.isEmpty()) return null
        return QuestComponent(quests.toList())
    }

    class ShopBuilder {
        val items: MutableList<ShopItem> = mutableListOf()

        fun item(name: String, price: Int, description: String, itemType: String) {
            items.add(ShopItem(name, price, description, itemType))
        }

        fun item(item: ShopItem) {
            items.add(item)
        }
    }

    class QuestBuilder {
        private var id: String = ""
        private var title: String = ""
        private var description: String = ""
        private val objectives = mutableListOf<io.github.hnchengzong.dragonquest.model.npc.quest.QuestObjective>()
        private var rewardGold: Int = 0
        private var rewardExp: Int = 0

        fun id(id: String): QuestBuilder {
            this.id = id
            return this
        }

        fun title(title: String): QuestBuilder {
            this.title = title
            return this
        }

        fun description(description: String): QuestBuilder {
            this.description = description
            return this
        }
        
        fun objective(type: io.github.hnchengzong.dragonquest.model.npc.quest.ObjectiveType, targetId: String, targetName: String, amount: Int = 1): QuestBuilder {
            objectives.add(io.github.hnchengzong.dragonquest.model.npc.quest.QuestObjective(type, targetId, targetName, amount))
            return this
        }

        fun reward(gold: Int, exp: Int): QuestBuilder {
            this.rewardGold = gold
            this.rewardExp = exp
            return this
        }

        fun build(): io.github.hnchengzong.dragonquest.model.npc.quest.Quest {
            require(id.isNotEmpty()) { "Quest ID cannot be empty" }
            require(title.isNotEmpty()) { "Quest title cannot be empty" }
            
            return io.github.hnchengzong.dragonquest.model.npc.quest.Quest(
                id = id,
                title = title,
                description = description,
                objectives = objectives.toList(),
                rewardGold = rewardGold,
                rewardExp = rewardExp
            )
        }
    }
}

data class NpcWithComponents(
    val npc: NPC,
    val shopComponent: ShopComponent? = null,
    val innComponent: InnComponent? = null,
    val questComponent: QuestComponent? = null,
)

fun npc(block: NpcBuilder.() -> Unit): NpcWithComponents {
    val builder = NpcBuilder()
    block(builder)
    return builder.buildWithComponents()
}

fun shopItem(name: String, price: Int, description: String, itemType: String): ShopItem {
    return ShopItem(name, price, description, itemType)
}