/* Stores a round number, coin toss, dice roll, resulting rook position, and capture status. */
package com.chess.engine;

import com.chess.model.Position;
import com.chess.random.CoinSide;
import com.chess.random.DiceRoll;

public record RoundRecord(
    int round,
    CoinSide coinToss,
    DiceRoll diceRoll,
    Position rookPosition,
    boolean bishopCapturedRook
) {}