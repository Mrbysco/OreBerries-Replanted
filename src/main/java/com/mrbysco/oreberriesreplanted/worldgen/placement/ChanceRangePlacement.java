package com.mrbysco.oreberriesreplanted.worldgen.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mrbysco.oreberriesreplanted.registry.OreBerryPlacementModifiers;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.function.Consumer;

public record ChanceRangePlacement(int bottomOffset, int topOffset, int maximum,
                                   int rarity) implements PlacementModifier {
	public static final MapCodec<ChanceRangePlacement> CODEC = RecordCodecBuilder.mapCodec((builder) ->
			builder.group(
					Codec.INT.fieldOf("bottom_offset").orElse(0).forGetter((config) -> config.bottomOffset),
					Codec.INT.fieldOf("top_offset").orElse(0).forGetter((config) -> config.topOffset),
					Codec.INT.fieldOf("maximum").orElse(0).forGetter((config) -> config.maximum),
					Codec.INT.fieldOf("rarity").orElse(0).forGetter((config) -> config.rarity)
			).apply(builder, ChanceRangePlacement::new));

	@Override
	public void modify(PlacementContext placementContext, RandomSource randomSource, BlockPos blockPos, Consumer<BlockPos> consumer) {
		if (randomSource.nextInt(rarity) == 0) {
			int i = blockPos.getX();
			int j = blockPos.getZ();
			int k = randomSource.nextInt(maximum - topOffset) + bottomOffset;
			consumer.accept(new BlockPos(i, k, j));
		}
	}

	@Override
	public MapCodec<? extends PlacementModifier> codec() {
		return OreBerryPlacementModifiers.CAVE_EDGE_RANGE.get();
	}
}
