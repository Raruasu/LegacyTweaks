package org.polyfrost.legacytweaks.config;

import org.polyfrost.legacytweaks.LegacyTweaks;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class LegacyTweaksConfig extends Config {
    public LegacyTweaksConfig() {
        super(LegacyTweaks.ID + ".json", LegacyTweaks.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    //#if MC == 1.8.9
    @Switch(
            title = "legacytweaks.config.left-hand-in-first-person",
            description = "legacytweaks.config.left-hand-in-first-person.description"
    )
    public boolean leftHandInFirstPerson = false;
    //#endif

    @Switch(
            title = "legacytweaks.config.natural-capes",
            description = "legacytweaks.config.natural-capes.description"
    )
    public boolean naturalCapes = false;

    @Switch(
            title = "legacytweaks.config.clean-projectiles",
            description = "legacytweaks.config.clean-projectiles.description"
    )
    public boolean cleanProjectiles;

    @Slider(
            title = "legacytweaks.config.distortion-effect",
            description = "legacytweaks.config.distortion-effect.description",
            min = 0, max = 100
    )
    public int distortionEffect = 100;
}
