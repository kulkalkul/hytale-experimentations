package com.kulkalkul;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class ClaimTotemBlock implements Component<ChunkStore> {
    public static final BuilderCodec<ClaimTotemBlock> CODEC;

    @NullableDecl @Override
    public Component<ChunkStore> clone() {
        return new ClaimTotemBlock();
    }

    static {
        CODEC = BuilderCodec.builder(ClaimTotemBlock.class, ClaimTotemBlock::new).build();
    }
}
