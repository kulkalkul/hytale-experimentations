package com.kulkalkul;

import com.hypixel.hytale.math.vector.Vector2i;

import java.util.List;
import java.util.UUID;

public class GuardianChunk {
    public Vector2i chunkPos;
    public UUID owner;
    public List<UUID> members;

    public GuardianChunk(Vector2i chunkPos, UUID owner) {
        this.chunkPos = chunkPos;
        this.owner = owner;
    }
}
