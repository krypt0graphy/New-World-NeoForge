package com.kryptography.newworld.integration;

import com.kryptography.newworld.core.NewWorld;
import com.kryptography.newworld.core.other.NWEnums;
import com.kryptography.newworld.core.registry.NWItems;
import com.teamabnormals.boatload.common.item.FurnaceBoatItem;
import com.teamabnormals.boatload.common.item.LargeBoatItem;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import com.teamabnormals.boatload.core.data.server.BoatloadRecipeProvider;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class BLIntegration {
	public static final BoatloadBoatType FIR = BoatloadBoatType.register(BoatloadBoatType.create(
		NewWorld.id("fir"),
		NWEnums.FIR_BOAT_TYPE.getValue(),
		() -> NWItems.FIR_BOAT.getFirst().get(),
		() -> NWItems.FIR_BOAT.getSecond().get(),
		() -> NWItems.FIR_FURNACE_BOAT.get(),
		() -> NWItems.LARGE_FIR_BOAT.get()
	));

	public static final Supplier<Item> FIR_FURNACE_BOAT = () -> new FurnaceBoatItem(FIR);
	public static final Supplier<Item> LARGE_FIR_BOAT = () -> new LargeBoatItem(FIR);

	public static void blRecipes(RecipeOutput output) {
		BoatloadRecipeProvider.boatRecipes(output, FIR);
	}
}