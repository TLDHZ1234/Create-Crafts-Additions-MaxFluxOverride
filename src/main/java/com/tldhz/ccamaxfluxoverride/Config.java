package com.tldhz.ccamaxfluxoverride;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue WIRE_MAX_TRANSFER = BUILDER
            .comment("Max FE/t transfer rate for Create Crafts & Additions wire types.")
            .defineInRange("wireMaxTransfer", 1_000_000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec SPEC = BUILDER.build();
}