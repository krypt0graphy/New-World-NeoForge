package com.kryptography.newworld.migration;

import com.kryptography.newworld.core.NewWorld;
import com.kryptography.newworld.core.registry.NWBlocks;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.ChunkDataEvent;

@EventBusSubscriber(modid = NewWorld.MOD_ID)
public class SignFixEvent {
	// TODO Nuke me next update twin. im a temp fix twin.
	@SubscribeEvent
	public static void onChunkDataLoad(ChunkDataEvent.Load event) {
		ChunkAccess chunk = event.getChunk();
		ListTag blockEntities = event.getData().getList("block_entities", Tag.TAG_COMPOUND);
		for (int i = 0; i < blockEntities.size(); i++) {
			CompoundTag tag = blockEntities.getCompound(i);
			switch (tag.getString("id")) {
				case "minecraft:sign" -> {
					BlockState state = chunk.getBlockState(BlockEntity.getPosFromTag(tag));
					if (state.is(NWBlocks.FIR_SIGNS.getFirst().get()) || state.is(NWBlocks.FIR_SIGNS.getSecond().get())) {
						tag.putString("id", "blueprint:sign");
						chunk.setUnsaved(true);
					}
				}
				case "minecraft:hanging_sign" -> {
					BlockState state = chunk.getBlockState(BlockEntity.getPosFromTag(tag));
					if (state.is(NWBlocks.FIR_HANGING_SIGNS.getFirst().get()) || state.is(NWBlocks.FIR_HANGING_SIGNS.getSecond().get())) {
						tag.putString("id", "blueprint:hanging_sign");
						chunk.setUnsaved(true);
					}
				}
			}
		}
	}
}
