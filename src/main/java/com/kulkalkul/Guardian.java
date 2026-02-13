package com.kulkalkul;

import com.hypixel.hytale.math.vector.Vector2i;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class Guardian {
    Map<Vector2i, GuardianChunk> guardianChunks;

    public Guardian() {
        guardianChunks = new ConcurrentHashMap<>();
    }

    public boolean isClaimed(Vector2i chunkPos) {
        return guardianChunks.containsKey(chunkPos);
    }
    public void addClaimTotem(Vector2i chunkPos, UUID playerUUID) {
        GuardianChunk chunk = new GuardianChunk(chunkPos, playerUUID);

        for (int y = chunkPos.y-2; y <= chunkPos.y+2; y++) {
            for (int x = chunkPos.x-2; x <= chunkPos.x+2; x++) {
                guardianChunks.put(new Vector2i(x, y), chunk);
            }
        }
    }
    public boolean canAddPlayerToClaimTotem(Vector2i chunkPos, UUID playerUUID) {
        GuardianChunk chunk = guardianChunks.get(chunkPos);
        return chunk.owner != playerUUID && !chunk.members.contains(playerUUID);
    }
    public void addMemberToClaimTotem(Vector2i chunkPos, UUID playerUUID) {
        GuardianChunk chunk = guardianChunks.get(chunkPos);
        chunk.members.add(playerUUID);
    }
    public void removeMemberFromClaimTotem(Vector2i chunkPos, UUID playerUUID) {
        GuardianChunk chunk = guardianChunks.get(chunkPos);
        chunk.members.remove(playerUUID);
    }
    public void removeClaimTotem(Vector2i chunkPos) {
        for (int y = chunkPos.y-2; y <= chunkPos.y+2; y++) {
            for (int x = chunkPos.x-2; x <= chunkPos.x+2; x++) {
                guardianChunks.remove(new Vector2i(x, y));
            }
        }
    }
}
