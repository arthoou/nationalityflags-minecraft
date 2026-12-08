package net.mcreator.nationality.procedures;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;

public class FlagPrefixData {
	public static final String FLAG_TAG_PREFIX = "nf_flag_";
	public static final String SEPARATOR = "\ue999";

	private static final Country[] COUNTRIES = {
		new Country("Algeria", "Algeria", "\ue901"),
		new Country("Andorra", "Andorra", "\ue902"),
		new Country("Argentina", "Argentina", "\ue903"),
		new Country("Australia", "Australia", "\ue904"),
		new Country("Bolivia", "Bolivia", "\ue905"),
		new Country("Brasil", "Brazil", "\ue906"),
		new Country("Canada", "Canada", "\ue907"),
		new Country("Chile", "Chile", "\ue908"),
		new Country("Colombia", "Colombia", "\ue909"),
		new Country("Drc", "Democratic Republic of the Congo", "\ue910"),
		new Country("Inglaterra", "England", "\ue911"),
		new Country("Finlandia", "Finland", "\ue912"),
		new Country("Franca", "France", "\ue913"),
		new Country("Alemanha", "Germany", "\ue914"),
		new Country("Honduras", "Honduras", "\ue915"),
		new Country("India", "India", "\ue916"),
		new Country("Italia", "Italy", "\ue917"),
		new Country("Japao", "Japan", "\ue918"),
		new Country("Mexico", "Mexico", "\ue919"),
		new Country("Paises", "Netherlands", "\ue920"),
		new Country("Noruega", "Norway", "\ue921"),
		new Country("Peru", "Peru", "\ue922"),
		new Country("Portugal", "Portugal", "\ue923"),
		new Country("Porto", "Puerto Rico", "\ue924"),
		new Country("Coreia", "South Korea", "\ue925"),
		new Country("Espanha", "Spain", "\ue926"),
		new Country("Suica", "Switzerland", "\ue927"),
		new Country("Reino", "United Kingdom", "\ue928"),
		new Country("Eua", "United States", "\ue929"),
		new Country("Venezuela", "Venezuela", "\ue930"),
		new Country("Russia", "Russia", "\ue931"),
		new Country("Grecia", "Greece", "\ue932"),
		new Country("Ucrania", "Ukraine", "\ue933"),
		new Country("Polonia", "Poland", "\ue934"),
		new Country("China", "China", "\ue935"),
		new Country("Turquia", "Turkey", "\ue936"),
		new Country("Paraguai", "Paraguay", "\ue937"),
		new Country("Uruguai", "Uruguay", "\ue938"),
		new Country("Filipinas", "Philippines", "\ue939"),
		new Country("Letonia", "Latvia", "\ue940"),
		new Country("Tchequia", "Czechia", "\ue941"),
		new Country("Indonesia", "Indonesia", "\ue942"),
		new Country("Austria", "Austria", "\ue943"),
		new Country("Guatemala", "Guatemala", "\ue944"),
		new Country("Romenia", "Romania", "\ue945"),
		new Country("Croacia", "Croatia", "\ue946"),
		new Country("Belgica", "Belgium", "\ue947"),
		new Country("AfricaSul", "South Africa", "\ue948"),
		new Country("Tailandia", "Thailand", "\ue949"),
		new Country("Dinamarca", "Denmark", "\ue94a"),
		new Country("Suecia", "Sweden", "\ue94b"),
		new Country("Irlanda", "Ireland", "\ue94c"),
		new Country("Bangladesh", "Bangladesh", "\ue94d"),
		new Country("Vietna", "Vietnam", "\ue94e"),
		new Country("Egito", "Egypt", "\ue94f"),
		new Country("Singapura", "Singapore", "\ue950"),
		new Country("Malasia", "Malaysia", "\ue951"),
		new Country("ArabiaSaudita", "Saudi Arabia", "\ue952"),
		new Country("Nigeria", "Nigeria", "\ue953"),
		new Country("Gana", "Ghana", "\ue954"),
	};

	private static final Map<String, Country> COUNTRIES_BY_TEAM = new LinkedHashMap<>();

	static {
		for (Country country : COUNTRIES)
			COUNTRIES_BY_TEAM.put(country.teamName, country);
	}

	public static Country[] countries() {
		return COUNTRIES.clone();
	}

	public static boolean isKnownCountry(String teamName) {
		return COUNTRIES_BY_TEAM.containsKey(teamName);
	}

	public static void setCountry(Entity entity, String teamName) {
		if (entity == null || !isKnownCountry(teamName))
			return;
		String tag = FLAG_TAG_PREFIX + teamName;
		if (entity.getTags().contains(tag))
			entity.removeTag(tag);
		else
			entity.addTag(tag);
	}

	public static void clearAll(Entity entity) {
		if (entity == null)
			return;
		clearCountry(entity);
	}

	public static String selectedCountry(Entity entity) {
		return activeCountry(entity);
	}

	public static String activeCountry(Entity entity) {
		if (entity == null)
			return null;
		String[] selected = selectedCountries(entity);
		if (selected.length == 0)
			return null;
		long gameTime = entity.level() == null ? 0 : entity.level().getGameTime();
		return selected[(int) ((gameTime / 40L) % selected.length)];
	}

	public static String[] selectedCountries(Entity entity) {
		if (entity == null)
			return new String[0];
		java.util.List<String> selected = new java.util.ArrayList<>();
		for (Country country : COUNTRIES) {
			if (entity.getTags().contains(FLAG_TAG_PREFIX + country.teamName))
				selected.add(country.teamName);
		}
		return selected.toArray(new String[0]);
	}

	public static int selectedCount(Entity entity) {
		return selectedCountries(entity).length;
	}

	public static boolean hasPrefix(Entity entity) {
		return selectedCount(entity) > 0;
	}

	public static Component prefixFor(Entity entity) {
		String prefix = prefixString(entity);
		return prefix.isEmpty() ? null : Component.literal(prefix).withStyle(net.minecraft.ChatFormatting.WHITE);
	}

	public static Component decorate(Entity entity, Component displayName) {
		Component prefix = prefixFor(entity);
		return decorate(prefix, displayName);
	}

	public static Component decorate(Component prefix, Component displayName) {
		if (prefix == null || displayName == null)
			return displayName;
		String prefixText = prefix.getString();
		String displayText = displayName.getString();
		if (prefixText.isEmpty() || displayText.startsWith(prefixText) || displayText.contains(SEPARATOR))
			return displayName;
		return Component.empty().append(prefix).append(displayName.copy());
	}

	public static String prefixString(Entity entity) {
		String selected = selectedCountry(entity);
		return selected == null ? "" : prefixString(selected);
	}

	public static String prefixString(String teamName) {
		Country country = COUNTRIES_BY_TEAM.get(teamName);
		if (country == null)
			return "";
		return country.flagChar + " " + SEPARATOR + " ";
	}

	public static void applySyncedSelection(Entity entity, List<String> countries) {
		if (entity == null)
			return;
		clearCountry(entity);
		if (countries == null)
			return;
		for (String teamName : countries) {
			if (isKnownCountry(teamName))
				entity.addTag(FLAG_TAG_PREFIX + teamName);
		}
	}

	public static String legacyCountryFromTeamName(String teamName) {
		if (teamName == null)
			return null;
		return isKnownCountry(teamName) ? teamName : null;
	}

	private static void clearCountry(Entity entity) {
		for (Country country : COUNTRIES)
			entity.removeTag(FLAG_TAG_PREFIX + country.teamName);
	}

	public static class Country {
		public final String teamName;
		public final String englishName;
		public final String flagChar;

		private Country(String teamName, String englishName, String flagChar) {
			this.teamName = teamName;
			this.englishName = englishName;
			this.flagChar = flagChar;
		}
	}
}
