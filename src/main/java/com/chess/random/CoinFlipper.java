/* Defines the injectable operation that supplies one coin toss. */
package com.chess.random;

@FunctionalInterface
public interface CoinFlipper {
    CoinSide flip();
}