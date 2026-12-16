package dev.alphasucks.ecaerofix.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.alphasucks.ecaerofix.SubLevelEntities;
import dev.tr7zw.entityculling.access.Cullable;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {

    @WrapMethod(method = "tickNonPassenger")
    private void entityculling_aeronautics_fix$tickEntitiesOnSubLevels(final Entity entity, final Operation<Void> original) {
        if (!(entity instanceof final Cullable cullable)) {
            original.call(entity);
            return;
        }
        final boolean wasCulled = cullable.isCulled();
        if (!wasCulled && !cullable.isOutOfCamera() || !SubLevelEntities.isOnSubLevel(entity)) {
            original.call(entity);
            return;
        }
        cullable.setOutOfCamera(false);
        if (wasCulled) {
            cullable.setCulled(false);
        }
        try {
            original.call(entity);
        } finally {
            if (wasCulled) {
                cullable.setCulled(true);
            }
        }
    }
}
