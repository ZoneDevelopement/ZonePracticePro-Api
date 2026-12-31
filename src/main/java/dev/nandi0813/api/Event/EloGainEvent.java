package dev.nandi0813.api.Event;

import dev.nandi0813.api.Interface.Match;
import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Fired on the main thread before the winner of a ranked match gains elo. Listeners may change the gain.
 * The elo the loser loses is not affected. Not fired when the winner gains nothing. Not cancellable.
 * @since 2.16.0
 */
@Getter
public class EloGainEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    /** The ranked match, never null. */
    private final Match match;
    /** The winner, never null. */
    private final Player player;
    /** The ladder name, never null. */
    private final String ladderName;
    /** The elo the winner gains, never negative. */
    private int gain;

    /**
     * Create a new elo gain event.
     * @param match The ranked match
     * @param player The winner
     * @param ladderName The ladder name
     * @param gain The elo the winner gains
     */
    public EloGainEvent(Match match, Player player, String ladderName, int gain) {
        this.match = match;
        this.player = player;
        this.ladderName = ladderName;
        this.gain = gain;
    }

    /**
     * Change the elo the winner gains.
     * @param gain The new gain; a negative value counts as 0
     */
    public void setGain(int gain) {
        this.gain = Math.max(0, gain);
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    /**
     * Get the handler list of this event.
     * @return The handler list
     */
    public static HandlerList getHandlerList() {
        return handlers;
    }

}
