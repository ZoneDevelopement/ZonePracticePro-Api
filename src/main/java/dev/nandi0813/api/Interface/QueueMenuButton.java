package dev.nandi0813.api.Interface;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * An addon button in the ranked and unranked queue menus. Implemented by addons and registered with
 * {@link QueueMenuRegistry#register(org.bukkit.plugin.Plugin, QueueMenuButton)}.
 * @since 2.16.0
 */
public interface QueueMenuButton {

    /**
     * Unique id, lowercase [a-z0-9_-].
     * @return The id, never null
     */
    String getId();

    /**
     * Slot in the menu, 0-53, on every category page.
     * @return The slot
     */
    int getSlot();

    /**
     * The button's icon. Everyone sees the same queue menu, so the icon cannot depend on the viewer. Called on the
     * main thread.
     * @param ranked true for the ranked menu, false for the unranked menu
     * @return The icon, or null to leave the button out of this menu
     */
    ItemStack getIcon(boolean ranked);

    /**
     * Called on the main thread when a player clicks the button. Typically opens the addon's own GUI.
     * @param player The player
     * @param ranked true for the ranked menu, false for the unranked menu
     */
    void onClick(Player player, boolean ranked);

}
