package com.kryptography.newworld.integration;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.kryptography.newworld.core.registry.NWBlocks;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

import java.util.function.Supplier;

public class VBIntegration {
	public static final Supplier<Block> FIR_SHELF = () -> new ShelfBlock(NWBlocks.NWProperties.FIR.shelf());

	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntities.SHELF.get(), NWBlocks.FIR_SHELF.get());
	}
}
