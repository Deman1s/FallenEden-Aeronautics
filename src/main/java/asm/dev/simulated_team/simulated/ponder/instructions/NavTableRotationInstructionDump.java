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
public class NavTableRotationInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", null, "net/createmod/ponder/foundation/instruction/TickingInstruction", null);

classWriter.visitSource("NavTableRotationInstruction.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "location", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "ticks", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "angle", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "initialAngle", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "progress", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "element", "Lnet/createmod/ponder/api/element/WorldSectionElement;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2338;II)V", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("angle", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "<init>", "(ZI)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "location", "Lnet/minecraft/class_2338;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "angle", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(22, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "ticks", "I");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("angle", "I", null, label0, label5, 2);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label5, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "progress", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getWorld", "()Lnet/createmod/ponder/api/level/PonderLevel;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "location", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/api/level/PonderLevel", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(29, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "lerpedAngleDegrees", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "()F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "initialAngle", "F");
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("nbe", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label4, label3, 2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label5, 1);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "progress", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "progress", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "progress", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "ticks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitVarInsn(FSTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(37, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getWorld", "()Lnet/createmod/ponder/api/level/PonderLevel;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(38, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "location", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/api/level/PonderLevel", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(39, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "initialAngle", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction", "angle", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(FADD);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "forceCurrentAngle", "(F)V", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(41, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.FLOAT, "net/createmod/ponder/api/level/PonderLevel"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("nbe", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label6, label5, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/NavTableRotationInstruction;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("lerpedValue", "F", null, label3, label7, 2);
methodVisitor.visitLocalVariable("level", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label4, label7, 3);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
