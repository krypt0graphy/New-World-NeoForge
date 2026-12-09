package com.kryptography.newworld.core.other;

import com.kryptography.newworld.core.NewWorld;
import com.kryptography.newworld.core.registry.NWBlocks;
import com.kryptography.newworld.core.registry.NWItems;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.Supplier;

public class NWEnums {
	public static final EnumProxy<Boat.Type> FIR_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> NWBlocks.FIR_PLANKS.get(),
			NewWorld.MOD_ID + ":fir",
			(Supplier<Item>) () -> NWItems.FIR_BOAT.getFirst().get(),
			(Supplier<Item>) () -> NWItems.FIR_BOAT.getSecond().get(),
			(Supplier<Item>) () -> Items.STICK, false);
}
