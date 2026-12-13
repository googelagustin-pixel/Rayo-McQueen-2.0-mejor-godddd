package com.example.rayomcqueen.item;

import com.example.rayomcqueen.ModEntities;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

/** Ítem que, al usarlo sobre un bloque, "estaciona" a Rayo McQueen ahí. */
public class RayoMcQueenItem extends Item {

    public RayoMcQueenItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();
        BlockPos clicked = context.getClickedPos();
        Direction face = context.getClickedFace();
        BlockState state = level.getBlockState(clicked);
        BlockPos spawnPos = state.getCollisionShape(level, clicked).isEmpty() ? clicked : clicked.relative(face);

        Entity entity = ModEntities.RAYO_MCQUEEN.get().spawn(
                serverLevel, stack, player, spawnPos, MobSpawnType.SPAWN_EGG,
                true, !Objects.equals(clicked, spawnPos) && face == Direction.UP);

        if (entity != null) {
            if (player != null) {
                entity.setYRot(player.getYRot());
                entity.setYHeadRot(player.getYRot());
            }
            stack.shrink(1);
            level.gameEvent(player, GameEvent.ENTITY_PLACE, clicked);
        }
        return InteractionResult.CONSUME;
    }
}
