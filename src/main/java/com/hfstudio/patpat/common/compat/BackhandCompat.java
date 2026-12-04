package com.hfstudio.patpat.common.compat;

import net.minecraft.entity.player.EntityPlayer;

import cpw.mods.fml.common.Optional;
import xonin.backhand.api.core.BackhandUtils;

public final class BackhandCompat {

    private BackhandCompat() {}

    @Optional.Method(modid = "backhand")
    public static boolean isUsingOffhand(EntityPlayer player) {
        return BackhandUtils.isUsingOffhand(player);
    }
}
