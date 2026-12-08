package com.arthou.nationalityflags;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

public final class FlagData {
    public static final long ROTATION_TICKS = 40L;
    public static final String SEPARATOR = "\ue999";
    private static final ResourceLocation FLAG_FONT = NationalityFlags.id("flags");
    private static final String FLAG_TAG_PREFIX = "nf_28_flag_";
    private static final List<String> LEGACY_FLAG_TAG_PREFIXES = List.of("nf_flag_", "nf_1211_flag_");

    private FlagData() {
    }

    static void toggleCountry(ServerPlayer player, FlagCountry country) {
        String tag = FLAG_TAG_PREFIX + country.id;
        if (!player.removeTag(tag)) {
            player.addTag(tag);
        }
    }

    static void clear(ServerPlayer player) {
        for (FlagCountry c : FlagCountry.values()) {
            player.removeTag(FLAG_TAG_PREFIX + c.id);
        }
    }

    public static List<String> selectedCountries(ServerPlayer player) {
        List<String> countries = new ArrayList<>();
        for (FlagCountry country : FlagCountry.values()) {
            if (player.getTags().contains(FLAG_TAG_PREFIX + country.id)) {
                countries.add(country.id);
            }
        }
        return countries;
    }

    static void copySelection(ServerPlayer original, ServerPlayer replacement) {
        for (String country : selectedCountries(original)) {
            replacement.addTag(FLAG_TAG_PREFIX + country);
        }
    }

    static void migrateLegacyFlags(ServerPlayer player) {
        for (FlagCountry country : FlagCountry.values()) {
            for (String prefix : LEGACY_FLAG_TAG_PREFIXES) {
                if (player.removeTag(prefix + country.id)) {
                    player.addTag(FLAG_TAG_PREFIX + country.id);
                }
            }
        }
    }

    public static FlagCountry activeCountry(List<String> countries, long gameTime) {
        if (countries == null || countries.isEmpty()) {
            return null;
        }
        return FlagCountry.byId(countries.get((int) Math.floorMod(gameTime / ROTATION_TICKS, (long) countries.size())));
    }

    // White so chat formats that color the whole name (e.g. QSMP's yellow) don't tint the flag.
    public static Component prefixFor(FlagCountry country) {
        if (country == null) {
            return null;
        }
        return Component.empty().withStyle(ChatFormatting.WHITE)
            .append(Component.literal(country.glyph).withStyle(style -> style.withFont(FLAG_FONT)))
            .append(" ")
            .append(Component.literal(SEPARATOR).withStyle(style -> style.withFont(FLAG_FONT)))
            .append(" ");
    }

    public static Component decorate(ServerPlayer player, Component name) {
        return decorate(prefixFor(activeCountry(selectedCountries(player), player.level().getGameTime())), name);
    }

    public static Component decorate(Component prefix, Component name) {
        if (prefix == null || name == null || name.getString().contains(SEPARATOR)) {
            return name;
        }
        return Component.empty().append(prefix).append(name);
    }
}
