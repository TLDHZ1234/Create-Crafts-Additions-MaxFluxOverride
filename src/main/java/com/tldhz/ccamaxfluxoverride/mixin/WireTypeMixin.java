package com.tldhz.ccamaxfluxoverride.mixin;

import com.mrh0.createaddition.energy.WireType;
import com.tldhz.ccamaxfluxoverride.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(WireType.class)
public class WireTypeMixin {

    /**
     * @author TLDHZ
     * @reason 用配置值覆盖线缆材质的固定传输速率
     */
    @Overwrite
    public int transfer() {
        return Config.WIRE_MAX_TRANSFER.get();
    }
}