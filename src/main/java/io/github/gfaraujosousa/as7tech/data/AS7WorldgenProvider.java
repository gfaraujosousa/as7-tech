package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.registry.AS7Blocks;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class AS7WorldgenProvider {
    private static final int DEFAULT_OSMIUM_VEIN_SIZE = 8;
    private static final int DEFAULT_OSMIUM_VEINS_PER_CHUNK = 8;
    private static final int DEFAULT_OSMIUM_MIN_HEIGHT = -32;
    private static final int DEFAULT_OSMIUM_MAX_HEIGHT = 72;

    public static final ResourceKey<ConfiguredFeature<?, ?>> OSMIUM_ORE_CONFIGURED = ResourceKey.create(Registries.CONFIGURED_FEATURE, AS7Tech.id("osmium_ore"));
    public static final ResourceKey<PlacedFeature> OSMIUM_ORE_PLACED = ResourceKey.create(Registries.PLACED_FEATURE, AS7Tech.id("osmium_ore"));
    public static final ResourceKey<BiomeModifier> ADD_OSMIUM_ORE = ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, AS7Tech.id("add_osmium_ore"));

    public static RegistrySetBuilder createRegistrySetBuilder() {
        return new RegistrySetBuilder()
                .add(Registries.CONFIGURED_FEATURE, AS7WorldgenProvider::bootstrapConfiguredFeatures)
                .add(Registries.PLACED_FEATURE, AS7WorldgenProvider::bootstrapPlacedFeatures)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, AS7WorldgenProvider::bootstrapBiomeModifiers);
    }

    private static void bootstrapConfiguredFeatures(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        List<OreConfiguration.TargetBlockState> targets = List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), AS7Blocks.OSMIUM_ORE.get().defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), AS7Blocks.DEEPSLATE_OSMIUM_ORE.get().defaultBlockState()));
        context.register(OSMIUM_ORE_CONFIGURED, new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(targets, DEFAULT_OSMIUM_VEIN_SIZE)));
    }

    private static void bootstrapPlacedFeatures(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        Holder<ConfiguredFeature<?, ?>> osmiumOre = configuredFeatures.getOrThrow(OSMIUM_ORE_CONFIGURED);
        List<PlacementModifier> placement = List.of(
                CountPlacement.of(DEFAULT_OSMIUM_VEINS_PER_CHUNK),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.absolute(DEFAULT_OSMIUM_MIN_HEIGHT),
                        VerticalAnchor.absolute(DEFAULT_OSMIUM_MAX_HEIGHT)),
                BiomeFilter.biome());
        context.register(OSMIUM_ORE_PLACED, new PlacedFeature(osmiumOre, placement));
    }

    private static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        context.register(ADD_OSMIUM_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(OSMIUM_ORE_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_ORES));
    }

    private AS7WorldgenProvider() {
    }
}
