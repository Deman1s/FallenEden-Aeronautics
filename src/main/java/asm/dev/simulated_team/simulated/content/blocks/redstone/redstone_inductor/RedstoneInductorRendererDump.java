package asm.dev.simulated_team.simulated.content.blocks.redstone.redstone_inductor;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.ConstantDynamic;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.RecordComponentVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.TypePath;
public class RedstoneInductorRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer", "Lcom/simibubi/create/foundation/blockEntity/renderer/SafeBlockEntityRenderer<Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;>;", "com/simibubi/create/foundation/blockEntity/renderer/SafeBlockEntityRenderer", null);

classWriter.visitSource("RedstoneInductorRenderer.java", null);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/renderer/SafeBlockEntityRenderer", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_5614$class_5615;", null, label0, label2, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("buffer", 0);
methodVisitor.visitParameter("light", 0);
methodVisitor.visitParameter("overlay", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity", "method_10997", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(ICONST_0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(29, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer", "getOverlayBuffer", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;)Lnet/createmod/catnip/render/SuperByteBuffer;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer", "getColor", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;F)I", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "color", "(I)Lnet/createmod/catnip/render/SuperByteBuffer;", true);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "light", "(I)Lnet/createmod/catnip/render/SuperByteBuffer;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12481", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "translate", "(DDD)Ldev/engine_room/flywheel/lib/transform/Translate;", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(32, label5);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/AngleHelper", "horizontalAngle", "(Lnet/minecraft/class_2350;)F", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "rotateYDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/render/SuperByteBuffer");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "pushPose", "()Ldev/engine_room/flywheel/lib/transform/TransformStack;", true);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(33, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_23581", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4597", "getBuffer", "(Lnet/minecraft/class_1921;)Lnet/minecraft/class_4588;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "renderInto", "(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;)V", true);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("render", "Lnet/createmod/catnip/render/SuperByteBuffer;", null, label3, label1, 7);
methodVisitor.visitLocalVariable("facing", "Lnet/minecraft/class_2350;", null, label4, label1, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label7, 2);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_4587;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("buffer", "Lnet/minecraft/class_4597;", null, label0, label7, 4);
methodVisitor.visitLocalVariable("light", "I", null, label0, label7, 5);
methodVisitor.visitLocalVariable("overlay", "I", null, label0, label7, 6);
methodVisitor.visitMaxs(7, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getColor", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;F)I", null, null);
methodVisitor.visitParameter("te", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity", "lerpedState", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "(F)F", false);
methodVisitor.visitVarInsn(FSTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitLdcInsn(Float.valueOf("15.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimColors", "redstone", "(F)I", false);
methodVisitor.visitInsn(IRETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("te", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label2, 2);
methodVisitor.visitLocalVariable("state", "F", null, label1, label2, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getOverlayBuffer", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;)Lnet/createmod/catnip/render/SuperByteBuffer;", null, null);
methodVisitor.visitParameter("te", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "REDSTONE_INDUCTOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/render/CachedBuffers", "partial", "(Ldev/engine_room/flywheel/lib/model/baked/PartialModel;Lnet/minecraft/class_2680;)Lnet/createmod/catnip/render/SuperByteBuffer;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("te", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "renderSafe", "(Lnet/minecraft/class_2586;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer", "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
