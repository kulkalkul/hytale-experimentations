package com.kulkalkul;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.protocol.BlockPosition;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.asset.type.blockset.config.BlockSet;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.modules.blockset.BlockSetModule;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class FilterBlockSetInteraction extends SimpleInstantInteraction {
    String[] blockSets;
    int[] blockSetIndexes;

    public static final BuilderCodec<FilterBlockSetInteraction> CODEC = BuilderCodec.builder(
            FilterBlockSetInteraction.class, FilterBlockSetInteraction::new, SimpleInstantInteraction.CODEC
    ).addField(new KeyedCodec<String[]>("BlockSets", Codec.STRING_ARRAY),
        (interaction, blockSets) -> interaction.blockSets = blockSets,
        interaction -> interaction.blockSets
    ).afterDecode(interaction -> {
        if (interaction.blockSets != null) {
            interaction.blockSetIndexes = new int[interaction.blockSets.length];

            for (int i = 0; i < interaction.blockSets.length; i += 1) {
                String blockSet = interaction.blockSets[i];
                int index = BlockSet.getAssetMap().getIndex(blockSet);
                if (index == Integer.MIN_VALUE) {
                    throw new IllegalArgumentException("Unknown key! " + blockSet);
                }
                interaction.blockSetIndexes[i] = index;
            }
        }
    }).build();

    @Override
    protected void firstRun(@NonNullDecl InteractionType interactionType, @NonNullDecl InteractionContext interactionContext, @NonNullDecl CooldownHandler cooldownHandler) {
        CommandBuffer<EntityStore> commandBuffer = interactionContext.getCommandBuffer();
        interactionContext.getState().state = InteractionState.Failed;

        if (commandBuffer == null) return;

        BlockPosition bPos = interactionContext.getTargetBlock();
        if (bPos == null) return;

        Vector3i pos = new Vector3i(bPos.x, bPos.y, bPos.z);

        World world = commandBuffer.getExternalData().getWorld();
        BlockType blockType = world.getBlockType(pos);
        if (blockType == null) return;

        String hitBlockTypeId = blockType.getId();
        int hitBlockTypeIndex = BlockType.getAssetMap().getIndex(hitBlockTypeId);

        BlockSetModule blockSetModule = BlockSetModule.getInstance();
        if (hitBlockTypeIndex == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Unknown key! " + hitBlockTypeId);
        }
        if (blockSetIndexes != null) {
            for (int blockSetIndex : blockSetIndexes) {
                if (blockSetModule.blockInSet(blockSetIndex, hitBlockTypeId)) {
                    interactionContext.getState().state = InteractionState.Finished;
                }
            }
        }
    }
}
