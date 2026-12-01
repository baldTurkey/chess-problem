/* Validates two dice values and supplies their sum and printable representation. */
package com.chess.random;

public record DiceRoll(int die1, int die2) {
    public DiceRoll {
        if (die1 < 1 || die1 > 6 || die2 < 1 || die2 > 6) {
            throw new IllegalArgumentException("Dice rolls must be between 1 and 6, got " + die1 + " and " + die2);
        }
    }

    public int sum() {
        return die1 + die2;
    }

    @Override
    public String toString() {
        return String.format("[%d, %d] (sum: %d)", die1, die2, sum());
    }
}