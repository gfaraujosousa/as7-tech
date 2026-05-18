package io.github.gfaraujosousa.as7tech.common.energy;

import net.neoforged.neoforge.energy.EnergyStorage;

public class EnergyStorageComponent extends EnergyStorage {
    private final Runnable changeListener;

    public EnergyStorageComponent(int capacity, int maxReceive, int maxExtract, Runnable changeListener) {
        super(capacity, maxReceive, maxExtract);
        this.changeListener = changeListener;
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        int receivedEnergy = super.receiveEnergy(toReceive, simulate);
        if (receivedEnergy > 0 && !simulate) {
            this.changeListener.run();
        }
        return receivedEnergy;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        int extractedEnergy = super.extractEnergy(toExtract, simulate);
        if (extractedEnergy > 0 && !simulate) {
            this.changeListener.run();
        }
        return extractedEnergy;
    }

    public int addEnergy(int energyToAdd, boolean simulate) {
        int acceptedEnergy = Math.min(this.capacity - this.energy, Math.max(0, energyToAdd));
        if (acceptedEnergy > 0 && !simulate) {
            this.energy += acceptedEnergy;
            this.changeListener.run();
        }
        return acceptedEnergy;
    }

    public void setEnergyStored(int energyStored) {
        int clampedEnergy = Math.max(0, Math.min(this.capacity, energyStored));
        if (this.energy != clampedEnergy) {
            this.energy = clampedEnergy;
            this.changeListener.run();
        }
    }
}
