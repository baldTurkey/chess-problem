/* Checks rook captures along files or ranks and moves up or down according to the coin toss. */
package com.chess.model;

import com.chess.random.CoinSide;
import java.util.Objects;

public class Rook extends Piece {

    public Rook(Color color, Position position) {
        super(color, position);

    }

    @Override
    public boolean canCapture(Piece target) {
        Objects.requireNonNull(target, "Target piece must not be null");
        return this.position.isSameFileOrRank(target.getPosition());


    }

    public void move(CoinSide direction, int steps) {
        Objects.requireNonNull(direction, "Direction must not be null");
        this.position = (direction == CoinSide.HEADS)
                ? this.position.moveUp(steps)
                : this.position.moveDown(steps);
    }
}