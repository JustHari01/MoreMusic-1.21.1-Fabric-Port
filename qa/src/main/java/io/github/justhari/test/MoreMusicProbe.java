package io.github.justhari.test;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import net.minecraft.SharedConstants;
import net.minecraft.Bootstrap;
import net.minecraft.sound.MusicType;
import net.minecraft.sound.MusicSound;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.BuiltinRegistries;
import com.mojang.serialization.JsonOps;
import com.google.gson.JsonParser;

public final class MoreMusicProbe implements PreLaunchEntrypoint {
    public void onPreLaunch() {
        try {
            Class<?> entry = Class.forName("dev.arthomnix.moremusic.MoreMusicPreLaunchEntryPoint");
            if (entry.getField("config").get(null) == null)
                ((PreLaunchEntrypoint) entry.getConstructor().newInstance()).onPreLaunch();
            Object config = entry.getField("config").get(null);
            set(config, "menuDelays", 11, 12);
            set(config, "creativeGameplayDelays", 21, 22);
            set(config, "endGameplayDelays", 31, 32);
            set(config, "normalGameplayDelays", 41, 42);
            SharedConstants.createGameVersion();
            Bootstrap.initialize();
            check("menu", MusicType.MENU, 11, 12);
            check("creative", MusicType.CREATIVE, 21, 22);
            check("end", MusicType.END, 31, 32);
            check("game", MusicType.GAME, 41, 42);
            check("underwater", MusicType.UNDERWATER, 41, 42);
            check("credits", MusicType.CREDITS, 0, 0);
            check("dragon", MusicType.DRAGON, 0, 0);
            var ops = RegistryOps.of(JsonOps.INSTANCE, BuiltinRegistries.createWrapperLookup());
            var decoded = MusicSound.CODEC.parse(ops, JsonParser.parseString(
                    "{\"sound\":\"minecraft:music.game\",\"min_delay\":100,\"max_delay\":200,\"replace_current_music\":false}"
            )).getOrThrow();
            check("datapack", decoded, 41, 42);
            System.out.println("MOREMUSIC_PROBE_PASS");
            System.exit(0);
        } catch (Throwable e) {
            e.printStackTrace();
            System.exit(2);
        }
    }
    private static void set(Object config, String field, int min, int max) throws Exception {
        Object delays = config.getClass().getField(field).get(config);
        delays.getClass().getField("minDelay").setInt(delays, min);
        delays.getClass().getField("maxDelay").setInt(delays, max);
    }
    private static void check(String name, MusicSound sound, int min, int max) {
        if (sound.getMinDelay() != min || sound.getMaxDelay() != max)
            throw new AssertionError(name + " " + sound.getMinDelay() + " " + sound.getMaxDelay());
    }
}
