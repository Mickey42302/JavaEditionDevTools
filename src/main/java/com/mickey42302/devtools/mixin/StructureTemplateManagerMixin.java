package com.mickey42302.devtools.mixin;

import com.mojang.datafixers.DataFixer;
import net.minecraft.core.HolderGetter;
import net.minecraft.gametest.framework.StructureUtils;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.storage.LevelStorageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.file.Path;
import java.nio.file.Paths;

@Mixin(StructureTemplateManager.class)
public abstract class StructureTemplateManagerMixin {
    @Unique
    private static final Path TEST_STRUCTURES_TARGET_DIR =
            Paths.get("Minecraft.Server/src/test/convertables/data");

    @Inject(method = "<init>", at = @At("HEAD"))
    private static void devtools$setTestStructuresTargetDir(
            ResourceManager resourceManager,
            LevelStorageSource.LevelStorageAccess storage,
            DataFixer fixerUpper,
            HolderGetter<Block> blockLookup,
            CallbackInfo ci
    ) {
        StructureUtils.testStructuresTargetDir = TEST_STRUCTURES_TARGET_DIR;
    }
}