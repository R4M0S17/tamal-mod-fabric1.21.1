package net.ramos.tamalmod.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;
import net.ramos.tamalmod.entity.ZipacnaEntity;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

import static net.ramos.tamalmod.TamalMod.MOD_ID;

public class ZipacnaRenderer extends GeoEntityRenderer<ZipacnaEntity> {
	public ZipacnaRenderer(EntityRendererFactory.Context context) {
		super(context, new DefaultedEntityGeoModel<>(Identifier.of(MOD_ID, "zipacna")));
		addRenderLayer(new AutoGlowingGeoLayer<>(this));
	}
}
