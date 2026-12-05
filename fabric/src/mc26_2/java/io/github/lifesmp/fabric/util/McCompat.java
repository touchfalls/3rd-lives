// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 touchfalls

package io.github.lifesmp.fabric.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.world.level.Level;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;

/** Minecraft calls whose API differs between 1.21.1 and 26.x. The 1.21.1 copy lives in src/mc1_21_1. */
public final class McCompat {

    private McCompat() {
    }

    public static String name(GameProfile profile) {
        return profile.name();
    }

    public static String dimensionId(Level level) {
        return level.dimension().identifier().toString();
    }

    public static boolean hasPermission(CommandSourceStack source, int level) {
        return source.permissions().hasPermission(new Permission.HasCommandLevel(PermissionLevel.byId(level)));
    }

    public static ClickEvent runCommand(String command) {
        return new ClickEvent.RunCommand(command);
    }
}
