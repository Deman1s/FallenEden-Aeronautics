package asm.dev.simulated_team.simulated.content.blocks.redstone.redstone_accumulator;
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
public class RedstoneAccumulatorRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "Lcom/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer<Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;>;", "com/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer", null);

classWriter.visitSource("RedstoneAccumulatorRenderer.java", null);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_293$class_5596", "net/minecraft/class_293", "class_5596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4688", "net/minecraft/class_1921", "class_4688", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4688$class_4689", "net/minecraft/class_1921$class_4688", "class_4689", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4676", "net/minecraft/class_4668", "class_4676", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_5942", "net/minecraft/class_4668", "class_5942", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4683", "net/minecraft/class_4668", "class_4683", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_5939", "net/minecraft/class_4668", "class_5939", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4687", "net/minecraft/class_1921", "class_4687", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "SHADER_NAME", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "DIODE_RENDER_TYPE", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_5614$class_5615;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("buffer", 0);
methodVisitor.visitParameter("light", 0);
methodVisitor.visitParameter("overlay", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "REDSTONE_ACCUMULATOR_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/render/CachedBuffers", "partial", "(Ldev/engine_room/flywheel/lib/model/baked/PartialModel;Lnet/minecraft/class_2680;)Lnet/createmod/catnip/render/SuperByteBuffer;", false);
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "getLitAmount", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;F)I", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "color", "(IIII)Lnet/createmod/catnip/render/SuperByteBuffer;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(47, label3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "light", "(I)Lnet/createmod/catnip/render/SuperByteBuffer;", true);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(48, label4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "translate", "(DDD)Ldev/engine_room/flywheel/lib/transform/Translate;", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(49, label5);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/AngleHelper", "horizontalAngle", "(Lnet/minecraft/class_2350;)F", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "rotateYDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/render/SuperByteBuffer");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "pushPose", "()Ldev/engine_room/flywheel/lib/transform/TransformStack;", true);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(50, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "DIODE_RENDER_TYPE", "Lnet/minecraft/class_1921;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4597", "getBuffer", "(Lnet/minecraft/class_1921;)Lnet/minecraft/class_4588;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/render/SuperByteBuffer", "renderInto", "(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(51, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label8, 2);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_4587;", null, label0, label8, 3);
methodVisitor.visitLocalVariable("buffer", "Lnet/minecraft/class_4597;", null, label0, label8, 4);
methodVisitor.visitLocalVariable("light", "I", null, label0, label8, 5);
methodVisitor.visitLocalVariable("overlay", "I", null, label0, label8, 6);
methodVisitor.visitLocalVariable("render", "Lnet/createmod/catnip/render/SuperByteBuffer;", null, label2, label8, 7);
methodVisitor.visitLocalVariable("facing", "Lnet/minecraft/class_2350;", null, label3, label8, 8);
methodVisitor.visitMaxs(7, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "getLitAmount", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;F)I", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity", "lerpedState", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "(F)F", false);
methodVisitor.visitVarInsn(FSTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitLdcInsn(Float.valueOf("15.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitLdcInsn(Double.valueOf("1.5"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "pow", "(DD)D", false);
methodVisitor.visitInsn(D2F);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(56, label2);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitLdcInsn(Float.valueOf("255.0"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("255.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15363", "(FFF)F", false);
methodVisitor.visitInsn(F2I);
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label3, 2);
methodVisitor.visitLocalVariable("state", "F", null, label1, label3, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "renderSafe", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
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
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(7, 7);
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
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitLdcInsn("redstone_accumulator/diode");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "SHADER_NAME", "Lnet/minecraft/class_2960;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitLdcInsn("redstone_accumulator_diode");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1590", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitLdcInsn(Integer.valueOf(131072));
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(31, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21383", "Lnet/minecraft/class_4668$class_4676;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(32, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23608", "(Lnet/minecraft/class_4668$class_4676;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_29445", "Lnet/minecraft/class_4668$class_5942;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(33, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21376", "Lnet/minecraft/class_4668$class_4683;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(34, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "SHADER_NAME", "Lnet/minecraft/class_2960;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(35, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(36, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(24, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/redstone_accumulator/RedstoneAccumulatorRenderer", "DIODE_RENDER_TYPE", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(8, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
