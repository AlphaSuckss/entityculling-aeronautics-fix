package dev.alphasucks.ecaerofix;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

/**
 * Entity Culling x Aeronautics Fix (Entity Culling x Sable compat). Everything happens in the client mixins; on a server this mod does nothing.
 */
@Mod(value = EntityCullingAeronauticsFix.MOD_ID, dist = Dist.CLIENT)
public final class EntityCullingAeronauticsFix {
    public static final String MOD_ID = "entityculling_aeronautics_fix";
}
