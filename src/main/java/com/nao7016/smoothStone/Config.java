package com.nao7016.smoothStone;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public class Config {

    public static void syncConfig(File configFile) {
        Configuration config = new Configuration(configFile);

        if (config.hasChanged()) {
            config.save();
        }
    }
}
