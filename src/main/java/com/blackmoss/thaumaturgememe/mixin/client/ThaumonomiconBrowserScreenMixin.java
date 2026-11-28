package com.blackmoss.thaumaturgememe.mixin.client;

import com.leclowndu93150.thaumaturge.client.screen.research.ThaumonomiconBrowserScreen;
import com.leclowndu93150.thaumaturge.client.screen.tooltip.TooltipLine;
import com.leclowndu93150.thaumaturge.client.screen.tooltip.TooltipLineScale;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Mixin(ThaumonomiconBrowserScreen.class)
public class ThaumonomiconBrowserScreenMixin {
    @Unique
    private static Optional<String> thaumaturgememe$findNameKey(Component component) {
        if (component == null) {
            return Optional.empty();
        }

        if (component.getContents() instanceof TranslatableContents translatable) {
            String key = translatable.getKey();
            Language language = Language.getInstance();
            if (language.has(key + ".text")) {
                return Optional.of(key);
            }
            if (key.endsWith(".title")) {
                String base = key.substring(0, key.length() - ".title".length());
                if (language.has(base + ".text")) {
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

    @Inject(
            method = "tooltipLines(Lcom/leclowndu93150/thaumaturge/client/screen/research/BrowserModel$EntryNode;)Ljava/util/List;",
            at = @At("RETURN")
    )
    private void addResearchSubtitle(CallbackInfoReturnable<List<TooltipLine>> cir) {
        Objects.requireNonNull(cir, "cir");

        List<TooltipLine> lines = cir.getReturnValue();
        if (lines == null || lines.isEmpty()) {
            return;
        }

        TooltipLine title = lines.getFirst();
        if (title == null) {
            return;
        }

        Optional<String> nameKey = thaumaturgememe$findNameKey(title.text());
        if (nameKey.isEmpty()) {
            return;
        }

        String subtitleKey = nameKey.get() + ".text";
        Language language = Language.getInstance();
        if (!language.has(subtitleKey)) {
            return;
        }

        lines.add(1, new TooltipLine(Component.translatable(subtitleKey), TooltipLineScale.NORMAL));
    }
}
