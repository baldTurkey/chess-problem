/* Runs one game by default, or prints aggregated results for 100,000 games with --summary. */
package com.chess;

import com.chess.engine.GameResult;
import com.chess.engine.GameSimulation;
import com.chess.engine.RoundRecord;
import com.chess.engine.WinRateAnalyzer;
import com.chess.model.Bishop;
import com.chess.model.Board;
import com.chess.model.Color;
import com.chess.model.Position;
import com.chess.model.Rook;
import com.chess.random.CoinFlipper;
import com.chess.random.CoinSide;
import com.chess.random.DiceRoll;
import com.chess.random.DiceRoller;
import java.util.Random;

public class Main {
    private static final int TOTAL_ROUNDS = 15;

    public static void main(String[] args) {
        Random random = new Random();
        CoinFlipper coinFlipper = () -> random.nextBoolean() ? CoinSide.HEADS : CoinSide.TAILS;
        DiceRoller diceRoller = () -> new DiceRoll(random.nextInt(6) + 1, random.nextInt(6) + 1);

        if (args.length == 1 && args[0].equals("--summary")) {
            WinRateAnalyzer.Summary summary = WinRateAnalyzer.analyze(100_000, TOTAL_ROUNDS, coinFlipper, diceRoller);
            System.out.printf("Simulations: %,d%n", summary.simulations());
            System.out.printf("Rook survival rate: %.2f%%%n", summary.rookSurvivalRate());
            System.out.printf("Bishop win rate: %.2f%%%n", summary.bishopWinRate());
            System.out.println("Average capture round: " + (summary.averageCaptureRound().isPresent()
                    ? String.format("%.2f", summary.averageCaptureRound().getAsDouble()) : "N/A (no captures)"));
            return;
        }
        if (args.length != 0) {
            System.err.println("Usage: java -cp target/classes com.chess.Main [--summary]");
            return;
        }

        Rook blackRook = new Rook(Color.BLACK, Position.fromAlgebraic("h1"));
        Bishop whiteBishop = new Bishop(Color.WHITE, Position.fromAlgebraic("c3"));
        Board board = new Board(blackRook, whiteBishop);

        System.out.printf("Starting Positions -> Black Rook: %s | White Bishop: %s%n",
                blackRook.getPosition(), whiteBishop.getPosition());
        System.out.println("------------------------------------------------------");

        GameSimulation gameSimulation = new GameSimulation(board, coinFlipper, diceRoller);
        GameResult result = gameSimulation.play(TOTAL_ROUNDS);

        for (RoundRecord roundRecord : result.rounds()) {
            System.out.printf("Round %2d -> Coin Toss: %-5s | Dice Roll: %-15s | Rook -> %s%n",
                    roundRecord.round(),
                    roundRecord.coinToss(),
                    roundRecord.diceRoll(),
                    roundRecord.rookPosition());
        }

        System.out.println("------------------------------------------------------");
        System.out.println(result.summary());
    }
}