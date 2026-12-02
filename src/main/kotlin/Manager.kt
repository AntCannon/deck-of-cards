import java.util.UUID

class Manager(
    val managerId: String = UUID.randomUUID().toString(),
) {
//    contents
    val containerMap: Map<String, CardContainer>
        field: MutableMap<String, CardContainer> = mutableMapOf()

//    actions
    fun registerContainer(cardContainer: CardContainer) {
        if (containerMap.containsKey(cardContainer.containerId)) {
            throw IllegalArgumentException("Duplicate cardContainer ID ${cardContainer.containerId}")
        }

        containerMap[cardContainer.containerId] = cardContainer
    }

    fun getContainers(): List<CardContainer> = containerMap.values.toList()

    fun getContainer(id: String): CardContainer? = containerMap[id]
}
