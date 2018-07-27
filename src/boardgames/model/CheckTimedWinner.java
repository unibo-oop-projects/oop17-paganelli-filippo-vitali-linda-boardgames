package boardgames.model;

import java.util.Optional;
import boardgames.utility.Colour;

public interface CheckTimedWinner {
    
    /**
     * Checks the winner of a timed match.
     * @return the Colour of the Player who has eated more Pieces, otherwise an empty Optional
     */
    Optional<Colour> checkPieceNumber();
}
