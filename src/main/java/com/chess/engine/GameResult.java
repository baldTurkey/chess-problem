/* Stores the winner, outcome description, and ordered round history of one game. */
package com.chess.engine;

import com.chess.model.Color;
import java.util.List;
import com.chess.engine.RoundRecord;

public record GameResult(
    Color winner,
    String summary,
    List<RoundRecord> rounds
) {}