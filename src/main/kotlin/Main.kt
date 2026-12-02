fun main() {
    message("starting manager")
    val gameManager = Manager()

    message("creating deck(s)")
    val initialDeckContainer = createDecks(gameManager = gameManager)
//    val initialDeck = initialDeckContainer.cards
    message("Decks created")

//    gameManager.registerContainer(initialDeckContainer.containerId, initialDeckContainer)

    viewManager(gameManager)

}
