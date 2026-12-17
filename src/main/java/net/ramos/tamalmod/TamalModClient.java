package net.ramos.tamalmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.ramos.tamalmod.client.ZipacnaRenderer;
import net.ramos.tamalmod.entity.ModEntities;

public class TamalModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.ZIPACNA, ZipacnaRenderer::new);
    }
}
