package com.tldhz.ccamaxfluxoverride.mixin;

import com.mrh0.createaddition.energy.network.EnergyNetwork;
import com.tldhz.ccamaxfluxoverride.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EnergyNetwork.class)
public class EnergyNetworkMixin {

    /**
     * @author TLDHZ
     * @reason 完全由自定义配置决定网络最大内部缓冲，绕过原版动态公式与默认配置上限。
     */
    @Overwrite
    public int getMaxBuff() {
        return Config.NETWORK_BUFFER.get();
    }
}