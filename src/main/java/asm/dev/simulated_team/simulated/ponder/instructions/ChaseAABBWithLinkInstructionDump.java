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
public class ChaseAABBWithLinkInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", null, "net/createmod/ponder/foundation/instruction/TickingInstruction", null);

classWriter.visitSource("ChaseAABBWithLinkInstruction.java", null);

classWriter.visitInnerClass("net/createmod/catnip/outliner/Outline$OutlineParams", "net/createmod/catnip/outliner/Outline", "OutlineParams", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "elementLink", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "element", "Lnet/createmod/ponder/api/element/WorldSectionElement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "bb", "Lnet/minecraft/class_238;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "slot", "Ljava/lang/Object;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED | ACC_FINAL, "color", "Lnet/createmod/ponder/api/PonderPalette;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "timeShift", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "previousOffset", "Lnet/minecraft/class_243;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/createmod/ponder/api/PonderPalette;Ljava/lang/Object;Lnet/minecraft/class_238;ID)V", "(Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/createmod/ponder/api/PonderPalette;Ljava/lang/Object;Lnet/minecraft/class_238;ID)V", null);
methodVisitor.visitParameter("elementLink", 0);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("bb", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("timeShift", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "<init>", "(ZI)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "elementLink", "Lnet/createmod/ponder/api/element/ElementLink;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "color", "Lnet/createmod/ponder/api/PonderPalette;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(25, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "slot", "Ljava/lang/Object;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(26, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "bb", "Lnet/minecraft/class_238;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(27, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "timeShift", "D");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(28, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("elementLink", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label7, 1);
methodVisitor.visitLocalVariable("color", "Lnet/createmod/ponder/api/PonderPalette;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("slot", "Ljava/lang/Object;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label0, label7, 4);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label7, 5);
methodVisitor.visitLocalVariable("timeShift", "D", null, label0, label7, 6);
methodVisitor.visitMaxs(3, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_FINAL, "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "elementLink", "Lnet/createmod/ponder/api/element/ElementLink;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "resolve", "(Lnet/createmod/ponder/api/element/ElementLink;)Lnet/createmod/ponder/api/element/PonderElement;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/ponder/api/element/WorldSectionElement");
methodVisitor.visitLdcInsn("elementLink");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/ponder/api/element/WorldSectionElement");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "element", "Lnet/createmod/ponder/api/element/WorldSectionElement;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "element", "Lnet/createmod/ponder/api/element/WorldSectionElement;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "getAnimatedOffset", "()Lnet/minecraft/class_243;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "previousOffset", "Lnet/minecraft/class_243;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label4, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "element", "Lnet/createmod/ponder/api/element/WorldSectionElement;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "getAnimatedOffset", "()Lnet/minecraft/class_243;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(39, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "previousOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "timeShift", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_35590", "(Lnet/minecraft/class_243;D)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(40, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "previousOffset", "Lnet/minecraft/class_243;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(41, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "bb", "Lnet/minecraft/class_238;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_997", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(42, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getOutliner", "()Lnet/createmod/catnip/outliner/Outliner;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "slot", "Ljava/lang/Object;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/outliner/Outliner", "chaseAABB", "(Ljava/lang/Object;Lnet/minecraft/class_238;)Lnet/createmod/catnip/outliner/Outline$OutlineParams;", false);
methodVisitor.visitLdcInsn(Float.valueOf("0.0625"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/outliner/Outline$OutlineParams", "lineWidth", "(F)Lnet/createmod/catnip/outliner/Outline$OutlineParams;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction", "color", "Lnet/createmod/ponder/api/PonderPalette;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/api/PonderPalette", "getColor", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/outliner/Outline$OutlineParams", "colored", "(I)Lnet/createmod/catnip/outliner/Outline$OutlineParams;", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(43, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/ChaseAABBWithLinkInstruction;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("offset", "Lnet/minecraft/class_243;", null, label2, label7, 2);
methodVisitor.visitLocalVariable("shiftedOffset", "Lnet/minecraft/class_243;", null, label3, label7, 3);
methodVisitor.visitLocalVariable("offsetBB", "Lnet/minecraft/class_238;", null, label5, label7, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
