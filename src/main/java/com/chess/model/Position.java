/* Converts chess coordinates, checks alignment, and returns new positions for wraparound moves. */
package com.chess.model;

import java.util.Objects;


public final class Position {
    public static final int BOARD_SIZE = 8;
    private final int file;
    private final int rank;

    public Position(int file, int rank) {
        if (file < 0 || file >= BOARD_SIZE || rank < 0 || rank >= BOARD_SIZE) {
            throw new IllegalArgumentException("Coordinates (%d, %d) are out of bounds".formatted(file, rank));
        }
        this.file = file;
        this.rank = rank;
    }

    public static Position fromAlgebraic(String square) {
        if (square == null || square.length() != 2) {
            throw new IllegalArgumentException("Square must two characters long, got " + square);

        }
        int parsedFile = Character.toLowerCase(square.charAt(0)) - 'a';
        int parsedRank = square.charAt(1) - '1';
        return new Position(parsedFile, parsedRank);
    }

    public String toAlgebraic() {
        char fileChar = (char) ('a' + file);
        char rankChar = (char) ('1' + rank);
        return "" + fileChar + rankChar;
    }

    public Position moveUp(int steps) {
        validateSteps(steps);
        return new Position(file, (rank + steps % BOARD_SIZE) % BOARD_SIZE);
    }

    public Position moveDown(int steps) {
        validateSteps(steps);
        return new Position(file, Math.floorMod(rank - steps % BOARD_SIZE, BOARD_SIZE));
    }

    public Position moveRight(int steps) {
        validateSteps(steps);
        return new Position((file + steps % BOARD_SIZE) % BOARD_SIZE, rank);
    }

    public boolean isSameFileOrRank(Position other) {
        Objects.requireNonNull(other, "Other position must not be null");
        return this.file == other.file || this.rank == other.rank;
    }

    public boolean isSameDiagonal(Position other) {
        Objects.requireNonNull(other, "Other position must not be null");
        return Math.abs(this.file - other.file) == Math.abs(this.rank - other.rank);
    }

    private void validateSteps(int steps) {
        if (steps < 0) {
            throw new IllegalArgumentException("Movement steps cannot be negative: " + steps);

        }
    }

    public int getFile() {
        return file;
    }

    public int getRank() {
        return rank;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Position other)) return false;
        return file == other.file && rank == other.rank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(file, rank);
    }

    @Override
    public String toString() {
        return toAlgebraic();
    }



}

