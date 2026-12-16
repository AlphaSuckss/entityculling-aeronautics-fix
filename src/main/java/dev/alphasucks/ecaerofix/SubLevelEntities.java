package dev.alphasucks.ecaerofix;

import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.mixinterface.entity.entities_stick_sublevels.EntityStickExtension;
import net.minecraft.world.entity.Entity;

public final class SubLevelEntities {
    private static boolean stickExtensionWorks = true;

    private SubLevelEntities() {
    }

    public static boolean isOnSubLevel(final Entity entity) {
        if (stickExtensionWorks) {
            try {
                if (entity instanceof final EntityStickExtension stick && stick.sable$getPlotPosition() != null) {
                    return true;
                }
            } catch (final LinkageError e) {
                stickExtensionWorks = false;
            }
        }
        final SableCompanion sable = SableCompanion.INSTANCE;
        return sable.getTrackingOrVehicleSubLevel(entity) != null || sable.isInPlotGrid(entity);
    }
}
