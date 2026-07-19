package io.github.andriyko69.chickenlayingrework.variant.entity.chicken;

import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

public enum Variant implements StringRepresentable {
    DEFAULT(0, "default"), READY(1, "ready");
    private static final IntFunction<Variant> BY_ID = ByIdMap.continuous(Variant::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    private final int id;
    private final String name;

    Variant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    public static Variant byId(int id) {
        return BY_ID.apply(id);
    }

    public @NotNull String getSerializedName() {
        return this.name;
    }
}
