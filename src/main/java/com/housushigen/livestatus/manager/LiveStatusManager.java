package com.housushigen.livestatus.manager;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public class LiveStatusManager {
    private static final String TEAM_NAME = "stream";

    /**
     * Toggle the live status of a player
     * @param player The player to toggle
     * @return true if now live, false if not live
     */
    public boolean toggleLiveStatus(ServerPlayer player) {
        // Check actual team membership
        boolean isInTeam = isLive(player);

        // Toggle based on actual team state
        boolean newStatus = !isInTeam;
        updatePlayerTeam(player, newStatus);

        return newStatus;
    }

    /**
     * Check if a player is currently live (based on team membership)
     * @param player The player to check
     * @return true if the player is in the stream team
     */
    public boolean isLive(ServerPlayer player) {
        Scoreboard scoreboard = player.level().getScoreboard();
        PlayerTeam playerTeam = scoreboard.getPlayersTeam(player.getScoreboardName());
        return playerTeam != null && TEAM_NAME.equals(playerTeam.getName());
    }

    /**
     * Set a player's live status
     * @param player The player
     * @param isLive Whether the player is live
     */
    public void setLiveStatus(ServerPlayer player, boolean isLive) {
        updatePlayerTeam(player, isLive);
    }

    /**
     * Update the player's team based on their live status
     * @param player The player
     * @param isLive Whether the player is live
     */
    private void updatePlayerTeam(ServerPlayer player, boolean isLive) {
        Scoreboard scoreboard = player.level().getScoreboard();
        PlayerTeam streamTeam = scoreboard.getPlayerTeam(TEAM_NAME);
        boolean isInTeam = isLive(player);

        if (isLive) {
            // Only add if not already in team
            if (!isInTeam) {
                // Create team if it doesn't exist
                if (streamTeam == null) {
                    streamTeam = scoreboard.addPlayerTeam(TEAM_NAME);
                }
                // Add player to team
                scoreboard.addPlayerToTeam(player.getScoreboardName(), streamTeam);
            }
        } else {
            // Only remove if actually in team
            if (isInTeam && streamTeam != null) {
                scoreboard.removePlayerFromTeam(player.getScoreboardName(), streamTeam);
            }
        }
    }
}
