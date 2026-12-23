package pl.bnpc.plugin;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public final class AnswerListener implements Listener {
    private final BnpcPlugin plugin;
    private final int id;
    private final String node;

    public AnswerListener(BnpcPlugin plugin, int id, String node) {
        this.plugin = plugin;
        this.id = id;
        this.node = node;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        String key = event.getMessage().trim().toLowerCase();

        if (!plugin.isTalking(event.getPlayer(), id) || key.length() != 1) {
            return;
        }

        event.setCancelled(true);

        org.bukkit.Bukkit.getScheduler().runTask(
                plugin,
                () -> plugin.choose(event.getPlayer(), id, node, key)
        );
    }
}
