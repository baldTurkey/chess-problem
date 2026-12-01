/* Defines bishop capture using diagonal alignment with a target. */
package com.chess.model;

import java.util.Objects;

public class Bishop extends Piece {

    public Bishop(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean canCapture(Piece target) {
        Objects.requireNonNull(target, "Target piece must not be null");
        return this.position.isSameDiagonal(target.getPosition());
    }
}