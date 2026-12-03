package com.example.chunkoreglow.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("chunkoreglow.json").toFile();

    public static class Data {
        public boolean glowEnabled = true;
        public boolean soundEnabled = true;
    }

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                Data data = GSON.fromJson(reader, Data.class);
                if (data != null) {
                    ChunkOreGlowClient.glowEnabled = data.glowEnabled;
                    ChunkOreGlowClient.soundEnabled = data.soundEnabled;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void save() {
        Data data = new Data();
        data.glowEnabled = ChunkOreGlowClient.glowEnabled;
        data.soundEnabled = ChunkOreGlowClient.soundEnabled;

        try {
            CONFIG_FILE.getParentFile().mkdirs();
            try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
                GSON.toJson(data, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
