fun main() {
    message("creating deck(s)")
    val initialDeckContainer = createDecks()[0]
    val initialDeck = initialDeckContainer.cards
    message("Decks created")

    val expectedCombinations = Suit.entries.flatMap { suit ->
        Rank.standardRanks.map { rank -> rank to suit }
    }

    val decks = createDecks(DeckOptions(numberOfDecks
    = 5))

}
