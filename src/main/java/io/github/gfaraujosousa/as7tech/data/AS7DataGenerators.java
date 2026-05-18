package io.github.gfaraujosousa.as7tech.data;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import java.util.Set;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class AS7DataGenerators {
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();

        generator.addProvider(event.includeClient(), new AS7BlockStateProvider(output, event.getExistingFileHelper()));
        generator.addProvider(event.includeClient(), new AS7ItemModelProvider(output, event.getExistingFileHelper()));
        generator.addProvider(event.includeClient(), new AS7LanguageProvider(output));

        AS7BlockTagProvider blockTags = new AS7BlockTagProvider(output, event.getLookupProvider(), event.getExistingFileHelper());
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new AS7ItemTagProvider(output, event.getLookupProvider(), blockTags.contentsGetter(), event.getExistingFileHelper()));
        generator.addProvider(event.includeServer(), new AS7RecipeProvider(output, event.getLookupProvider()));
        generator.addProvider(event.includeServer(), AS7LootTableProvider.create(output, event.getLookupProvider()));

        RegistrySetBuilder worldgenBuilder = AS7WorldgenProvider.createRegistrySetBuilder();
        generator.addProvider(event.includeServer(), new DatapackBuiltinEntriesProvider(output, event.getLookupProvider(), worldgenBuilder, Set.of(AS7Tech.MOD_ID)));
    }

    private AS7DataGenerators() {
    }
}
