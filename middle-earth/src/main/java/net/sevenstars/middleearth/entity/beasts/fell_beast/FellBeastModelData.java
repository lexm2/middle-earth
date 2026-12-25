package net.sevenstars.middleearth.entity.beasts.fell_beast;

import net.minecraft.client.model.*;
import net.minecraft.util.math.Direction;

import java.util.Set;

// exported from fell_beast.bbmodel, edit it there
public class FellBeastModelData {
    // the quills are cut from one flat piece, whose other side has its texture elsewhere
    private static final Set<Direction> RIGHT_FACE = Set.of(Direction.WEST);

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData whole = data.getRoot().addChild("whole", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -13.0F, 0.0F));
        ModelPartData body = whole.addChild("body", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -3.0F, 19.0F));
        ModelPartData upper_body = body.addChild("upper_body", ModelPartBuilder.create()
                .uv(264, 234).cuboid(-10.5F, -9.0F, -8.75F, 21.0F, 34.0F, 28.0F), ModelTransform.origin(0.0F, -3.0F, -40.25F));
        ModelPartData right_arm = upper_body.addChild("right_arm", ModelPartBuilder.create()
                .uv(324, 140).cuboid(-12.0F, -6.0F, -7.0F, 13.0F, 10.0F, 14.0F)
                .uv(144, 313).cuboid(-36.0F, -4.0F, -6.0F, 24.0F, 8.0F, 10.0F)
                .uv(0, 90).cuboid(-61.0F, 0.0F, -20.0F, 72.0F, 0.0F, 60.0F, new Dilation(0.01F))
                .uv(264, 140).cuboid(-64.0F, -0.2F, -34.0F, 7.0F, 0.0F, 7.0F, new Dilation(0.01F))
                .uv(330, 296).cuboid(-36.0F, -3.0F, -20.0F, 7.0F, 6.0F, 14.0F)
                .uv(66, 307).cuboid(-61.0F, -3.0F, -27.0F, 32.0F, 6.0F, 7.0F), ModelTransform.origin(-11.5F, -1.0F, 0.25F));
        right_arm.addChild("left_wing_finger", ModelPartBuilder.create()
                .uv(0, 0).cuboid(-90.0F, 0.0F, -2.0F, 90.0F, 0.0F, 90.0F, new Dilation(0.01F)), ModelTransform.origin(-61.0F, 0.0F, -25.0F));
        ModelPartData left_arm2 = upper_body.addChild("left_arm2", ModelPartBuilder.create().mirrored()
                .uv(324, 140).cuboid(-1.0F, -6.0F, -7.0F, 13.0F, 10.0F, 14.0F).mirrored(false).mirrored()
                .uv(144, 313).cuboid(12.0F, -4.0F, -6.0F, 24.0F, 8.0F, 10.0F).mirrored(false).mirrored()
                .uv(0, 90).cuboid(-11.0F, 0.0F, -20.0F, 72.0F, 0.0F, 60.0F, new Dilation(0.01F)).mirrored(false).mirrored()
                .uv(264, 140).cuboid(57.0F, -0.2F, -34.0F, 7.0F, 0.0F, 7.0F, new Dilation(0.01F)).mirrored(false).mirrored()
                .uv(330, 296).cuboid(29.0F, -3.0F, -20.0F, 7.0F, 6.0F, 14.0F).mirrored(false).mirrored()
                .uv(66, 307).cuboid(29.0F, -3.0F, -27.0F, 32.0F, 6.0F, 7.0F).mirrored(false), ModelTransform.origin(11.5F, -1.0F, 0.25F));
        left_arm2.addChild("right_wing_finger", ModelPartBuilder.create().mirrored()
                .uv(0, 0).cuboid(0.0F, 0.0F, -2.0F, 90.0F, 0.0F, 90.0F, new Dilation(0.01F)).mirrored(false), ModelTransform.origin(61.0F, 0.0F, -25.0F));
        ModelPartData neck = upper_body.addChild("neck", ModelPartBuilder.create()
                .uv(324, 197).cuboid(-4.0F, -8.5F, -11.0F, 8.0F, 17.0F, 11.0F, new Dilation(2.5F))
                .uv(173, 275).cuboid(0.0F, -17.5F, -11.0F, 0.0F, 9.0F, 10.0F, RIGHT_FACE), ModelTransform.origin(0.0F, 2.0F, -5.75F));
        ModelPartData neck_mid = neck.addChild("neck_mid", ModelPartBuilder.create()
                .uv(324, 197).cuboid(-4.0F, -8.5F, -11.0F, 8.0F, 17.0F, 11.0F, new Dilation(1.25F))
                .uv(183, 275).cuboid(0.0F, -15.5F, -11.0F, 0.0F, 9.0F, 10.0F, RIGHT_FACE), ModelTransform.origin(0.0F, 0.0F, -11.0F));
        ModelPartData neck_low = neck_mid.addChild("neck_low", ModelPartBuilder.create()
                .uv(0, 307).cuboid(-4.0F, -6.5F, -23.0F, 8.0F, 13.0F, 25.0F)
                .uv(187, 300).cuboid(0.0F, -8.5F, -23.0F, 0.0F, 2.0F, 11.0F, RIGHT_FACE), ModelTransform.origin(0.0F, 0.0F, -11.0F));
        ModelPartData neck_rise = neck_low.addChild("neck_rise", ModelPartBuilder.create()
                .uv(324, 197).cuboid(-4.0F, -10.0F, -6.0F, 8.0F, 17.0F, 11.0F)
                .uv(193, 291).cuboid(0.0F, -20.0F, 2.0F, 0.0F, 12.0F, 8.0F, RIGHT_FACE), ModelTransform.origin(0.0F, -0.5F, -28.0F));
        neck_rise.addChild("throat", ModelPartBuilder.create()
                .uv(120, 320).cuboid(-1.5F, -10.0F, -6.0F, 3.0F, 3.0F, 6.0F)
                .uv(146, 292).cuboid(-1.5F, -7.0F, -4.0F, 3.0F, 7.0F, 4.0F), ModelTransform.origin(0.0F, 0.0F, -6.0F));
        ModelPartData neck_top = neck_rise.addChild("neck_top", ModelPartBuilder.create()
                .uv(66, 320).cuboid(-4.0F, -5.0F, -13.5F, 8.0F, 10.0F, 19.0F)
                .uv(193, 265).cuboid(0.0F, -19.0F, -9.5F, 0.0F, 14.0F, 20.0F, RIGHT_FACE), ModelTransform.origin(0.0F, -15.0F, -0.5F));
        ModelPartData head = neck_top.addChild("head", ModelPartBuilder.create()
                .uv(120, 331).cuboid(-4.5F, -2.0F, -12.0F, 9.0F, 5.0F, 12.0F, new Dilation(0.001F))
                .uv(230, 341).cuboid(-3.5F, 3.0F, -9.0F, 7.0F, 6.0F, 9.0F)
                .uv(162, 331).cuboid(-2.5F, -1.0F, -24.0F, 5.0F, 6.0F, 12.0F)
                .uv(0, 345).cuboid(-2.0F, 5.0F, -24.0F, 4.0F, 1.0F, 12.0F)
                .uv(324, 225).cuboid(-2.5F, -1.0F, -28.0F, 5.0F, 4.0F, 4.0F)
                .uv(338, 231).cuboid(-2.0F, 3.0F, -28.0F, 4.0F, 1.0F, 4.0F)
                .uv(146, 303).cuboid(-2.5F, 0.0F, -31.0F, 5.0F, 4.0F, 3.0F, new Dilation(0.001F))
                .uv(140, 260).cuboid(-2.5F, 4.0F, -31.0F, 5.0F, 1.0F, 1.0F, new Dilation(0.001F))
                .uv(32, 345).cuboid(0.0F, -5.0F, -12.0F, 0.0F, 3.0F, 14.0F), ModelTransform.origin(0.0F, -4.0F, -11.5F));
        ModelPartData lower_jaw = head.addChild("lower_jaw", ModelPartBuilder.create()
                .uv(330, 316).cuboid(-4.5F, 0.0F, -12.0F, 9.0F, 6.0F, 12.0F, new Dilation(0.1F))
                .uv(342, 225).cuboid(-1.5F, 6.0F, -3.0F, 3.0F, 3.0F, 3.0F)
                .uv(330, 334).cuboid(-2.5F, 2.0F, -24.0F, 5.0F, 4.0F, 12.0F)
                .uv(196, 341).cuboid(-2.5F, 0.5F, -24.0F, 5.0F, 2.0F, 12.0F, new Dilation(0.02F))
                .uv(292, 140).cuboid(-2.5F, -0.5F, -30.0F, 5.0F, 2.0F, 6.0F, new Dilation(0.02F))
                .uv(262, 346).cuboid(-2.5F, 0.0F, -30.0F, 5.0F, 6.0F, 6.0F), ModelTransform.origin(0.0F, 3.0F, 0.0F));
        lower_jaw.addChild("beard", ModelPartBuilder.create()
                .uv(212, 313).cuboid(0.0F, -0.5F, -10.5F, 0.0F, 7.0F, 21.0F), ModelTransform.origin(0.0F, 6.5F, -14.5F));
        upper_body.addChild("seat", ModelPartBuilder.create(), ModelTransform.origin(0.0F, -9.0F, 6.0F));
        ModelPartData back_body = body.addChild("back_body", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 1.0F, -21.0F));
        back_body.addChild("hips", ModelPartBuilder.create()
                .uv(0, 247).cuboid(-8.5F, -12.0F, -18.0F, 17.0F, 24.0F, 36.0F), ModelTransform.origin(0.0F, 0.0F, 14.0F));
        ModelPartData tail = back_body.addChild("tail", ModelPartBuilder.create()
                .uv(264, 90).cuboid(-5.5F, -5.0F, 0.0F, 11.0F, 14.0F, 36.0F), ModelTransform.origin(0.0F, -5.0F, 32.0F));
        ModelPartData tail2 = tail.addChild("tail2", ModelPartBuilder.create()
                .uv(162, 150).cuboid(-3.5F, -1.0F, 0.0F, 7.0F, 10.0F, 74.0F), ModelTransform.origin(0.0F, -3.0F, 36.0F));
        tail2.addChild("tail_floof", ModelPartBuilder.create()
                .uv(0, 150).cuboid(5.0F, -20.0F, -29.0F, 0.0F, 16.0F, 81.0F), ModelTransform.origin(-5.0F, 11.0F, 29.0F));
        ModelPartData left_leg = back_body.addChild("left_leg", ModelPartBuilder.create().mirrored()
                .uv(106, 247).cuboid(-4.0F, -7.0F, -8.0F, 9.0F, 29.0F, 16.0F).mirrored(false), ModelTransform.origin(-9.0F, -1.0F, 21.0F));
        ModelPartData left_knee = left_leg.addChild("left_knee", ModelPartBuilder.create()
                .uv(324, 164).cuboid(-3.5F, -3.0F, -3.0F, 7.0F, 23.0F, 10.0F), ModelTransform.origin(0.5F, 19.0F, 5.0F));
        left_knee.addChild("left_foot", ModelPartBuilder.create()
                .uv(106, 292).cuboid(-4.5F, -2.0F, -9.0F, 9.0F, 4.0F, 11.0F)
                .uv(196, 331).cuboid(-4.5F, -2.0F, -13.0F, 2.0F, 2.0F, 4.0F)
                .uv(196, 331).cuboid(-1.0F, -2.0F, -13.0F, 2.0F, 2.0F, 4.0F)
                .uv(196, 331).cuboid(2.5F, -2.0F, -13.0F, 2.0F, 2.0F, 4.0F)
                .uv(254, 313).cuboid(-4.5F, 0.0F, -13.0F, 2.0F, 2.0F, 2.0F)
                .uv(254, 313).cuboid(-1.0F, 0.0F, -13.0F, 2.0F, 2.0F, 2.0F)
                .uv(254, 313).cuboid(2.5F, 0.0F, -13.0F, 2.0F, 2.0F, 2.0F), ModelTransform.origin(0.0F, 19.0F, 2.0F));
        ModelPartData right_leg = back_body.addChild("right_leg", ModelPartBuilder.create()
                .uv(106, 247).cuboid(-5.0F, -7.0F, -8.0F, 9.0F, 29.0F, 16.0F), ModelTransform.origin(9.0F, -1.0F, 21.0F));
        ModelPartData right_knee = right_leg.addChild("right_knee", ModelPartBuilder.create().mirrored()
                .uv(324, 164).cuboid(-3.5F, -3.0F, -3.0F, 7.0F, 23.0F, 10.0F).mirrored(false), ModelTransform.origin(-0.5F, 19.0F, 5.0F));
        right_knee.addChild("right_foot", ModelPartBuilder.create().mirrored()
                .uv(106, 292).cuboid(-4.5F, -2.0F, -9.0F, 9.0F, 4.0F, 11.0F).mirrored(false)
                .uv(196, 331).cuboid(-1.0F, -2.0F, -13.0F, 2.0F, 2.0F, 4.0F)
                .uv(196, 331).cuboid(2.5F, -2.0F, -13.0F, 2.0F, 2.0F, 4.0F)
                .uv(196, 331).cuboid(-4.5F, -2.0F, -13.0F, 2.0F, 2.0F, 4.0F)
                .uv(254, 313).cuboid(-4.5F, 0.0F, -13.0F, 2.0F, 2.0F, 2.0F)
                .uv(254, 313).cuboid(-1.0F, 0.0F, -13.0F, 2.0F, 2.0F, 2.0F)
                .uv(254, 313).cuboid(2.5F, 0.0F, -13.0F, 2.0F, 2.0F, 2.0F), ModelTransform.origin(0.0F, 19.0F, 2.0F));
        return TexturedModelData.of(data, 512, 512);
    }
}
