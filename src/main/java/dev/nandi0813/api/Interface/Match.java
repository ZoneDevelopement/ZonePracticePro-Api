package dev.nandi0813.api.Interface;

import dev.nandi0813.api.Enum.MatchType;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

import java.util.List;
import java.util.UUID;

public interface Match extends Spectatable {

    /**
     * Get the players of the match.
     * @return The players of the match
     */
    List<Player> getPlayers();

    /**
     * Get the spectators of the match.
     * @return The spectators of the match
     */
    List<Player> getSpectators();

    /**
     * Get the amount of wins needed to win the match.
     * @return The amount of wins needed to win the match
     */
    int getWinsNeeded();

    /**
     * Get the ladder name of the match.
     * @return The ladder name of the match, or null if not set
     */
    String getLadderName();

    /**
     * Get the ladder display name of the match.
     * @return The ladder display name of the match, or null if not set
     */
    String getLadderDisplayName();

    /**
     * Get the unique id of the match.
     * @return The match id, never null
     * @since 2.4.0
     */
    default String getMatchId() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.4.0+");
    }

    /**
     * Get the name of the arena the match is played in.
     * @return The arena name, never null
     * @since 2.4.0
     */
    default String getArenaName() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.4.0+");
    }

    /**
     * Check whether the match is ranked.
     * @return true if the match is ranked
     * @since 2.4.0
     */
    default boolean isRanked() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.4.0+");
    }

    /**
     * Check whether ZonePractice Pro saves the result of the match. Addons that keep their own records should
     * check this too.
     * @return true if the match counts, the default; always false for bot matches
     * @since 2.15.0
     */
    default boolean isStatsEnabled() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.15.0+");
    }

    /**
     * Choose whether ZonePractice Pro saves the result of the match: wins, losses, kills, deaths, streaks, Elo,
     * experience, divisions, match history, rivalries and reward commands. Works for every match, not only for
     * matches started by an addon. Has no effect on bot matches. Main thread only.
     * <p>
     * Call it in MatchStartEvent or right after startMatch. Kills and deaths counted before the call stay counted.
     * Match events still fire, and the match still uses up one of the players' daily matches.
     * @param statsEnabled false to save nothing
     * @since 2.15.0
     */
    default void setStatsEnabled(boolean statsEnabled) {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.15.0+");
    }

    /**
     * Check whether replay addons may record the match.
     * @return true if the match may be recorded, the default
     * @since 2.15.0
     */
    default boolean isReplayEnabled() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.15.0+");
    }

    /**
     * Choose whether replay addons may record the match. Independent of {@link #setStatsEnabled(boolean)}.
     * Main thread only.
     * <p>
     * Call it in MatchStartEvent or right after startMatch. Replay addons should check
     * {@link #isReplayEnabled()} when the match starts and again before they save the replay.
     * @param replayEnabled false to keep the match out of replays
     * @since 2.15.0
     */
    default void setReplayEnabled(boolean replayEnabled) {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.15.0+");
    }

    /**
     * Get the players who won the match. Known from the moment the match is decided: in {@link
     * dev.nandi0813.api.Event.EloGainEvent} and MatchEndEvent, but not yet in the last MatchRoundEndEvent.
     * @return The winner of a duel or party FFA, or the players of the winning team who are still in the match.
     *         Empty while the match runs, for a draw and for bot matches (see BotMatchEndEvent)
     * @since 2.16.0
     */
    default List<Player> getWinners() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.16.0+");
    }

    /**
     * Check whether the match was made by the ranked or unranked queue.
     * @return true for a queue match; false for duel requests, party matches, bot matches and startMatch
     * @since 2.16.0
     */
    default boolean isQueueMatch() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.16.0+");
    }

    /**
     * Get the type of the match.
     * @return The match type, never null; {@link MatchType#UNKNOWN} for types added by a newer core version
     * @since 2.4.0
     */
    default MatchType getMatchType() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.4.0+");
    }

    /**
     * Get how long the match has been running.
     * @return The duration in seconds
     * @since 2.4.0
     */
    default int getDurationSeconds() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.4.0+");
    }

    /**
     * Get the current round number.
     * @return The current round number, 1-based
     * @since 2.4.0
     */
    default int getCurrentRoundNumber() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.4.0+");
    }

    /**
     * Get the inventory snapshots of every player in every finished round. Main thread only.
     * Snapshots of a round are available from MatchRoundEndEvent of that round, and all of them from MatchEndEvent.
     * @return An unmodifiable list sorted by round number, never null. Players offline at round end are missing.
     * @since 2.6.0
     */
    default List<RoundInventory> getRoundInventories() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.6.0+");
    }

    /**
     * Get the inventory snapshots of one player in every finished round. Main thread only.
     * @param player The player's unique id
     * @return An unmodifiable list sorted by round number, never null
     * @since 2.6.0
     */
    default List<RoundInventory> getRoundInventories(UUID player) {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.6.0+");
    }

    /**
     * Get the inventory snapshot of one player in one round. Main thread only.
     * @param player The player's unique id
     * @param round The round number, 1-based
     * @return The snapshot, or null if none was saved for that player and round
     * @since 2.6.0
     */
    default RoundInventory getRoundInventory(UUID player, int round) {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.6.0+");
    }

    /**
     * Get the name of the arena the match was asked for. For a match in an arena copy this is the original arena.
     * @return The original arena name, never null
     * @since 2.11.0
     */
    default String getOriginalArenaName() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.11.0+");
    }

    /**
     * Get the world of the arena the match is played in.
     * @return The arena world, never null
     * @since 2.11.0
     */
    default World getArenaWorld() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.11.0+");
    }

    /**
     * Get the box covering every block of the arena the match is played in. The upper corner is exclusive.
     * @return The arena bounds, never null
     * @since 2.11.0
     */
    default BoundingBox getArenaBounds() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.11.0+");
    }

    /**
     * Check whether the match is played in a build arena or an arena copy. Such arenas host one match at a time.
     * @return true for a build arena or an arena copy
     * @since 2.11.0
     */
    default boolean isBuildArena() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.11.0+");
    }

    /**
     * Get the bot bodies taking part in the match. Empty for matches without bots.
     * @return The bot bodies of the match, never null
     * @since 2.11.0
     */
    default List<Player> getBotBodies() {
        throw new UnsupportedOperationException("Requires ZonePractice Pro with API 2.11.0+");
    }

}
