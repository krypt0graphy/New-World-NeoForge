package com.kryptography.newworld.integration;

import net.neoforged.fml.ModList;

import java.util.Locale;

public enum Mods {
	BIOLITH,
	FARMERSDELIGHT,
	NOMANSLAND,
	BLOCKBOX,
	WOODWORKS,
	BOATLOAD,
	VANILLABACKPORT;
	private final String id;

	Mods() {
		id = name().toLowerCase(Locale.ROOT);
	}

	public boolean isLoaded() {
		return ModList.get().isLoaded(id);
	}
}
