package de.maxhenkel.gravestone;

import de.maxhenkel.gravestone.entity.PlayerGhostRenderer;
import de.maxhenkel.gravestone.tileentity.render.GravestoneRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = GravestoneMod.MODID, dist = Dist.CLIENT)
public class GravestoneClientMod {

    private static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERER_REGISTER = DependentDeferredRegister.createBlockEntityRenderers(GravestoneMod.MODID);
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERER_REGISTER = DependentDeferredRegister.createEntityRenderers(GravestoneMod.MODID);

    public GravestoneClientMod(IEventBus eventBus) {
        BLOCK_ENTITY_RENDERER_REGISTER.register(eventBus);
        ENTITY_RENDERER_REGISTER.register(eventBus);

        BLOCK_ENTITY_RENDERER_REGISTER.registerRenderer(GravestoneMod.GRAVESTONE_TILEENTITY, GravestoneRenderer::new);
        ENTITY_RENDERER_REGISTER.registerRenderer(GravestoneMod.GHOST, PlayerGhostRenderer::new);
    }

}
