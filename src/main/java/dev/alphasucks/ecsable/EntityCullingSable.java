package dev.alphasucks.ecsable;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

/**
 * Entity Culling x Sable Compat. Everything happens in the client mixins; on a server this mod does nothing.
 */
@Mod(value = EntityCullingSable.MOD_ID, dist = Dist.CLIENT)
public final class EntityCullingSable {
    public static final String MOD_ID = "entityculling_sable";
}
