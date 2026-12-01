/* Defines the injectable operation that supplies one two-dice roll. */
package com.chess.random;

@FunctionalInterface
public interface DiceRoller {
    DiceRoll roll();
}