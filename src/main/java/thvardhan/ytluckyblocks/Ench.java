package thvardhan.ytluckyblocks;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.enchantment.Enchantment;

/** Maps the old numeric enchantment ids (1.9.4) to the modern registry entries. */
public final class Ench {
    private Ench() {}

    private static String name(int id) {
        return switch (id) {
            case 0 -> "protection"; case 1 -> "fire_protection"; case 2 -> "feather_falling"; case 3 -> "blast_protection";
            case 4 -> "projectile_protection"; case 5 -> "respiration"; case 6 -> "aqua_affinity"; case 7 -> "thorns";
            case 8 -> "depth_strider"; case 9 -> "frost_walker"; case 16 -> "sharpness"; case 17 -> "smite";
            case 18 -> "bane_of_arthropods"; case 19 -> "knockback"; case 20 -> "fire_aspect"; case 21 -> "looting";
            case 32 -> "efficiency"; case 33 -> "silk_touch"; case 34 -> "unbreaking"; case 35 -> "fortune";
            case 48 -> "power"; case 49 -> "punch"; case 50 -> "flame"; case 51 -> "infinity";
            case 61 -> "luck_of_the_sea"; case 62 -> "lure"; case 70 -> "mending";
            default -> "sharpness";
        };
    }

    public static Holder<Enchantment> byId(ServerLevel w, int id) {
        return w.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
            .getOrThrow(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace(name(id))));
    }

    public static List<Holder<Enchantment>> list(ServerLevel w, int... ids) {
        List<Holder<Enchantment>> out = new ArrayList<>();
        for (int id : ids) out.add(byId(w, id));
        return out;
    }
}
