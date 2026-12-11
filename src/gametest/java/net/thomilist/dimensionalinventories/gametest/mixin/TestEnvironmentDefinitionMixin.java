package net.thomilist.dimensionalinventories.gametest.mixin;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.thomilist.dimensionalinventories.gametest.util.BatchDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin( TestEnvironmentDefinition.class )
public interface TestEnvironmentDefinitionMixin
{
    @Inject( at = @At( "HEAD" ),
             method = "bootstrap(Lnet/minecraft/core/WritableRegistry;)V" )
    private static void registerAndGetDefault( final WritableRegistry<MapCodec<? extends TestEnvironmentDefinition<?>>> registry,
                                               final CallbackInfo cir )
    {
        Registry.register( registry, "batch_number", BatchDefinition.CODEC );
    }
}
