// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 touchfalls

package io.github.lifesmp.fabric.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.world.level.Level;

/** Minecraft calls whose API differs between 1.21.1 and 26.x. The 26.x copy lives in src/mc26_2. */
public final class McCompat {

    private McCompat() {
    }

    public static String name(GameProfile profile) {
        return profile.getName();
    }

    public static String dimensionId(Level level) {
        return level.dimension().location().toString();
    }

    public static boolean hasPermission(CommandSourceStack source, int level) {
        return source.hasPermission(level);
    }

    public static ClickEvent runCommand(String command) {
        return new ClickEvent(ClickEvent.Action.RUN_COMMAND, command);
    }
}
