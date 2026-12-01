/* Runs independent games and calculates win rates and the mean capture round among captured games. */
package com.chess.engine;

import com.chess.model.Bishop;
import com.chess.model.Board;
import com.chess.model.Color;
import com.chess.model.Position;
import com.chess.model.Rook;
import com.chess.random.CoinFlipper;
import com.chess.random.DiceRoller;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.stream.IntStream;

public final class WinRateAnalyzer {
    private WinRateAnalyzer() {}

    public static Summary analyze(int simulations, int maxRounds, CoinFlipper coinFlipper, DiceRoller diceRoller) {
        if (simulations <= 0 || maxRounds <= 0) {
            throw new IllegalArgumentException("Simulation and round counts must be greater than zero");
        }
        Objects.requireNonNull(coinFlipper, "coinFlipper must not be null");
        Objects.requireNonNull(diceRoller, "diceRoller must not be null");

        long[] totals = IntStream.range(0, simulations).mapToObj(index -> {
            Board board = new Board(
                    new Rook(Color.BLACK, Position.fromAlgebraic("h1")),
                    new Bishop(Color.WHITE, Position.fromAlgebraic("c3")));
            return new GameSimulation(board, coinFlipper, diceRoller).play(maxRounds);
        }).collect(() -> new long[2], (counts, result) -> {
            if (result.winner() == Color.WHITE) {
                counts[0]++;
                counts[1] += result.rounds().size();
            }
        }, (left, right) -> {
            left[0] += right[0];
            left[1] += right[1];
        });
        return new Summary(simulations, totals[0], totals[1]);
    }

    public record Summary(int simulations, long bishopWins, long totalCaptureRounds) {
        public double rookSurvivalRate() {
            return 100.0 * (simulations - bishopWins) / simulations;
        }

        public double bishopWinRate() {
            return 100.0 * bishopWins / simulations;
        }

        public OptionalDouble averageCaptureRound() {
            return bishopWins == 0 ? OptionalDouble.empty() : OptionalDouble.of((double) totalCaptureRounds / bishopWins);
        }
    }
}