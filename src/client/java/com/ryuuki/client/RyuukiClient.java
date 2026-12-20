package com.ryuuki.client;

import net.fabricmc.api.ClientModInitializer;

public class RyuukiClient implements ClientModInitializer {

    public static final String NAME = "RyuukiClient";
    public static final String VERSION = "1.0.0";
    public static boolean panicMode = false;
    public static int guiScale = 2;
    public static int guiOpacity = 90;
    public static int accentColor = 0xFF3B82F6;

    @Override
    public void onInitializeClient() {
        System.out.println("[" + NAME + "] Client loaded v" + VERSION);
        System.out.println("[" + NAME + "] UI Clean - GUI Scale: " + guiScale);
    }

    public static void activatePanic() {
        panicMode = true;
        System.out.println("[" + NAME + "] PANIC MODE AKTIF - Relog untuk balik normal");
    }

    public static boolean isPanic() {
        return panicMode;
    }
}
