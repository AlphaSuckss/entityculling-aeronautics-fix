package dev.alphasucks.ecaerofix.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.alphasucks.ecaerofix.SubLevelEntities;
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
    private void entityculling_aeronautics_fix$tickEntitiesOnSubLevels(final Entity entity, final Operation<Void> original) {
        // Entity Culling skips a tick only when one of these flags is set; for every other entity (most of them, all
        // those in view) this costs two field reads.
        if (!(entity instanceof final Cullable cullable)) {
            original.call(entity);
            return;
        }
        final boolean wasCulled = cullable.isCulled();
        if (!wasCulled && !cullable.isOutOfCamera() || !SubLevelEntities.isOnSubLevel(entity)) {
            original.call(entity);
            return;
        }
        // Clear both flags for this tick so Entity Culling lets it run. "Out of camera" is Entity Culling's own
        // per-frame flag, which it sets again during the tick. "Culled" comes from its culling thread and decides
        // drawing, so it is put back afterwards; if that thread changes it meanwhile, its next pass (milliseconds
        // later) corrects it.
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
