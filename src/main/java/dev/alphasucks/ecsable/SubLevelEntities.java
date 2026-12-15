package dev.alphasucks.ecsable;

import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.mixinterface.entity.entities_stick_sublevels.EntityStickExtension;
import net.minecraft.world.entity.Entity;

/**
 * Tells whether Sable moves an entity with a sub-level (a Create Aeronautics ship) on this client.
 */
public final class SubLevelEntities {
    private static boolean stickExtensionWorks = true;

    private SubLevelEntities() {
    }

    /**
     * True for entities inside a sub-level's plot (Create contraptions, item frames on a ship) and for entities that
     * stand on or ride one. Sable keeps those in place in {@code Entity.tick()}, so their client tick must never be
     * skipped.
     */
    public static boolean isOnSubLevel(final Entity entity) {
        final SableCompanion sable = SableCompanion.INSTANCE;
        if (sable.isInPlotGrid(entity) || sable.getTrackingOrVehicleSubLevel(entity) != null) {
            return true;
        }
        // The server sends positions of entities on a ship in ship space. Sable stores that position on the entity
        // and turns it into a world position in the next tick, before it sets the tracking sub-level, so an entity
        // that was out of view when it boarded only shows up here.
        if (stickExtensionWorks) {
            try {
                return entity instanceof final EntityStickExtension stick && stick.sable$getPlotPosition() != null;
            } catch (final LinkageError e) {
                // A Sable version without this internal interface: rely on the public API above.
                stickExtensionWorks = false;
            }
        }
        return false;
    }
}
