package com.kulkalkul;

import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.math.vector.Vector2i;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.server.core.event.events.ecs.DamageBlockEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class DamageBlockEventSystem extends EntityEventSystem<EntityStore, DamageBlockEvent> {
    public DamageBlockEventSystem() {
        super(DamageBlockEvent.class);
    }

    @Override
    public void handle(int i, @NonNullDecl ArchetypeChunk<EntityStore> archetypeChunk, @NonNullDecl Store<EntityStore> store, @NonNullDecl CommandBuffer<EntityStore> commandBuffer, @NonNullDecl DamageBlockEvent damageBlockEvent) {
        Ref<EntityStore> ref = archetypeChunk.getReferenceTo(i);
        Vector3i pos = damageBlockEvent.getTargetBlock();
        Vector2i chunkPos = new Vector2i(ChunkUtil.chunkCoordinate(pos.x), ChunkUtil.chunkCoordinate(pos.z));
        if (Main.get().Guardian.isClaimed(chunkPos)) {
            damageBlockEvent.setCancelled(true);
        }

        Main.LOGGER.atInfo().log("hop");
    }

    @NullableDecl
    @Override
    public Query<EntityStore> getQuery() {
        return PlayerRef.getComponentType();
    }
}
