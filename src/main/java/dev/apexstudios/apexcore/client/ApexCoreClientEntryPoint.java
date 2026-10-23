package dev.apexstudios.apexcore.client;

import dev.apexstudios.apexcore.api.ApexCore;
import dev.apexstudios.registree.api.util.ClientRegistrations;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
<<<<<<<
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.common.NeoForge;
=======

>>>>>>>

@Mod(value = ApexCore.ID, dist = Dist.CLIENT)
public final class ApexCoreClientEntryPoint {
<<<<<<<
    static {
        ApexCore.REGISTREE.register(
                ClientRegistries.ITEM_TINT_SOURCE_TYPE,
                "dye_color",
                () -> DyeColorItemTintSource.MAP_CODEC
        );
    }

    public ApexCoreClientEntryPoint(IEventBus modBus) {
        var entityRenderers = DependentDeferredRegister.createEntityRenderers(ApexCore.ID);
        entityRenderers.registerRenderer(SeatSetup.ENTITY, NoopRenderer::new);
        entityRenderers.register(modBus);

        NeoForge.EVENT_BUS.addListener(ExtractLevelRenderStateEvent.class, event -> {
            var renderState = event.getRenderState();
            var level = event.getLevel();

            extractMultiBlockBreakingProgress(level, renderState);
        });
=======
    public ApexCoreClientEntryPoint() {
        ClientRegistrations.registerEntityRendererProvider(ApexCore.REGISTREE, ApexCore.FAKE_ITEM, () -> FakeItemEntityRenderer::new);
>>>>>>>
    }
}
