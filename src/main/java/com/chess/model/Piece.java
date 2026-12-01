/* Provides shared color and position accessors and requires each piece to implement capture checks. */
package com.chess.model;

import java.util.Objects;

public abstract class Piece {
    private final Color color;
    protected Position position;

    protected Piece(Color color, Position position) {
        this.color = Objects.requireNonNull(color, "Color must not be null");
        this.position = Objects.requireNonNull(position, "Position must not be null");
    }
    public Color getColor() {
        return color;
    }
    public Position getPosition() {
        return position;
    }
    public void setPosition(Position position) {
        this.position = Objects.requireNonNull(position, "Position must not be null");
    }

    public abstract boolean canCapture(Piece target);
}