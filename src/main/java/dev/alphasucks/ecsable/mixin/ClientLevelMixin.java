package dev.alphasucks.ecsable.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.alphasucks.ecsable.SubLevelEntities;
import dev.tr7zw.entityculling.access.Cullable;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Entity Culling skips the client tick of entities that are hidden or out of view ("tick culling"). Sable moves
 * entities that ride a sub-level inside that tick, so a skipped tick leaves them behind in the air while the ship
 * flies on, and Entity Culling then keeps them culled at the spot where they were left. This keeps every entity on a
 * sub-level ticking; whether it is drawn is still up to Entity Culling.
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {

    // Wraps the whole method, Entity Culling's own injection included, so this always runs before its check.
    @WrapMethod(method = "tickNonPassenger")
    private void entityculling_sable$tickEntitiesOnSubLevels(final Entity entity, final Operation<Void> original) {
        if (!(entity instanceof final Cullable cullable) || !SubLevelEntities.isOnSubLevel(entity)) {
            original.call(entity);
            return;
        }
        // Entity Culling ticks an entity only when it is neither culled nor out of the camera. Clear both for this
        // tick, then put the culled flag back so drawing stays culled when the entity really is hidden.
        final boolean wasCulled = cullable.isCulled();
        cullable.setOutOfCamera(false);
        cullable.setCulled(false);
        try {
            original.call(entity);
        } finally {
            if (wasCulled) {
                cullable.setCulled(true);
            }
        }
    }
}
