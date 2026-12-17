package net.ramos.tamalmod;

import net.fabricmc.api.ModInitializer;
import net.ramos.tamalmod.entity.ModEntities;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TamalMod implements ModInitializer {
	public static final String MOD_ID = "tamal-mod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEntities.register();
	}
}