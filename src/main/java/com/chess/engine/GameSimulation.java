/* Plays rounds using injected coin flips and dice rolls, recording moves until capture or survival. */
package com.chess.engine;

import com.chess.model.Board;
import com.chess.model.Color;
import com.chess.random.CoinFlipper;
import com.chess.random.CoinSide;
import com.chess.random.DiceRoll;
import com.chess.random.DiceRoller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GameSimulation {
    private final Board board;
    private final CoinFlipper coinFlipper;
    private final DiceRoller diceRoller;

    public GameSimulation(Board board, CoinFlipper coinFlipper, DiceRoller diceRoller) {
        this.board = Objects.requireNonNull(board, "board must not be null");
        this.coinFlipper = Objects.requireNonNull(coinFlipper, "coinFlipper must not be null");
        this.diceRoller = Objects.requireNonNull(diceRoller, "diceRoller must not be null");
    }

    public GameResult play(int maxRounds) {
        if (maxRounds <= 0) {
            throw new IllegalArgumentException("maxRounds must be greater than 0: " + maxRounds);

        }

        List<RoundRecord> history = new ArrayList<>();
        for (int round = 1; round <= maxRounds; round++) {
            CoinSide coin = coinFlipper.flip();
            DiceRoll roll = diceRoller.roll();

            board.getRook().move(coin, roll.sum());
            boolean captured = board.canBishopCaptureRook();

            history.add(new RoundRecord (
                round,
                coin,
                roll,
                board.getRook().getPosition(),
                captured
            ));

            if (captured) {
                String reason = String.format(
                    "White (Bishop) wins! Captured Black (Rook) on %s in round %d.",
                    board.getRook().getPosition(), round);
                return new GameResult(Color.WHITE, reason, history);
            }


        }
        String reason = String.format(
            "Black (Rook) survived all %d rounds, ending on %s",
            maxRounds, board.getRook().getPosition());
        return new GameResult(Color.BLACK, reason, history);
    }

}