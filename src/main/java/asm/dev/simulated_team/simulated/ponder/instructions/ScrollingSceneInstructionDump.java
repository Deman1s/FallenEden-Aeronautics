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
public class ScrollingSceneInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/ScrollingSceneInstruction", null, "net/createmod/ponder/foundation/instruction/PonderInstruction", null);

classWriter.visitSource("ScrollingSceneInstruction.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;Z)V", null, null);
methodVisitor.visitParameter("scrollingScene", 0);
methodVisitor.visitParameter("moveCloseToFar", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/PonderInstruction", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "directionTravelling", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundLength", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_35862", "(I)Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(12, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(15, label3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "()Lnet/createmod/ponder/api/element/ElementLink;", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/simulated_team/simulated/ponder/instructions/ScrollingSceneInstruction", "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", Opcodes.INTEGER, "net/minecraft/class_243"}, 1, new Object[] {"com/simibubi/create/foundation/ponder/CreateSceneBuilder"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "()Lnet/createmod/ponder/api/element/ElementLink;", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/simulated_team/simulated/ponder/instructions/ScrollingSceneInstruction", "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", Opcodes.INTEGER, "net/minecraft/class_243"}, 2, new Object[] {"com/simibubi/create/foundation/ponder/CreateSceneBuilder", "net/createmod/ponder/api/element/ElementLink"});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("-2.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/SmoothMovementUtils", "linear", "()Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(14, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "move", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(13, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(18, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(20, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "()Lnet/createmod/ponder/api/element/ElementLink;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/SmoothMovementUtils", "linear", "()Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "move", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(19, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(22, label11);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(24, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "()Lnet/createmod/ponder/api/element/ElementLink;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/SmoothMovementUtils", "linear", "()Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "move", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(23, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(26, label14);
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ScrollingSceneInstruction;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("scrollingScene", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label15, 1);
methodVisitor.visitLocalVariable("moveCloseToFar", "Z", null, label0, label15, 2);
methodVisitor.visitLocalVariable("movement", "Lnet/minecraft/class_243;", null, label2, label15, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isComplete", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ScrollingSceneInstruction;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ScrollingSceneInstruction;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
