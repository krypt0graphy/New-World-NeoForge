package com.kryptography.newworld.core.registry;

import com.kryptography.newworld.core.NewWorld;
import com.teamabnormals.blueprint.core.util.registry.SoundSubRegistryHelper;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.neoforged.neoforge.registries.DeferredHolder;

public class NWSoundEvents {
	public static final SoundSubRegistryHelper SOUNDS = NewWorld.REGISTRY_HELPER.getSoundSubHelper();

	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_BREAK = SOUNDS.createSoundEvent("block.loam.break");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_FALL = SOUNDS.createSoundEvent("block.loam.fall");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_HIT = SOUNDS.createSoundEvent("block.loam.hit");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_PLACE = SOUNDS.createSoundEvent("block.loam.place");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_STEP = SOUNDS.createSoundEvent("block.loam.step");

	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_BRICKS_BREAK = SOUNDS.createSoundEvent("block.loam_bricks.break");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_BRICKS_FALL = SOUNDS.createSoundEvent("block.loam_bricks.fall");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_BRICKS_HIT = SOUNDS.createSoundEvent("block.loam_bricks.hit");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_BRICKS_PLACE = SOUNDS.createSoundEvent("block.loam_bricks.place");
	public static final DeferredHolder<SoundEvent, SoundEvent> LOAM_BRICKS_STEP = SOUNDS.createSoundEvent("block.loam_bricks.step");

	public static class NWSoundTypes {
		public static final DeferredSoundType LOAM = new DeferredSoundType(1.0F, 1.0F, LOAM_BREAK, LOAM_STEP, LOAM_PLACE, LOAM_HIT, LOAM_FALL);
		public static final DeferredSoundType LOAM_BRICKS = new DeferredSoundType(1.0F, 1.0F, LOAM_BRICKS_BREAK, LOAM_BRICKS_STEP, LOAM_BRICKS_PLACE, LOAM_BRICKS_HIT, LOAM_BRICKS_FALL);
	}
}
