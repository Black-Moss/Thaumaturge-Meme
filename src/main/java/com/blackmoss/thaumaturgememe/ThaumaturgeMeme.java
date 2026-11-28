package com.blackmoss.thaumaturgememe;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@EventBusSubscriber(modid = ThaumaturgeMeme.MODID)
@Mod(ThaumaturgeMeme.MODID)
public class ThaumaturgeMeme {
    public static final String MODID = "thaumaturgememe";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ThaumaturgeMeme(IEventBus modEventBus, ModContainer modContainer) {
    }

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
