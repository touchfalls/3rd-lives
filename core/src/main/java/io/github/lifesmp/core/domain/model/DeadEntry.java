// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 touchfalls

package io.github.lifesmp.core.domain.model;

import org.jetbrains.annotations.NotNull;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A player serving a death ban.
 *
 * @param uuid        player UUID
 * @param name        last known username, or the UUID when a displayable name is unavailable
 * @param bannedUntil timestamp until which the death ban lasts
 */
public record DeadEntry(
        @NotNull UUID uuid,
        String name,
        @NotNull Instant bannedUntil
) {
    public DeadEntry {
        Objects.requireNonNull(uuid, "uuid cannot be null");
        Objects.requireNonNull(bannedUntil, "bannedUntil cannot be null");
        if (name == null || name.isBlank() || name.length() > 16 || name.contains("<")
                || name.chars().anyMatch(Character::isISOControl)) {
            name = uuid.toString();
        }
    }
}
