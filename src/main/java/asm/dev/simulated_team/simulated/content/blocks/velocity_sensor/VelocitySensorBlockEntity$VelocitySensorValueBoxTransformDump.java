package asm.dev.simulated_team.simulated.content.blocks.velocity_sensor;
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
public class VelocitySensorBlockEntity$VelocitySensorValueBoxTransformDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity$VelocitySensorValueBoxTransform", null, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", null);

classWriter.visitSource("VelocitySensorBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity");

classWriter.visitInnerClass("com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform", "Sided", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity$VelocitySensorValueBoxTransform", "dev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity", "VelocitySensorValueBoxTransform", ACC_PRIVATE | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(223, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity$VelocitySensorValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getSouthLocation", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(225, label0);
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("12.8"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "voxelSpace", "(DDD)Lnet/minecraft/class_243;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity$VelocitySensorValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getScale", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(229, label0);
methodVisitor.visitLdcInsn(Float.valueOf("0.35"));
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity$VelocitySensorValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "isSideActive", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(233, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock", "getAxis", "(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/velocity_sensor/VelocitySensorBlockEntity$VelocitySensorValueBoxTransform;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
