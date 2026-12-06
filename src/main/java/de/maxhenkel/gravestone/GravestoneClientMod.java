package de.maxhenkel.gravestone;

import de.maxhenkel.gravestone.entity.PlayerGhostRenderer;
import de.maxhenkel.gravestone.tileentity.render.GravestoneRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;

@Mod(value = GravestoneMod.MODID, dist = Dist.CLIENT)
public class GravestoneClientMod {

    private static final DeferredClientRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERER_REGISTER = new DeferredClientRegister.BlockEntityRenderers(GravestoneMod.MODID);
    private static final DeferredClientRegister.EntityRenderers ENTITY_RENDERER_REGISTER = new DeferredClientRegister.EntityRenderers(GravestoneMod.MODID);

    public GravestoneClientMod(IEventBus eventBus) {
        BLOCK_ENTITY_RENDERER_REGISTER.register(eventBus);
        ENTITY_RENDERER_REGISTER.register(eventBus);

        BLOCK_ENTITY_RENDERER_REGISTER.registerRenderer(GravestoneMod.GRAVESTONE_TILEENTITY, GravestoneRenderer::new);
        ENTITY_RENDERER_REGISTER.registerRenderer(GravestoneMod.GHOST, PlayerGhostRenderer::new);
    }

}
