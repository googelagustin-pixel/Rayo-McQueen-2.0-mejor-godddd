package com.example.rayomcqueen.entity;

import com.example.rayomcqueen.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Rayo McQueen: un vehículo montable que se maneja como un caballo ensillado
 * (W/A/S/D + mouse), pero bastante más rápido.
 */
public class RayoMcQueenEntity extends PathfinderMob implements PlayerRideableJumping {

    /**
     * Velocidad de movimiento. Referencia (atributo del caballo):
     *   caballo lento ~0.11, promedio ~0.225, mejor caballo posible ~0.3375.
     * Con 0.45 Rayo va al doble del caballo promedio y ~1.35x el mejor caballo.
     * Para tocar la velocidad, cambiá solo este número.
     */
    public static final double SPEED = 0.45D;

    /**
     * Fuerza del salto (velocidad vertical inicial). Con espacio apretado rapido salta ~1.2 bloques;
     * manteniendo espacio (barra de carga, como el caballo) llega a ~3 bloques.
     * Para tocar la altura, cambia solo este numero.
     */
    public static final double JUMP_STRENGTH = 0.7D;

    /** 0 = sin salto pendiente; 0.55 a 1.0 = salto pedido por el jugador (se ejecuta al estar en el suelo). */
    private float jumpPending = 0.0F;

    public RayoMcQueenEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setPersistenceRequired(); // no desaparece solo
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, SPEED)
                .add(Attributes.STEP_HEIGHT, 1.0D)          // sube bloques completos sin saltar
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6D);
    }

    // ---------- Interacción ----------

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        // Shift + click derecho: lo guardás de vuelta como ítem
        if (player.isSecondaryUseActive()) {
            if (!this.level().isClientSide && !this.isVehicle()) {
                this.spawnAtLocation(ModItems.RAYO_MCQUEEN.get());
                this.discard();
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        // Click derecho: subirse
        if (!this.isVehicle()) {
            if (!this.level().isClientSide) {
                player.startRiding(this);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    // ---------- Montura ----------

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.getPassengers().isEmpty();
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return this.getFirstPassenger() instanceof Player player ? player : null;
    }

    // ---------- Salto (mismo sistema que el caballo: espacio, mantener para cargar) ----------

    @Override
    public void onPlayerJump(int jumpPower) {
        if (!this.onGround()) {
            return;
        }
        if (jumpPower < 0) {
            jumpPower = 0;
        }
        this.jumpPending = jumpPower >= 90 ? 1.0F : 0.55F + 0.45F * jumpPower / 90.0F;
    }

    @Override
    public boolean canJump() {
        return true;
    }

    @Override
    public void handleStartJump(int jumpPower) {
    }

    @Override
    public void handleStopJump() {
    }

    @Override
    protected void tickRidden(Player player, Vec3 travelVector) {
        super.tickRidden(player, travelVector);
        if (this.isControlledByLocalInstance() && this.onGround() && this.jumpPending > 0.0F) {
            Vec3 motion = this.getDeltaMovement();
            this.setDeltaMovement(motion.x, JUMP_STRENGTH * this.jumpPending, motion.z);
            this.hasImpulse = true;
            this.jumpPending = 0.0F;
        }
        // Rayo mira para donde mira el jugador
        this.setRot(player.getYRot(), player.getXRot() * 0.5F);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 travelVector) {
        float strafe = player.xxa * 0.5F;
        float forward = player.zza;
        if (forward <= 0.0F) {
            forward *= 0.25F; // marcha atrás más lenta
        }
        return new Vec3(strafe, 0.0D, forward);
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    // ---------- Sonidos ----------

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.IRON_GOLEM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }
}
