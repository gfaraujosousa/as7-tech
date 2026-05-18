package io.github.gfaraujosousa.as7tech.common.gas;

public record GasStack(String gasId, long amount) {
    public static final GasStack EMPTY = new GasStack("as7_tech:empty", 0);

    public boolean isEmpty() {
        return this.amount <= 0 || this == EMPTY;
    }
}
