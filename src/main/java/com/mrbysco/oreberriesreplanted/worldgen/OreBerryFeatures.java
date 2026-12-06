package com.mrbysco.oreberriesreplanted.worldgen;

import com.mrbysco.oreberriesreplanted.Reference;
import com.mrbysco.oreberriesreplanted.block.OreBerryBushBlock;
import com.mrbysco.oreberriesreplanted.registry.OreBerryRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

public class OreBerryFeatures {
	public static final ResourceKey<Feature> IRON_OREBERRY_BUSH_FEATURE = createKey("iron_oreberry_bush");
	public static final ResourceKey<Feature> GOLD_OREBERRY_BUSH_FEATURE = createKey("gold_oreberry_bush");
	public static final ResourceKey<Feature> COPPER_OREBERRY_BUSH_FEATURE = createKey("copper_oreberry_bush");
	public static final ResourceKey<Feature> TIN_OREBERRY_BUSH_FEATURE = createKey("tin_oreberry_bush");
	public static final ResourceKey<Feature> ALUMINUM_OREBERRY_BUSH_FEATURE = createKey("aluminum_oreberry_bush");
	public static final ResourceKey<Feature> LEAD_OREBERRY_BUSH_FEATURE = createKey("lead_oreberry_bush");
	public static final ResourceKey<Feature> NICKEL_OREBERRY_BUSH_FEATURE = createKey("nickel_oreberry_bush");
	public static final ResourceKey<Feature> URANIUM_OREBERRY_BUSH_FEATURE = createKey("uranium_oreberry_bush");
	public static final ResourceKey<Feature> OSMIUM_OREBERRY_BUSH_FEATURE = createKey("osmium_oreberry_bush");
	public static final ResourceKey<Feature> ZINC_OREBERRY_BUSH_FEATURE = createKey("zinc_oreberry_bush");
	public static final ResourceKey<Feature> SILVER_OREBERRY_BUSH_FEATURE = createKey("silver_oreberry_bush");
	public static final ResourceKey<Feature> ESSENCE_BERRY_BUSH_FEATURE = createKey("essence_berry_bush");

	public static ResourceKey<Feature> createKey(String path) {
		return ResourceKey.create(Registries.FEATURE, Reference.modLoc(path));
	}

	public static void bootstrap(BootstrapContext<Feature> context) {
		RuleTest ruletest = new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD);

		context.register(IRON_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.IRON_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 12));

		context.register(GOLD_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.GOLD_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 6));

		context.register(COPPER_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.COPPER_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 12));

		context.register(TIN_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.TIN_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 12));

		context.register(ALUMINUM_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.ALUMINUM_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 14));

		context.register(LEAD_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.LEAD_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 14));

		context.register(NICKEL_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.NICKEL_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 12));

		context.register(URANIUM_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.URANIUM_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 14));

		context.register(OSMIUM_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.OSMIUM_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 13));

		context.register(ZINC_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.ZINC_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 12));

		context.register(SILVER_OREBERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.SILVER_OREBERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 14));

		context.register(ESSENCE_BERRY_BUSH_FEATURE,
				new OreBerryBushFeature(ruletest, OreBerryRegistry.ESSENCE_BERRY_BUSH.get().defaultBlockState().setValue(OreBerryBushBlock.AGE, 3), 8));

	}
}
