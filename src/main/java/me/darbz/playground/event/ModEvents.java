package me.darbz.playground.event;

import me.darbz.playground.Playground;
import me.darbz.playground.attachment.ModAttachments;
import me.darbz.playground.attachment.PlayerData;
import me.darbz.playground.item.custom.RubyAxe;
import me.darbz.playground.tests.ObjectiveHUD;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid = Playground.MODID)
public class ModEvents {

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        Playground.LOGGER.info("HELLO from server starting");
    }

    @SubscribeEvent
    public static void onDeathOfZombie(LivingDeathEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        if (!(event.getEntity() instanceof Zombie)) return;
        if (!(event.getSource().getEntity() instanceof ServerPlayer)) return;
        if (ObjectiveHUD.objective == null || !ObjectiveHUD.objective.equals("kill_10_zombies")) return;
        if (Playground.zombieKills == 64) return;
        Playground.zombieKills++;

        if (Playground.zombieKills >= 10 && !ObjectiveHUD.objectiveComplete) {
            ObjectiveHUD.objectiveComplete = true;
        }
    }

    @SubscribeEvent
    public static void playerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.getData(ModAttachments.PLAYER_MANA) < PlayerData.MAX_MANA)
            if (player.tickCount % 60 == 0) player.setData(ModAttachments.PLAYER_MANA, player.getData(ModAttachments.PLAYER_MANA) + 4);

        if (!player.level().isClientSide()) {
            int throwDelay = player.getData(ModAttachments.RUBY_AXE_THROW_DELAY);
            if (throwDelay > 0) {
                throwDelay--;
                player.setData(ModAttachments.RUBY_AXE_THROW_DELAY, throwDelay);
                if (throwDelay == 0) RubyAxe.releaseThrow(player);
            }
        }
    }

    @SubscribeEvent
    public static void playerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (player.getData(ModAttachments.PLAYER_MANA) == 0) { player.setData(ModAttachments.PLAYER_MANA, 400); }
    }

    @SubscribeEvent
    public static void onBlockMine(BlockEvent.BreakEvent event) {
        if (event.getPlayer().level().isClientSide()) return;
        if (!(event.getPlayer() instanceof ServerPlayer)) return;
        if (ObjectiveHUD.objective == null || !ObjectiveHUD.objective.equals("mine_64_stone")) return;
        if (!(event.getState().getBlock() == Blocks.STONE)) return;
        if (Playground.stoneMined == 64) return;

        Playground.stoneMined++;
        if (Playground.stoneMined >= 64 && !ObjectiveHUD.objectiveComplete) {
            ObjectiveHUD.objectiveComplete = true;
        }
    }

    @EventBusSubscriber(modid = Playground.MODID, value = Dist.DEDICATED_SERVER)
    public static class ServerTickHandler {
        @SubscribeEvent
        public static void onServerTick(ServerTickEvent.Post event) {
            Playground.tickCounter++;
        }
    }
}
