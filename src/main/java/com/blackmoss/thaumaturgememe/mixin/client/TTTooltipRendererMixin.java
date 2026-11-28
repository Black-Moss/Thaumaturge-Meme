package com.blackmoss.thaumaturgememe.mixin.client;

import com.leclowndu93150.thaumaturge.client.screen.tooltip.TTTooltipRenderer;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Mixin(TTTooltipRenderer.class)
public class TTTooltipRendererMixin {
    @ModifyVariable(
            method = "render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;Ljava/util/List;II)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private static List<Component> thaumaturgememe$addResearchSubtitle(List<Component> lines) {
        if (lines == null || lines.isEmpty()) {
            return lines;
        }

        Optional<String> nameKey = thaumaturgememe$findNameKey(lines.getFirst());
        if (nameKey.isEmpty()) {
            return lines;
        }

        String subtitleKey = nameKey.get() + ".meme";
        Language language = Language.getInstance();
        if (!language.has(subtitleKey)) {
            return lines;
        }

        List<Component> withSubtitle = new ArrayList<>(lines);
        withSubtitle.add(1, Component.translatable(subtitleKey));
        return withSubtitle;
    }

    @Unique
    private static Optional<String> thaumaturgememe$findNameKey(Component component) {
        if (component == null) {
            return Optional.empty();
        }

        if (component.getContents() instanceof TranslatableContents translatable) {
            String key = translatable.getKey();
            Language language = Language.getInstance();
            if (language.has(key + ".meme")) {
                return Optional.of(key);
            }
            if (key.endsWith(".title")) {
                String base = key.substring(0, key.length() - ".title".length());
                if (language.has(base + ".meme")) {
                    return Optional.of(base);
                }
            }

        }

        List<Component> siblings = component.getSiblings();

        for (Component sibling : siblings) {
            Optional<String> key = thaumaturgememe$findNameKey(sibling);
            if (key.isPresent()) {
                return key;
            }
        }

        return Optional.empty();
    }
}
