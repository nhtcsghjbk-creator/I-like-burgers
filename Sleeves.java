package dev.snapshift;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.RenderLayers;

public final class Sleeves {
    private Sleeves() {}
    public static final class Meshes {
        public static final Model<Void> LEFT = make(true), RIGHT = make(false);
        private static Model<Void> make(boolean left) {
            ModelData data = new ModelData();
            float x = left ? -1 : -3;
            var parts = ModelPartBuilder.create().uv(40,16).mirrored(left)
                .cuboid(x,-2,-2,4,12,4,new Dilation(.58f))
                .uv(40,16).cuboid(x,-2,-2,4,4,4,new Dilation(.87f))
                .uv(40,16).cuboid(x,7.8f,-2,4,2,4,new Dilation(.72f));
            data.getRoot().addChild("plate", parts, ModelTransform.NONE);
            return new Model<Void>(TexturedModelData.of(data,64,32).createModel(), RenderLayers::entityCutoutNoCull) {};
        }
    }
}
