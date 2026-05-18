package io.github.gfaraujosousa.as7tech.registry;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public final class AS7Capabilities {
    public static void register(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AS7BlockEntities.BASIC_ENERGY_CELL.get(), (blockEntity, side) -> blockEntity.getEnergyStorage(side));
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AS7BlockEntities.BASIC_GENERATOR.get(), (blockEntity, side) -> blockEntity.getEnergyStorage(side));
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AS7BlockEntities.CRUSHER.get(), (blockEntity, side) -> blockEntity.getEnergyStorage(side));
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AS7BlockEntities.ELECTRIC_FURNACE.get(), (blockEntity, side) -> blockEntity.getEnergyStorage(side));
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AS7BlockEntities.ALLOY_SMELTER.get(), (blockEntity, side) -> blockEntity.getEnergyStorage(side));
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, AS7BlockEntities.BASIC_ENERGY_CABLE.get(), (blockEntity, side) -> blockEntity.getEnergyStorage(side));

        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AS7BlockEntities.BASIC_GENERATOR.get(), (blockEntity, side) -> blockEntity.getItemHandler(side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AS7BlockEntities.CRUSHER.get(), (blockEntity, side) -> blockEntity.getItemHandler(side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AS7BlockEntities.ELECTRIC_FURNACE.get(), (blockEntity, side) -> blockEntity.getItemHandler(side));
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AS7BlockEntities.ALLOY_SMELTER.get(), (blockEntity, side) -> blockEntity.getItemHandler(side));
    }

    private AS7Capabilities() {
    }
}
