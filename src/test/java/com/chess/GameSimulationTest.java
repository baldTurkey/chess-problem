package com.chess;

import com.chess.engine.GameResult;
import com.chess.engine.GameSimulation;
import com.chess.model.Bishop;
import com.chess.model.Rook;
import com.chess.model.Board;
import com.chess.model.Color;
import com.chess.model.Position;
import com.chess.random.CoinSide;
import com.chess.random.DiceRoll;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.*;

class GameSimulationTest {

    @Test
    void positionWrapsAcrossBoardEdges() {
        Position h1 = Position.fromAlgebraic("h1");
        assertEquals("b1", h1.moveRight(2).toAlgebraic());
        assertEquals("h1", h1.moveUp(8).toAlgebraic());
        assertEquals("h3", h1.moveUp(10).toAlgebraic());
    }

    @Test
    void captureRulesValidateStraightLinesAndDiagonals() {
        Bishop bishop = new Bishop(Color.WHITE, Position.fromAlgebraic("c3"));
        Rook rookOnDiagonal = new Rook(Color.BLACK, Position.fromAlgebraic("f6"));
        Rook rookOnFile = new Rook(Color.BLACK, Position.fromAlgebraic("c7"));
        Rook safeRook = new Rook(Color.BLACK, Position.fromAlgebraic("h1"));

        Board diagonalBoard = new Board(rookOnDiagonal, bishop);
        assertTrue(diagonalBoard.canBishopCaptureRook());
        assertFalse(diagonalBoard.canRookCaptureBishop());

        Board fileBoard = new Board(rookOnFile, bishop);
        assertFalse(fileBoard.canBishopCaptureRook());
        assertTrue(fileBoard.canRookCaptureBishop());

        Board safeBoard = new Board(safeRook, bishop);
        assertFalse(safeBoard.canBishopCaptureRook());
        assertFalse(safeBoard.canRookCaptureBishop());
    }

    @Test
    void bishopWinsImmediatelyWhenRookLandsOnDiagonal() {
        Board board = new Board(
            new Rook(Color.BLACK, Position.fromAlgebraic("h1")),
            new Bishop(Color.WHITE, Position.fromAlgebraic("c3"))
        );

        GameSimulation simulation = new GameSimulation(
            board,
            () -> CoinSide.HEADS,
            () -> new DiceRoll(3, 4)
        );

        GameResult result = simulation.play(15);

        assertEquals(Color.WHITE, result.winner());
        assertEquals(1, result.rounds().size());
        assertEquals("h8", result.rounds().get(0).rookPosition().toAlgebraic());
        assertTrue(result.rounds().get(0).bishopCapturedRook());
    }

    @Test
    void rookWinsWhenSurvivingAllFifteenRounds() {
        Board board = new Board(
            new Rook(Color.BLACK, Position.fromAlgebraic("h1")),
            new Bishop(Color.WHITE, Position.fromAlgebraic("c3"))
        );

        GameSimulation simulation = new GameSimulation(
            board,
            () -> CoinSide.HEADS,
            () -> new DiceRoll(4, 4)
        );

        GameResult result = simulation.play(15);

        assertEquals(Color.BLACK, result.winner());
        assertEquals(15, result.rounds().size());
        assertEquals("h1", result.rounds().get(14).rookPosition().toAlgebraic());
    }

    @Test
    void multiRoundSequenceTracksStateAndCapturesOnExactTurn() {
        Board board = new Board(
            new Rook(Color.BLACK, Position.fromAlgebraic("h1")),
            new Bishop(Color.WHITE, Position.fromAlgebraic("c3"))
        );

        Queue<CoinSide> coins = new ArrayDeque<>(List.of(CoinSide.TAILS, CoinSide.HEADS));
        Queue<DiceRoll> rolls = new ArrayDeque<>(List.of(new DiceRoll(1, 2), new DiceRoll(1, 1)));

        GameSimulation simulation = new GameSimulation(board, coins::remove, rolls::remove);
        GameResult result = simulation.play(15);

        assertEquals(Color.WHITE, result.winner());
        assertEquals(2, result.rounds().size());
        assertEquals("h6", result.rounds().get(0).rookPosition().toAlgebraic());
        assertEquals("h8", result.rounds().get(1).rookPosition().toAlgebraic());
    }
}