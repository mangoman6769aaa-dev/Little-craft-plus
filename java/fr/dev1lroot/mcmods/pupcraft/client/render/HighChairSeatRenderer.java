package fr.dev1lroot.mcmods.pupcraft.client.render;

import fr.dev1lroot.mcmods.pupcraft.content.entity.HighChairSeatEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

/** The seat is invisible; the block model does the drawing. */
public class HighChairSeatRenderer extends EntityRenderer<HighChairSeatEntity, EntityRenderState> {
    public HighChairSeatRenderer(EntityRendererProvider.Context context) { super(context); }
    @Override public EntityRenderState createRenderState() { return new EntityRenderState(); }
}
