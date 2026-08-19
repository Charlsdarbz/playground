package me.darbz.playground.entity;

import me.darbz.playground.Playground;
import me.darbz.playground.client.entity.TestEntityRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(Playground.MODID);

    public static final Supplier<EntityType<TestEntity>> TEST_ENTITY =
            ENTITY_TYPES.register("test_entity", () ->
                    EntityType.Builder.<TestEntity>of(TestEntity::new, MobCategory.CREATURE)
                            .sized(0.75f, 0.75f)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(Playground.MODID, "test_entity")
                            ))
            );


    public static final Supplier<EntityType<GrenadeProjectileEntity>> GRENADE_ENTITY =
            ENTITY_TYPES.register("grenade_entity", () ->
                    EntityType.Builder.<GrenadeProjectileEntity>of(GrenadeProjectileEntity::new, MobCategory.MISC)
                            .sized(0.75f, 0.75f)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(Playground.MODID, "grenade_entity")
                            ))
            );

    public static final Supplier<EntityType<ThrownRubySword>> THROWN_RUBY_SWORD =
            ENTITY_TYPES.register("thrown_ruby_sword", () ->
                    EntityType.Builder.<ThrownRubySword>of(ThrownRubySword::new, MobCategory.MISC)
                            .noLootTable()
                            .sized(0.5f, 0.5f)
                            .eyeHeight(0.13f)
                            .clientTrackingRange(4)
                            .updateInterval(20)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(Playground.MODID, "thrown_ruby_sword")
                            ))
            );

    public static final Supplier<EntityType<ThrownRubyAxe>> THROWN_RUBY_AXE =
            ENTITY_TYPES.register("thrown_ruby_axe", () ->
                    EntityType.Builder.<ThrownRubyAxe>of(ThrownRubyAxe::new, MobCategory.MISC)
                            .noLootTable()
                            .sized(0.5f, 0.5f)
                            .eyeHeight(0.13f)
                            .clientTrackingRange(4)
                            .updateInterval(20)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    Identifier.fromNamespaceAndPath(Playground.MODID, "thrown_ruby_axe")
                            ))
            );

    public static void init() {
        Playground.LOGGER.info("Registering entity types for " + Playground.MODID);
    }

}