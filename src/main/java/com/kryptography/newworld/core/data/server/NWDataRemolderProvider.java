package com.kryptography.newworld.core.data.server;

import com.kryptography.newworld.core.NewWorld;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.PackOutput.Target;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;

import java.util.concurrent.CompletableFuture;

import static com.kryptography.newworld.core.registry.NWItems.*;
import static com.teamabnormals.blueprint.common.remolder.util.LootRemolders.addEntry;
import static com.teamabnormals.blueprint.common.remolder.util.LootRemolders.addPool;

public class NWDataRemolderProvider extends RemolderProvider {

	public NWDataRemolderProvider(PackOutput output, CompletableFuture<Provider> provider) {
		super(NewWorld.MOD_ID, Target.DATA_PACK, output, provider);
	}

	@Override
	protected void registerEntries(Provider provider) {
		this.registerLootRemolders(provider);
	}

	public void registerLootRemolders(Provider provider) {
		this.lootRemolder(BuiltInLootTables.ANCIENT_CITY).remolder(
			addPool(pool("mattock_crafting_template_head").when(LootItemRandomChanceCondition.randomChance(0.15F)).add(LootItem.lootTableItem(MATTOCK_CRAFTING_TEMPLATE_HEAD.get())).build()),
			addEntry(0, entry(TOMBSTONE.get(), 1)));

		this.lootRemolder(BuiltInLootTables.STRONGHOLD_CORRIDOR).remolder(
			addPool(pool("mattock_crafting_template_head").when(LootItemRandomChanceCondition.randomChance(0.15F)).add(LootItem.lootTableItem(MATTOCK_CRAFTING_TEMPLATE_HEAD.get())).build()));

		this.lootRemolder(BuiltInLootTables.DESERT_PYRAMID).remolder(
			addPool(pool("mattock_crafting_template_shaft").when(LootItemRandomChanceCondition.randomChance(0.15F)).add(LootItem.lootTableItem(MATTOCK_CRAFTING_TEMPLATE_SHAFT.get())).build()));

		this.lootRemolder(BuiltInLootTables.WOODLAND_MANSION).remolder(
			addPool(pool("illager_tome").when(LootItemRandomChanceCondition.randomChance(0.85F)).add(LootItem.lootTableItem(OMINOUS_TOME.get())).build()));

		this.lootRemolder(BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE).remolder(
			addEntry(0, entry(MATTOCK_CRAFTING_TEMPLATE_SHAFT.get(), 1)));

		this.lootRemolder(BuiltInLootTables.DESERT_PYRAMID_ARCHAEOLOGY).remolder(
			addEntry(0, entry(MATTOCK_CRAFTING_TEMPLATE_SHAFT.get(), 1)));
	}

	private Entry lootRemolder(ResourceKey<LootTable> table) {
		return this.entry("loot/" + table.location().getPath()).path(table.location().withPrefix("loot_table/").toString());
	}

	private static LootPool.Builder pool(String name) {
		return LootPool.lootPool().name(NewWorld.MOD_ID + ":" + name);
	}

	private static LootPoolEntryContainer entry(ItemLike item, int weight) {
		return LootItem.lootTableItem(item).setWeight(weight).build();
	}
}
