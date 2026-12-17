package net.ramos.tamalmod.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static net.ramos.tamalmod.TamalMod.MOD_ID;

public final class ModEntities {
	public static final EntityType<ZipacnaEntity> ZIPACNA = Registry.register(
			Registries.ENTITY_TYPE,
			Identifier.of(MOD_ID, "zipacna"),
			EntityType.Builder.create(ZipacnaEntity::new, SpawnGroup.MONSTER)
					.dimensions(6.0f, 5.0f)
					.build(MOD_ID + ":zipacna")
	);

	public static void register() {
		FabricDefaultAttributeRegistry.register(ZIPACNA, ZipacnaEntity.createAttributes());
	}

	private ModEntities() {
	}
}
