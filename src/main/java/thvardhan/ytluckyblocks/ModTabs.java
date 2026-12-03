package thvardhan.ytluckyblocks;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, YTLuckyBlocks.MODID);

    public static final Supplier<CreativeModeTab> MAIN = TABS.register("main", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.ytluckyblocks.main"))
            .icon(() -> new ItemStack(ModBlocks.ALL_ITEMS.get(0).get()))
            .displayItems((params, out) -> {
                ModBlocks.ALL_ITEMS.forEach(i -> out.accept(i.get()));
                ModItems.MAIN_ITEMS.forEach(i -> out.accept(i.get()));
            })
            .build());

    public static final Supplier<CreativeModeTab> ARMOR = TABS.register("armor", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.ytluckyblocks.armor"))
            .icon(() -> new ItemStack(ModItems.ARMOR_ITEMS.get(0).get()))
            .displayItems((params, out) -> ModItems.ARMOR_ITEMS.forEach(i -> out.accept(i.get())))
            .build());
}
