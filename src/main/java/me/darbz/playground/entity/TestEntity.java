package me.darbz.playground.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class TestEntity extends Entity {



    public TestEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }


    public static final EntityDataAccessor<Integer> MY_DATA =
            SynchedEntityData.defineId(TestEntity.class, EntityDataSerializers.INT);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(MY_DATA, 0);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource damageSource, float amount) {
        return false;
    }
    int data = 0;

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.data = input.getIntOr("my_data", 0);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putInt("my_data", this.data);
    }

    @Override
    public void tick() {
        super.tick();

        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        for (LivingEntity entity : serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                this.getBoundingBox().inflate(0.25)
        )) {
            entity.push(0.0, 2.0, 0.0);
            this.remove(RemovalReason.DISCARDED);
            serverLevel.explode(
                    entity,
                    entity.getX(),
                    entity.getY(),
                    entity.getZ(),
                    14.0f,
                    true,
                    Level.ExplosionInteraction.TNT
            );
        }
    }
}
