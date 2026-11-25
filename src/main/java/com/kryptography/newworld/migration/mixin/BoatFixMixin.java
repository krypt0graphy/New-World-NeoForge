package com.kryptography.newworld.migration.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(EntityType.class)
abstract class BoatFixMixin {
	// TODO Nuke me next update twin. im a temp fix twin.
	@Inject(method = "create(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/world/level/Level;)Ljava/util/Optional;", at = @At("HEAD"))
	private static void newworld$migrateFirBoat(CompoundTag tag, Level level, CallbackInfoReturnable<Optional<Entity>> callback) {
		switch (tag.getString("id")) {
			case "newworld:fir_boat" -> tag.putString("id", "blueprint:boat");
			case "newworld:fir_chest_boat" -> tag.putString("id", "blueprint:chest_boat");
			default -> {
				return;
			}
		}
		tag.putString("Type", "newworld:fir");
	}
}
