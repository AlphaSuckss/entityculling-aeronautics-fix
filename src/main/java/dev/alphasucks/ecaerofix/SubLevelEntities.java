package dev.alphasucks.ecaerofix;

import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.mixinterface.entity.entities_stick_sublevels.EntityStickExtension;
import net.minecraft.world.entity.Entity;

/**
 * Tells whether Sable moves an entity with a sub-level (a Create Aeronautics ship) on this client.
 */
public final class SubLevelEntities {
    /** Render thread only. Turns false for good if this Sable version lacks the internal interface. */
    private static boolean stickExtensionWorks = true;

    private SubLevelEntities() {
    }

    /**
     * True for entities that stand on or ride a sub-level, and for entities inside a sub-level's plot (Create
     * contraptions, item frames on a ship). Sable keeps those in place in {@code Entity.tick()}, so their client tick
     * must never be skipped.
     */
    public static boolean isOnSubLevel(final Entity entity) {
        // The server sends positions of entities on a ship in ship space. Sable stores that position on the entity
        // and turns it into a world position in the next tick, before it sets the tracking sub-level, so an entity
        // that was out of view when it boarded only shows up here. Checked first: it is a single field read.
        if (stickExtensionWorks) {
            try {
                if (entity instanceof final EntityStickExtension stick && stick.sable$getPlotPosition() != null) {
                    return true;
                }
            } catch (final LinkageError e) {
                // A Sable version without this internal interface: rely on the public API below.
                stickExtensionWorks = false;
            }
        }
        final SableCompanion sable = SableCompanion.INSTANCE;
        return sable.getTrackingOrVehicleSubLevel(entity) != null || sable.isInPlotGrid(entity);
    }
}
