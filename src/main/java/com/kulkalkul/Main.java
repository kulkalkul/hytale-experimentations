package com.kulkalkul;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import javax.annotation.Nonnull;


public class Main extends JavaPlugin {
    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public static Main INSTANCE;

    public ComponentType<ChunkStore, ?> ClaimTotemBlockComponentType;

    public Guardian Guardian = new Guardian();

    public static Main get() {
        return INSTANCE;
    }

    public Main(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("HytaleExperimentations constructor done.");
        INSTANCE = this;
    }

    @Override
    protected void setup() {
        this.getCommandRegistry().registerCommand(new GuardianCommand());

        this.getCodecRegistry(Interaction.CODEC).register("filter_block_set_interaction", FilterBlockSetInteraction.class, FilterBlockSetInteraction.CODEC);
        ClaimTotemBlockComponentType = this.getChunkStoreRegistry().registerComponent(ClaimTotemBlock.class, "ClaimTotemBlock", ClaimTotemBlock.CODEC);

        this.getEntityStoreRegistry().registerSystem(new DamageBlockEventSystem());

        this.getChunkStoreRegistry().registerSystem(new ClaimTotemInitializer());

//        this.getChunkStoreRegistry().registerSystem();

//        PacketAdapters.registerInbound((PacketHandler handler, Packet packet) -> {
//            var handlerName = handler.getClass().getSimpleName();
//            var packetName = packet.getClass().getSimpleName();
//            // some common packets excluded to reduce spam
//            if (!"ClientMovement".equals(packetName) && !"CachedPacket".equals(packetName)) {
//                LOGGER.atInfo()
//                        .log("[RECEIVED]  [" + handlerName + "] id=" + packet.getId() + ": " + packetName);
//            }
//        });
//        PacketAdapters.registerOutbound((PacketHandler handler, Packet packet) -> {
//            var handlerName = handler.getClass().getSimpleName();
//            var packetName = packet.getClass().getSimpleName();
//            // some common packets excluded to reduce spam
//            if (!"EntityUpdates".equals(packetName) && !"CachedPacket".equals(packetName)) {
//                LOGGER.atInfo()
//                        .log("[SENT]  [" + handlerName + "] id=" + packet.getId() + ": " + packetName);
//            }
//        });

        LOGGER.atInfo().log("HytaleExperimentations setup done.");
    }
}