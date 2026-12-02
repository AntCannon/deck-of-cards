import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class DeckFactoryTest {
    @Test
    fun `creates one standard deck`() {
        val decks = createDecks(DeckOptions(
            addJokers = false,
            shuffleDeck = false,
            numberOfDecks = 1),
            Manager()
        )

        assertEquals(1, decks.size, "Expected exactly one standard deck to be created")
    }

    @Test
    fun `creates one standard deck with 52 cards`() {
        val decks = createDecks(DeckOptions(
            addJokers = false,
            shuffleDeck = false,
            numberOfDecks = 1),
            Manager()

        )

        assertEquals(1, decks.size, "Expected exactly one standard deck")
        assertEquals(52, decks.single().cardCount, "Expected exactly 52 cards")
    }

    @Test
    fun `creates 2 standard decks`() {
        val decks = createDecks(DeckOptions(
            addJokers = false,
            shuffleDeck = false,
            numberOfDecks = 2),
            Manager()

        )

        assertEquals(2, decks.size, "Expected exactly two standard decks")
    }

    @Test
    fun `creates 3 standard decks with 52 cards each`() {
        val decks = createDecks(DeckOptions(
            addJokers = false,
            shuffleDeck = false,
            numberOfDecks = 3),
            Manager()

        )

        assertEquals(3, decks.size, "Expected exactly three standard decks")

        decks.forEachIndexed { index, deck ->
            assertEquals(52, deck.cardCount, "Deck ${index + 1} should contain 52 cards")
        }
    }

    @Test
    fun `rejects 0 decks`() {
        assertFailsWith<IllegalArgumentException> {
            createDecks(DeckOptions(numberOfDecks = 0),
                Manager()
                )
        }
    }

    @Test
    fun `rejects negative deck counts`() {
        assertFailsWith<IllegalArgumentException> {
            createDecks(DeckOptions(
                numberOfDecks = -1),
                Manager()
                )
        }
    }

    @Test
    fun `standard deck contains 1 of each card combination`() {
        val deck = createDecks(DeckOptions(
            addJokers = false,
            shuffleDeck = false,
            numberOfDecks = 1),
            Manager()

        ).single()

        val actualCombinations = deck.cards.map { card ->
            card.rank to card.suit
        }

        val expectedCombinations = Suit.entries.flatMap { suit ->
            Rank.standardRanks.map { rank ->
                rank to suit }
        }

        assertEquals(52, actualCombinations.size, "Expected 52 standard cards.")
        assertEquals(expectedCombinations.toSet(), actualCombinations.toSet(), "Expected 52 standard rank/suit " +
                "combinations")
    }

    @Test
    fun `deck ids are distinct across 5 decks`() {
        val decks = createDecks(DeckOptions(
            numberOfDecks = 5),
            Manager()
            )

        assertEquals(5, decks.size, "Expected exactly five standard decks.")
        assertEquals(
            decks.size,
            decks.map { deck -> deck.containerId}.toSet().size
            , "Expected five unique deck IDs."
        )
    }

    @Test
    fun `card ids are unique across 5 standard decks`() {
        val decks = createDecks(DeckOptions(
            numberOfDecks = 5,
            addJokers = false),
            Manager()
        )

        assertEquals(5, decks.size, "Expected exactly five decks.")

        assertEquals(
            setOf(52),
            decks.map { deck -> deck.cardCount }.toSet(),
            "Expected each deck to contain exactly 52 cards."
        )

        val cardIds = decks.flatMap { deck ->
            deck.cards.map { card -> card.cardId }
        }

        assertEquals(cardIds.size, cardIds.toSet().size,
            "Expected number of cards to equal number of unique IDs.")
    }

    @Test
    fun `every card references origin deck across 5 standard decks`() {
        val decks = createDecks(DeckOptions(
            numberOfDecks=5,
            addJokers = false),
            Manager()
        )

        assertEquals(5, decks.size, "Expected exactly 5 decks.")

        assertEquals(setOf(52), decks.map {deck -> deck.cardCount}.toSet(), "Expected each deck to contain exactly " +
                "52 cards.")

        decks.forEach {deck ->
            deck.cards.forEach {card ->
                assertEquals(
                    deck.containerId,
                    card.originContainerId,
                    "Incorrect origin for card ${card.cardId}.") }
        }
    }

    @Test
    fun `creates one deck with jokers with 54 cards`() {
        val decks = createDecks(DeckOptions(
            addJokers = true,
            shuffleDeck = false,
            numberOfDecks = 1),
            Manager()
        )

        assertEquals(1, decks.size, "Expected exactly one standard deck")
        assertEquals(54, decks.single().cardCount, "Expected exactly 54 cards")
        assertTrue(decks.single().cards.any { card ->
            card.cardCode ==  "BJ"
        })
        assertTrue(decks.single().cards.any { card ->
            card.cardCode ==  "LJ"
        })

    }
}
