package com.tldhz.ccamaxfluxoverride;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod("ccamaxfluxoverride")
public class CCAMaxFluxOverride {
    public CCAMaxFluxOverride(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}