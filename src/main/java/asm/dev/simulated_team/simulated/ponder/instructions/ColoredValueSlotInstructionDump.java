package asm.dev.simulated_team.simulated.ponder.instructions;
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
public class ColoredValueSlotInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/ColoredValueSlotInstruction", null, "net/createmod/ponder/foundation/instruction/PonderInstruction", null);

classWriter.visitSource("ColoredValueSlotInstruction.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_243;Lnet/createmod/ponder/api/PonderPalette;I)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("side", 0);
methodVisitor.visitParameter("rotation", 0);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("duration", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/PonderInstruction", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(14, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("-0.0234375"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1019", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(15, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "axisAlingedPlaneOf", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.0859375"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(16, label3);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_238");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_238", "<init>", "(Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(17, label4);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_1009", "(DDD)Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(18, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/ponder/instructions/OBBOutlineInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/OBBOutlineInstruction", "<init>", "(Lnet/minecraft/class_238;Lnet/minecraft/class_243;ZLnet/createmod/ponder/api/PonderPalette;Ljava/lang/String;I)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", true);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(19, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ColoredValueSlotInstruction;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_243;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("side", "Lnet/minecraft/class_2350;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("rotation", "Lnet/minecraft/class_243;", null, label0, label7, 4);
methodVisitor.visitLocalVariable("color", "Lnet/createmod/ponder/api/PonderPalette;", null, label0, label7, 5);
methodVisitor.visitLocalVariable("duration", "I", null, label0, label7, 6);
methodVisitor.visitLocalVariable("vec", "Lnet/minecraft/class_243;", null, label2, label7, 7);
methodVisitor.visitLocalVariable("expands", "Lnet/minecraft/class_243;", null, label3, label7, 8);
methodVisitor.visitLocalVariable("point", "Lnet/minecraft/class_238;", null, label4, label7, 9);
methodVisitor.visitLocalVariable("expanded", "Lnet/minecraft/class_238;", null, label5, label7, 10);
methodVisitor.visitMaxs(9, 11);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isComplete", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ColoredValueSlotInstruction;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ColoredValueSlotInstruction;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
