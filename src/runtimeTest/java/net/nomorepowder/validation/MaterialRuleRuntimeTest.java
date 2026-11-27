package net.nomorepowder.validation;

import net.fabricmc.api.ModInitializer;
import net.minecraft.SharedConstants;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.material.rule.BlockRule;
import org.slf4j.LoggerFactory;

public final class MaterialRuleRuntimeTest implements ModInitializer {
    @Override
    public void onInitialize() {
        String expectedVersion = System.getProperty("nomorepowder.test.minecraftVersion");
        if (!SharedConstants.getCurrentVersion().id().equals(expectedVersion)) {
            throw new AssertionError("Unexpected raw Minecraft version ID");
        }
        if (!new BlockRule(Blocks.POWDER_SNOW.defaultBlockState()).tryApply(0, 100, 0).is(Blocks.SNOW_BLOCK)) {
            throw new AssertionError("Powder snow material rule was not replaced");
        }
        if (!new BlockRule(Blocks.STONE.defaultBlockState()).tryApply(-32, -40, 64).is(Blocks.STONE)) {
            throw new AssertionError("Non-powder-snow material rule was changed");
        }
        LoggerFactory.getLogger("nomorepowder-runtime-test").info("Material rule runtime checks passed: 3");
    }
}
