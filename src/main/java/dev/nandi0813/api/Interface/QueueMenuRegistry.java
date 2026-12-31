package dev.nandi0813.api.Interface;

import org.bukkit.plugin.Plugin;

/**
 * Addon buttons of the ranked and unranked queue menus. If a slot is outside the menu or already used by a built-in
 * button, a category or another addon, the button is skipped and the core logs one warning per id. A button takes its
 * slot from the ladders. Changes show the next time a player opens the menu.
 * @since 2.16.0
 */
public interface QueueMenuRegistry {

    /**
     * Register a queue menu button. Main thread only.
     * @param owner The plugin that owns the button
     * @param button The button
     * @throws IllegalArgumentException if the id is already registered or invalid, or the slot is out of 0-53.
     */
    void register(Plugin owner, QueueMenuButton button);

    /**
     * Unregister a queue menu button. Main thread only.
     * @param id The button id
     * @return true if a button with this id was registered
     */
    boolean unregister(String id);

    /**
     * Unregister every button of a plugin. Main thread only.
     * Called automatically by the core when {@code owner} is disabled.
     * @param owner The plugin
     */
    void unregisterAll(Plugin owner);

}
