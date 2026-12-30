package com.tldhz.ccamaxfluxoverride;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue NETWORK_BUFFER = BUILDER
            .comment("Max FE/t for Create Crafts & Additions energy network internal buffer. Must be >= 1.")
            .defineInRange("networkBuffer", 1_000_000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue LARGE_CONNECTOR_MAX_INPUT = BUILDER
            .comment("Max input FE/t for large connectors.")
            .defineInRange("largeConnectorMaxInput", 1_000_000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue LARGE_CONNECTOR_MAX_OUTPUT = BUILDER
            .comment("Max output FE/t for large connectors.")
            .defineInRange("largeConnectorMaxOutput", 1_000_000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue SMALL_CONNECTOR_MAX_INPUT = BUILDER
            .comment("Max input FE/t for small connectors.")
            .defineInRange("smallConnectorMaxInput", 10_000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue SMALL_CONNECTOR_MAX_OUTPUT = BUILDER
            .comment("Max output FE/t for small connectors.")
            .defineInRange("smallConnectorMaxOutput", 10_000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec SPEC = BUILDER.build();
}