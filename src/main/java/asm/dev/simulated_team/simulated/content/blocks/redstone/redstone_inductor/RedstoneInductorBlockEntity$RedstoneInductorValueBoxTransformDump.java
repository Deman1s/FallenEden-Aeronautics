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
public class RedstoneInductorBlockEntity$RedstoneInductorValueBoxTransformDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity$RedstoneInductorValueBoxTransform", null, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform", null);

classWriter.visitSource("RedstoneInductorBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity$RedstoneInductorValueBoxTransform", "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity", "RedstoneInductorValueBoxTransform", ACC_PRIVATE | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(170, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity$RedstoneInductorValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLocalOffset", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(172, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitLdcInsn(Double.valueOf("0.34375"));
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(8, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "rotate", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_4587;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(176, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12481", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/AngleHelper", "horizontalAngle", "(Lnet/minecraft/class_2350;)F", false);
methodVisitor.visitLdcInsn(Float.valueOf("180.0"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(177, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/transform/TransformStack", "of", "(Lnet/minecraft/class_4587;)Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", true);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateYDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/engine_room/flywheel/lib/transform/PoseTransformStack");
methodVisitor.visitLdcInsn(Float.valueOf("90.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateXDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(178, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getScale", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitLdcInsn(Float.valueOf("0.5"));
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlockEntity$RedstoneInductorValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
