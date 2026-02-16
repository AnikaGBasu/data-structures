import java.util.*;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Random;


public class Solitaire {

    private Stack<Card> stock;
    private Stack<Card> waste;
    private Stack<Card>[] foundations;
    private Stack<Card>[] piles;
    private SolitaireDisplay display;
	private long startTime;
	private javax.swing.Timer timer;
	private int secondsElapsed;

    public Solitaire() {
        // Initialize the display (already provided in skeleton)
        display = new SolitaireDisplay(this);

        // Initialize stock and waste
        stock = new Stack<Card>();
        waste = new Stack<Card>();

        // Initialize the foundations (4 total)
        foundations = new Stack[4];
        for (int i = 0; i < 4; i++) {
            foundations[i] = new Stack<Card>();
        }

        // Initialize the piles (7 total)
        piles = new Stack[7];
        for (int i = 0; i < 7; i++) {
            piles[i] = new Stack<Card>();
        } 

		createStock();

		testDeal();

		// Start the timer
		startTime = System.currentTimeMillis();
		secondsElapsed = 0;

		timer = new javax.swing.Timer(1000, e -> {
			secondsElapsed++;
			display.updateTimer(secondsElapsed);
		});
		timer.start();

		display.repaint();

    }

    /** Returns the top card of the stock (without removing it). */
    public Card getStockCard() {
        if (stock.isEmpty()) {
            return null;
        }
        return stock.peek();
    }

    /** Returns the top card of the waste (without removing it). */
    public Card getWasteCard() {
        if (waste.isEmpty()) {
            return null;
        }
        return waste.peek();
    }

    /** Returns the top card of the given foundation (without removing it). */
    public Card getFoundationCard(int index) {
        if (foundations[index].isEmpty()) {
            return null;
        }
        return foundations[index].peek();
    }

    /** Returns the entire pile at the given index (used for display). */
    public Stack<Card> getPile(int index) {
        return piles[index];
    }

	//called when the stock is clicked
	// Called when the stock is clicked
	public void stockClicked() {
		if (display.isWasteSelected() || display.isPileSelected()) {
			return;
		}

		if (!stock.isEmpty()) {
			dealThreeCards();
		} else {
			resetStock();
		}
		display.repaint();
	}

	//called when the waste is clicked
	public void wasteClicked() {
		// Only respond if the waste is not empty
		if (!waste.isEmpty()) {
			// If nothing is selected, select the waste
			if (!display.isWasteSelected() && !display.isPileSelected()) {
				display.selectWaste();
			} 
			// If waste is already selected, unselect it
			else if (display.isWasteSelected()) {
				display.unselect();
			}
		}
		display.repaint();
	}


	//precondition:  0 <= index < 4
	//called when given foundation is clicked
	// precondition: 0 <= index < 4
	public void foundationClicked(int index) {
		// CASE 1: Waste is selected → try to move top waste card
		if (display.isWasteSelected()) {
			if (!waste.isEmpty()) {
				Card c = waste.peek();
				if (canAddToFoundation(c, index)) {
					foundations[index].push(waste.pop());
				}
			}
			display.unselect();
		}

		// CASE 2: A pile is selected → try to move top card from that pile
		else if (display.isPileSelected()) {
			int fromIndex = display.selectedPile();
			if (!piles[fromIndex].isEmpty()) {
				Card c = piles[fromIndex].peek();
				if (canAddToFoundation(c, index)) {
					foundations[index].push(piles[fromIndex].pop());

					// if there’s a face-down card now exposed, turn it up
					if (!piles[fromIndex].isEmpty() && !piles[fromIndex].peek().isFaceUp()) {
						piles[fromIndex].peek().turnUp();
					}
				}
			}
			display.unselect();
		}

		// After any successful foundation move, check for win
		if (hasWon()) {
			display.showWinMessage();
		}
		display.repaint();
	}


	//precondition:  0 <= index < 7
	//called when given pile is clicked
	// precondition:  0 <= index < 7
	public void pileClicked(int index) {
		// CASE 1: Waste is selected → try to move top waste card onto this pile
		if (display.isWasteSelected()) {
			if (!waste.isEmpty()) {
				Card c = waste.peek(); // just check first
				if (canAddToPile(c, index)) {
					waste.pop();
					piles[index].push(c);
				}
			}
			display.unselect();
		}

		// CASE 2: No selection → either select the pile or turn up its top card
		else if (!display.isPileSelected() && !piles[index].isEmpty()) {
			Card top = piles[index].peek();

			//if the top card is face-down, flip it up
			if (!top.isFaceUp()) {
				top.turnUp();
			}
			// Otherwise, if it’s already face-up, select the pile
			else {
				display.selectPile(index);
			}
		}


		// CASE 3: This pile is already selected → unselect it
		else if (display.isPileSelected() && display.selectedPile() == index) {
			display.unselect();
		}

		// CASE 4: A different pile is selected → move a face-up run
		else if (display.isPileSelected() && display.selectedPile() != index) {
			int fromIndex = display.selectedPile();
			Stack<Card> moving = removeFaceUpCards(fromIndex);

			// The bottom card is the one that will touch the target pile
			Card bottomCard = moving.isEmpty() ? null : moving.firstElement();

			if (bottomCard != null && canAddToPile(bottomCard, index)) {
				addToPile(moving, index);

				// Flip new top of source pile if needed
				if (!piles[fromIndex].isEmpty() && !piles[fromIndex].peek().isFaceUp()) {
					piles[fromIndex].peek().turnUp();
				}
			} else {
				// Invalid move → return to original pile
				addToPile(moving, fromIndex);
			}

			display.unselect();
			display.repaint();
			return;
		}


		// (Later you'll handle pile-to-pile moves)
		display.repaint();
	}

	/**
	 * Creates and shuffles a full deck of 52 cards,
	 * adding them to the stock stack.
	 */
	private void createStock() {
		ArrayList<Card> deck = new ArrayList<Card>();

		// Create all 52 cards (13 ranks × 4 suits)
		String[] suits = {"c", "d", "h", "s"};
		for (String suit : suits) {
			for (int rank = 1; rank <= 13; rank++) {
				deck.add(new Card(rank, suit));
			}
		}

		Random rand = new Random();
		while (!deck.isEmpty()) {
			int index = rand.nextInt(deck.size());
			Card c = deck.remove(index);
			stock.push(c);
		}
	}

	/**
	 * Deals cards from the stock into the 7 piles.
	 * Pile 0 gets 1 card, pile 1 gets 2 cards, ..., pile 6 gets 7 cards.
	 * The top card of each pile is turned face up.
	 */
	private void deal() 
	{
		for (int i = 0; i < 7; i++) {             // for each pile
			for (int j = 0; j <= i; j++) {        // deal increasing number of cards
				if (!stock.isEmpty()) {
					Card card = stock.pop();      // remove from top of stock
					piles[i].push(card);          // add to the pile
				}
			}
			// Turn the top card of this pile face up
			if (!piles[i].isEmpty()) {
				piles[i].peek().turnUp();
			}
		}
	}

	/**
	 * Moves the top three cards from the stock to the waste.
	 * If fewer than three remain, move all of them.
	 * Each moved card is turned face up.
	 */
	private void dealThreeCards() {
		int numToDeal = Math.min(3, stock.size());
		for (int i = 0; i < numToDeal; i++) {
			Card c = stock.pop();
			c.turnUp();
			waste.push(c);
		}
	}

	/**
	 * Moves all cards from the waste back to the stock.
	 * Each moved card is turned face down.
	 */
	private void resetStock() {
		while (!waste.isEmpty()) {
			Card c = waste.pop();
			c.turnDown();
			stock.push(c);
		}
	}

	/**
	 * Removes all face-up cards from the top of the given pile.
	 * Returns a stack containing those cards (top of pile becomes bottom of returned stack).
	 */
	private Stack<Card> removeFaceUpCards(int index) {
		Stack<Card> pile = piles[index];
		Stack<Card> temp = new Stack<>();
	
		// Pop all face-up cards into temp (top card first)
		while (!pile.isEmpty() && pile.peek().isFaceUp()) {
			temp.push(pile.pop());
		}
	
		// Reverse to maintain original top–bottom order
		Stack<Card> faceUpCards = new Stack<>();
		while (!temp.isEmpty()) {
			faceUpCards.push(temp.pop());
		}
		return faceUpCards;
	}	

	/**
	 * Removes all cards from the given stack and adds them to the top of the pile at index.
	 */
	private void addToPile(Stack<Card> cards, int index) {
		// Maintain bottom-to-top order
		Stack<Card> temp = new Stack<>();
		while (!cards.isEmpty()) {
			temp.push(cards.pop());
		}
		while (!temp.isEmpty()) {
			piles[index].push(temp.pop());
		}
	}
	


	/**
	 * Returns true if the given card can be legally moved
	 * to the top of the pile at the given index.
	 * Rules:
	 * - Only a King (rank 13) can be placed on an empty pile.
	 * - Otherwise, the top card of the pile must be face up,
	 *   of the opposite color, and exactly one rank higher.
	 */
	private boolean canAddToPile(Card card, int index) {
		Stack<Card> pile = piles[index];

		// Case 1: Empty pile → only Kings can be placed
		if (pile.isEmpty()) {
			return card.getRank() == 13;
		}

		// Case 2: Pile not empty → check top card
		Card top = pile.peek();
		if (!top.isFaceUp()) {
			return false;
		}

		// Opposite colors (red vs. black)
		boolean differentColor = (card.isRed() != top.isRed());
		// Card must be one rank lower than the pile's top card
		boolean oneLower = (card.getRank() == top.getRank() - 1);

		return differentColor && oneLower;
	}

	/**
	 * Returns true if the given card can be legally moved to the top
	 * of the given foundation pile.
	 * Rules:
	 * - Only an Ace can start an empty foundation.
	 * - Otherwise, only a card of the same suit and next higher rank
	 *   may be added.
	 */
	private boolean canAddToFoundation(Card card, int index) {
		Stack<Card> foundation = foundations[index];

		// Case 1: Empty foundation → only Aces can start
		if (foundation.isEmpty()) {
			return card.getRank() == 1;
		}

		// Case 2: Otherwise, check top card
		Card top = foundation.peek();
		boolean sameSuit = card.getSuit().equals(top.getSuit());
		boolean nextHigherRank = card.getRank() == top.getRank() + 1;

		return sameSuit && nextHigherRank;
	}

	public static void main(String[] args) {
		new Solitaire();
	}

	/** Checks if all foundations are complete (win condition). */
	private boolean hasWon() {
		for (Stack<Card> foundation : foundations) {
			if (foundation.size() != 13) {
				return false;
			}
		}
		return true;
	}


	/** Starts a new game by clearing and reinitializing all stacks. */
	public void newGame() {
		stock.clear();
		waste.clear();
		for (Stack<Card> f : foundations) 
		{
			f.clear();
		}
		for (Stack<Card> p : piles) 
		{
			p.clear();
		}

		createStock();
		deal();

		startTime = System.currentTimeMillis();  // reset timer
		display.repaint();
	}


	/**
	 * Custom deal for testing: all foundations have 12 cards,
	 * and three Kings are already placed in the first three foundations.
	 * The last King is in the waste — one move away from winning.
	 */
	private void testDeal() {
		// Clear everything
		stock.clear();
		waste.clear();
		for (Stack<Card> f : foundations) f.clear();
		for (Stack<Card> p : piles) p.clear();

		// Create suits and ranks
		String[] suits = {"c", "d", "h", "s"};

		// Fill each foundation with ranks 1–12 (Ace → Queen)
		for (int i = 0; i < 4; i++) {
			for (int rank = 1; rank <= 12; rank++) {
				Card c = new Card(rank, suits[i]);
				c.turnUp();
				foundations[i].push(c);
			}
		}

		// Add Kings to the first three foundations
		for (int i = 0; i < 3; i++) {
			Card king = new Card(13, suits[i]);
			king.turnUp();
			foundations[i].push(king);
		}

		// Put the last King (♠) into the waste pile — one move to win
		Card lastKing = new Card(13, suits[3]);
		lastKing.turnUp();
		waste.push(lastKing);

		display.repaint();
	}
}	



