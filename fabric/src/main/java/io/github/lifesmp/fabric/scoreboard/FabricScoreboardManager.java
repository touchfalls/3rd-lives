// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 touchfalls

package io.github.lifesmp.fabric.scoreboard;

import io.github.lifesmp.core.domain.model.PlayerColor;
import org.jetbrains.annotations.NotNull;

/**
 * Manages scoreboard team identifiers, formatting prefixes, and color mappings
 * for Fabric player visuals.
 */
public final class FabricScoreboardManager {

    public static final String TEAM_GREEN = "life_3_green";
    public static final String TEAM_GOLD = "life_2_gold";
    public static final String TEAM_RED = "life_1_red";
    public static final String TEAM_GRAY = "life_0_gray";

    /**
     * Obtains the team name corresponding to a player's remaining life count.
     *
     * @param lives life count
     * @return team name string
     */
    @NotNull
    public String getTeamName(int lives) {
        PlayerColor color = PlayerColor.fromLives(lives);
        return switch (color) {
            case GREEN -> TEAM_GREEN;
            case GOLD -> TEAM_GOLD;
            case RED -> TEAM_RED;
            case GRAY -> TEAM_GRAY;
        };
    }

    /**
     * Returns a colored dot prefix formatted with MiniMessage tags.
     *
     * @param lives life count
     * @return MiniMessage formatted prefix (e.g. "<green>● </green>")
     */
    @NotNull
    public String getFormattedPrefix(int lives) {
        PlayerColor color = PlayerColor.fromLives(lives);
        return switch (color) {
            case GREEN -> "<green>● </green>";
            case GOLD -> "<gold>● </gold>";
            case RED -> "<red>● </red>";
            case GRAY -> "<gray>● </gray>";
        };
    }
}
