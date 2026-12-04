package thvardhan.ytluckyblocks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** Port of "YouTuber's Lucky Blocks" (thvardhan) to NeoForge 1.21.1. Personal use only. */
@Mod(YTLuckyBlocks.MODID)
public class YTLuckyBlocks {
    public static final String MODID = "ytluckyblocks";

    public YTLuckyBlocks(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.ITEMS.register(modEventBus);
        ModItems.ARMOR_MATERIALS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModTabs.TABS.register(modEventBus);
        YTMobs.ENTITIES.register(modEventBus);
        modEventBus.addListener(YTMobs::registerAttributes);
        modEventBus.addListener(YTMobs::registerSpawnPlacements);
    }
}
