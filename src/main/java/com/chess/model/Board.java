/* Holds the rook and bishop and delegates capture checks to each piece. */
package com.chess.model;

import java.util.List;
import java.util.Objects;

public class Board {
    private final Rook rook;
    private final Bishop bishop;

    public Board(Rook rook, Bishop bishop) {
        this.rook = Objects.requireNonNull(rook, "Rook must not be null");
        this.bishop = Objects.requireNonNull(bishop, "Bishop must not be null");
    }

    public boolean canRookCaptureBishop() {
        return rook.canCapture(bishop);
    }

    public boolean canBishopCaptureRook() {
        return bishop.canCapture(rook);
    }

    public Rook getRook() {
        return rook;
    }

    public Bishop getBishop() {
        return bishop;
    }

    public List<Piece> getPieces() {
        return List.of(rook, bishop);
    }
}