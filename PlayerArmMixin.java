package dev.snapshift.mixin;

import dev.snapshift.Settings;
import dev.snapshift.Sleeves;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
abstract class PlayerArmMixin {
    @Unique private EquipmentRenderer snapshift$equipment;
    @Unique private boolean snapshift$isLeft;
    @Inject(method="<init>", at=@At("RETURN"), remap=false)
    private void snapshift$init(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
        snapshift$equipment = ctx.getEquipmentRenderer();
    }
    @Inject(method={"renderLeftArm", "method_4221"}, at=@At("HEAD"), remap=false)
    private void snapshift$left(CallbackInfo ci) { snapshift$isLeft=true; }
    @Inject(method={"renderRightArm", "method_4220"}, at=@At("HEAD"), remap=false)
    private void snapshift$right(CallbackInfo ci) { snapshift$isLeft=false; }
    @Inject(method={"renderArm", "method_23205"}, at=@At("RETURN"), remap=false)
    private void snapshift$armor(MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                Identifier skin, ModelPart arm, boolean sleeveVisible, CallbackInfo ci) {
        if (!Settings.sleeves || snapshift$equipment == null) return;
        var client = MinecraftClient.getInstance();
        var player = client.player;
        if (player == null || player.isInvisible() || !client.options.getPerspective().isFirstPerson()) return;
        var stack = player.getEquippedStack(EquipmentSlot.CHEST);
        if (stack.isEmpty()) return;
        var eq = stack.get(DataComponentTypes.EQUIPPABLE);
        if (eq == null || eq.slot() != EquipmentSlot.CHEST || eq.assetId().isEmpty()) return;
        matrices.push();
        try {
            arm.applyTransform(matrices);
            snapshift$equipment.render(EquipmentModel.LayerType.HUMANOID, eq.assetId().get(),
                snapshift$isLeft ? Sleeves.Meshes.LEFT : Sleeves.Meshes.RIGHT, (Void)null, stack,
                matrices, queue, light, 0);
        } finally { matrices.pop(); }
    }
}
