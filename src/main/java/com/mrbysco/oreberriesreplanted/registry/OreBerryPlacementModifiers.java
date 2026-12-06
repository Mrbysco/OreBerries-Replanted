package com.mrbysco.oreberriesreplanted.registry;

import com.mojang.serialization.MapCodec;
import com.mrbysco.oreberriesreplanted.Reference;
import com.mrbysco.oreberriesreplanted.worldgen.placement.ChanceRangePlacement;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class OreBerryPlacementModifiers {
	public static final DeferredRegister<MapCodec<? extends PlacementModifier>> PLACEMENT_MODIFIERS = DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, Reference.MOD_ID);

	public static final Supplier<MapCodec<? extends PlacementModifier>> CAVE_EDGE_RANGE =
			PLACEMENT_MODIFIERS.register("change_range", () -> ChanceRangePlacement.CODEC);
}
