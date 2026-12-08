package com.arthou.nationalityflags;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

public final class FlagData {
    public static final long ROTATION_TICKS = 40L;
    public static final String FLAG_TAG_PREFIX = "nf_28_flag_";
    public static final List<String> LEGACY_FLAG_TAG_PREFIXES = List.of("nf_flag_", "nf_1211_flag_");
    public static final String SEPARATOR = "";

    private FlagData() {
    }

    // Clicking a flag adds it; clicking it again removes it. Several flags rotate on the name.
    static void toggleCountry(ServerPlayer player, FlagCountry country) {
        String tag = FLAG_TAG_PREFIX + country.id;
        if (!player.removeTag(tag)) {
            player.addTag(tag);
        }
    }

    static void clear(ServerPlayer player) {
        for (FlagCountry country : FlagCountry.values()) {
            player.removeTag(FLAG_TAG_PREFIX + country.id);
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

    public static Component prefixFor(FlagCountry country) {
        // White so chat formats that color the whole name (e.g. QSMP's yellow) don't tint the flag.
        return country == null ? null : Component.literal(country.glyph + " " + SEPARATOR + " ").withStyle(ChatFormatting.WHITE);
    }

    public static FlagCountry activeCountry(List<String> countries, long gameTime) {
        if (countries == null || countries.isEmpty()) {
            return null;
        }
        return FlagCountry.byId(countries.get((int) Math.floorMod(gameTime / ROTATION_TICKS, (long) countries.size())));
    }

    public static Component decorate(ServerPlayer player, Component name) {
        return decorate(prefixFor(activeCountry(selectedCountries(player), player.level().getGameTime())), name);
    }

    public static Component decorate(Component prefix, Component name) {
        if (prefix == null || name == null) {
            return name;
        }
        if (hasPrefix(name)) {
            return Component.empty().append(prefix).append(stripPrefix(name));
        }
        return Component.empty().append(prefix).append(name.copy());
    }

    public static boolean hasPrefix(Component name) {
        return name != null && name.getString().contains(SEPARATOR);
    }

    public static MutableComponent stripPrefix(Component component) {
        if (component == null) {
            return Component.empty();
        }
        MutableComponent copy = component.copy();
        List<Component> siblings = copy.getSiblings();
        for (int index = 0; index < siblings.size(); index++) {
            if (siblings.get(index).getString().contains(SEPARATOR)) {
                siblings.remove(index);
                return copy;
            }
        }
        return Component.literal(stripPrefixText(component.getString()));
    }

    public static String stripPrefixText(String raw) {
        if (raw == null) {
            return "";
        }
        int separator = raw.indexOf(SEPARATOR);
        if (separator < 0) {
            return raw;
        }
        int end = separator + SEPARATOR.length();
        while (end < raw.length() && raw.charAt(end) == ' ') {
            end++;
        }
        return raw.substring(end);
    }
}
