package thvardhan.ytluckyblocks;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Client side: draws every YouTuber mob with the standard biped model and its own 64x32 skin. */
@EventBusSubscriber(modid = YTLuckyBlocks.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class YTClient {
    private YTClient() {}

    public static final ModelLayerLocation LAYER =
        new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(YTLuckyBlocks.MODID, "youtuber_mob"), "main");

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, () -> LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 32));
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (YTMobs.Def d : YTMobs.DEFS) {
            event.registerEntityRenderer(YTMobs.TYPES.get(d.id()).get(), ctx -> new Renderer(ctx, d));
        }
    }

    private static final class Renderer extends HumanoidMobRenderer<YouTuberMob, HumanoidModel<YouTuberMob>> {
        private final ResourceLocation texture;
        private final float scale;

        Renderer(EntityRendererProvider.Context ctx, YTMobs.Def d) {
            super(ctx, new HumanoidModel<>(ctx.bakeLayer(LAYER)), 0.5F);
            this.texture = ResourceLocation.parse(d.texture());
            this.scale = d.scale();
        }

        @Override
        public ResourceLocation getTextureLocation(YouTuberMob entity) {
            return texture;
        }

        @Override
        protected void scale(YouTuberMob entity, PoseStack poseStack, float partialTick) {
            poseStack.scale(scale, scale, scale);
        }
    }
}
