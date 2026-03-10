package com.nao7016.smoothStone;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

@Deprecated
public class Config {
    public static boolean easyRecipe;

    public static void syncConfig(File configFile) {
        Configuration config = new Configuration(configFile);

        easyRecipe = config.getBoolean("easyRecipe", Configuration.CATEGORY_GENERAL, false, "Easy recipe.");


        if (config.hasChanged()) {
            config.save();
        }
    }
}
