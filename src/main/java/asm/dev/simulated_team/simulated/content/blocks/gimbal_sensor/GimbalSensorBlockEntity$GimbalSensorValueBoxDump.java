package asm.dev.simulated_team.simulated.content.blocks.gimbal_sensor;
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
public class GimbalSensorBlockEntity$GimbalSensorValueBoxDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", null, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", null);

classWriter.visitSource("GimbalSensorBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity");

classWriter.visitInnerClass("com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform", "Sided", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity", "GimbalSensorValueBox", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorScrollValueBehaviour", "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity", "GimbalSensorScrollValueBehaviour", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

{
fieldVisitor = classWriter.visitField(0, "be", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(541, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(542, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", "be", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(543, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fromSide", "(Lnet/minecraft/class_2350;)Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided;", null, null);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(546, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", "direction", "Lnet/minecraft/class_2350;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(547, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", "be", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity", "axisBehaviour", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorScrollValueBehaviour;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorScrollValueBehaviour", "lastSide", "Lnet/minecraft/class_2350;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(548, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "isSideActive", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(552, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlock", "HORIZONTAL_AXIS", "Lnet/minecraft/class_2769;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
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
methodVisitor.visitVarInsn(ISTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(553, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350$class_2351", "method_10179", "()Z", false);
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("a", "Z", null, label3, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getSouthLocation", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(557, label0);
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "voxelSpace", "(DDD)Lnet/minecraft/class_243;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox;", null, label0, label1, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "testHit", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_243;)Z", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("localHit", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(561, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", "getLocalOffset", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(562, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ICONST_0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_243"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1022", "(Lnet/minecraft/class_243;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox", "scale", "F");
methodVisitor.visitLdcInsn(Float.valueOf("1.5"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCMPG);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFGE, label4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity$GimbalSensorValueBox;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1936;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("localHit", "Lnet/minecraft/class_243;", null, label0, label5, 4);
methodVisitor.visitLocalVariable("offset", "Lnet/minecraft/class_243;", null, label1, label5, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
