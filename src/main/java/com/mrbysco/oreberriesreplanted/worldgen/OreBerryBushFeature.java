package com.mrbysco.oreberriesreplanted.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.mrbysco.oreberriesreplanted.block.OreBerryBushBlock;
import com.mrbysco.oreberriesreplanted.registry.OreBerryRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

public record OreBerryBushFeature(RuleTest target, BlockState state, int chance) implements Feature {
	public static final MapCodec<OreBerryBushFeature> CODEC = RecordCodecBuilder.mapCodec((bushFeature) ->
			bushFeature.group(
					RuleTest.CODEC.fieldOf("target").forGetter((feature) -> feature.target),
					BlockState.CODEC.fieldOf("state").forGetter((feature) -> feature.state),
					Codec.INT.fieldOf("chance").forGetter((feature) -> feature.chance)
			).apply(bushFeature, OreBerryBushFeature::new));

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		int density = 1;
		if (this.state.getBlock() instanceof OreBerryBushBlock block) {
			density = block.getDensity();
		}

		for (int i = 0; i < density; i++) {
			BlockPos adequateLocation = findAdequateLocation(level, origin, chunkGenerator);
			if (adequateLocation != null) {
				int type = random.nextInt(this.chance);
				if (type == 11)
					generateMediumNode(level, random, adequateLocation);
				else if (type >= 5)
					generateSmallNode(level, random, adequateLocation);
				else
					generateTinyNode(level, random, adequateLocation);
			}
		}

		return true;
	}

	private BlockPos findAdequateLocation(LevelAccessor world, BlockPos blockPos, ChunkGenerator generator) {
		int searchRadius = 16;
		int currentCheck = 0;

		BlockPos pos = new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ());
		do {
			if (world.isEmptyBlock(pos) && !world.isEmptyBlock(pos.above()))
				return pos.above();
			pos = pos.above();
			currentCheck++;
		} while (currentCheck < searchRadius);

		currentCheck = 0;
		pos = new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ());
		do {
			if (world.isEmptyBlock(pos) && !world.isEmptyBlock(pos.below()))
				return pos.below();
			pos = pos.below();
			currentCheck++;
		} while (currentCheck < searchRadius);

		return null;
	}

	public void generateMediumNode(LevelAccessor world, RandomSource random, BlockPos pos) {
		for (int xPos = -1; xPos <= 1; xPos++)
			for (int yPos = -1; yPos <= 1; yPos++)
				for (int zPos = -1; zPos <= 1; zPos++)
					if (random.nextInt(4) == 0)
						generateBerryBlock(world, pos.offset(xPos, yPos, zPos), random);

		generateSmallNode(world, random, pos);
	}

	public void generateSmallNode(LevelAccessor world, RandomSource random, BlockPos pos) {
		generateBerryBlock(world, pos, random);
		if (random.nextBoolean())
			generateBerryBlock(world, pos.east(), random);
		if (random.nextBoolean())
			generateBerryBlock(world, pos.west(), random);
		if (random.nextBoolean())
			generateBerryBlock(world, pos.south(), random);
		if (random.nextBoolean())
			generateBerryBlock(world, pos.north(), random);
		if (random.nextInt(4) != 0)
			generateBerryBlock(world, pos.above(), random);
	}

	public void generateTinyNode(LevelAccessor world, RandomSource random, BlockPos pos) {
		generateBerryBlock(world, pos, random);
		if (random.nextInt(4) == 0)
			generateBerryBlock(world, pos.east(), random);
		if (random.nextInt(4) == 0)
			generateBerryBlock(world, pos.west(), random);
		if (random.nextInt(4) == 0)
			generateBerryBlock(world, pos.south(), random);
		if (random.nextInt(4) == 0)
			generateBerryBlock(world, pos.north(), random);
		if (random.nextInt(16) < 7)
			generateBerryBlock(world, pos.above(), random);
	}

	private void generateBerryBlock(LevelAccessor world, BlockPos pos, RandomSource random) {
		BlockState state = world.getBlockState(pos);
		if ((!world.isEmptyBlock(pos.above()) || !world.isEmptyBlock(pos.below())) && (isCaveAir(world, pos) || this.target.test(state, pos, random))) {
			world.setBlock(pos, this.state, 2);
		}
	}

	public boolean isCaveAir(LevelAccessor world, BlockPos pos) {
		return world.getBlockState(pos).getBlock() == Blocks.CAVE_AIR;
	}

	@Override
	public MapCodec<? extends Feature> codec() {
		return OreBerryRegistry.OREBERRY_FEATURE.get();
	}
}
