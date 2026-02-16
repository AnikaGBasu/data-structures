/**
 * Card.java
 * Represents a single playing card in Solitaire.
 * 
 * @author Anika Basu
 * @version October 2025
 */
public class Card {

    private int rank;          // 1 = Ace, 11 = Jack, 12 = Queen, 13 = King
    private String suit;       // "c", "d", "h", or "s"
    private boolean isFaceUp;  // true if face up

    /**
     * Constructs a new Card with the given rank and suit.
     * All cards start face down by default.
     */
    public Card(int rank, String suit) {
        this.rank = rank;
        this.suit = suit;
        this.isFaceUp = false;
    }

    /** Returns the rank (1–13). */
    public int getRank() {
        return rank;
    }

    /** Returns the suit ("c", "d", "h", or "s"). */
    public String getSuit() {
        return suit;
    }

    /** Returns true if the card is red (♦ or ♥). */
    public boolean isRed() {
        return suit.equals("d") || suit.equals("h");
    }

    /** Returns true if the card is face up. */
    public boolean isFaceUp() {
        return isFaceUp;
    }

    /** Turns the card face up. */
    public void turnUp() {
        isFaceUp = true;
    }

    /** Turns the card face down. */
    public void turnDown() {
        isFaceUp = false;
    }

    /**
     * Returns the filename for this card’s image.
     * If face down → "cards\\back.gif"
     * If face up → e.g. "cards\\ac.gif", "cards\\td.gif", "cards\\kh.gif"
     */
    public String getFileName() {
        if (!isFaceUp) {
            return "cards/back.png";
        }

        String fileRank;
        switch (rank) {
            case 1:  fileRank = "a"; break;
            case 10: fileRank = "t"; break;
            case 11: fileRank = "j"; break;
            case 12: fileRank = "q"; break;
            case 13: fileRank = "k"; break;
            default: fileRank = Integer.toString(rank);
        }

        return "cards/" + fileRank + suit + ".gif";
    }

    /** For debugging — returns a readable string like "Qh (up)" */
    public String toString() {
        String rankStr;
        switch (rank) {
            case 1:  rankStr = "A"; break;
            case 11: rankStr = "J"; break;
            case 12: rankStr = "Q"; break;
            case 13: rankStr = "K"; break;
            default: rankStr = Integer.toString(rank);
        }

        return rankStr + suit + (isFaceUp ? " (up)" : " (down)");
    }
}
