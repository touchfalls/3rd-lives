// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 touchfalls

package io.github.lifesmp.fabric.scoreboard;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FabricScoreboardManagerTest {

    @Test
    @DisplayName("Verify team names and prefix mappings for all life values")
    void teamMappings() {
        FabricScoreboardManager manager = new FabricScoreboardManager();

        assertThat(manager.getTeamName(3)).isEqualTo(FabricScoreboardManager.TEAM_GREEN);
        assertThat(manager.getTeamName(2)).isEqualTo(FabricScoreboardManager.TEAM_GOLD);
        assertThat(manager.getTeamName(1)).isEqualTo(FabricScoreboardManager.TEAM_RED);
        assertThat(manager.getTeamName(0)).isEqualTo(FabricScoreboardManager.TEAM_GRAY);

        assertThat(manager.getFormattedPrefix(3)).contains("<green>");
        assertThat(manager.getFormattedPrefix(2)).contains("<gold>");
        assertThat(manager.getFormattedPrefix(1)).contains("<red>");
        assertThat(manager.getFormattedPrefix(0)).contains("<gray>");
    }
}
