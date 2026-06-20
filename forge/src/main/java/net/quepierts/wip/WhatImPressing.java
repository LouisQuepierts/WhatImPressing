package net.quepierts.wip;

import net.minecraftforge.fml.common.Mod;

@Mod(Constants.MODID)
public class WhatImPressing {

    public WhatImPressing() {
        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.

        // Use Forge to bootstrap the Common mod.
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();
    }
}
