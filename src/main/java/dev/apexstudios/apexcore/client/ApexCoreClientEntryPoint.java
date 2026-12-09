package dev.apexstudios.apexcore.client;

import dev.apexstudios.apexcore.api.ApexCore;
import dev.apexstudios.registree.api.util.ClientRegistrations;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = ApexCore.ID, dist = Dist.CLIENT)
public final class ApexCoreClientEntryPoint {
    static {
        ClientRegistrations.registerEntityRendererProvider(ApexCore.REGISTREE, ApexCore.FAKE_ITEM, FakeItemEntityRenderer::new);
    }
}
