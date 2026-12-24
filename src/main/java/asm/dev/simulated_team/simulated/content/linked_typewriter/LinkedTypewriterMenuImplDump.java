package asm.dev.simulated_team.simulated.content.linked_typewriter;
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
public class LinkedTypewriterMenuImplDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", null, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon", null);

classWriter.visitSource("LinkedTypewriterMenuImpl.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler", "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "GhostSlotHandler", ACC_PRIVATE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)V", "(Lnet/minecraft/class_3917<*>;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)V", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("inv", 0);
methodVisitor.visitParameter("extraData", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon", "<init>", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_3917;", "Lnet/minecraft/class_3917<*>;", label0, label2, 1);
methodVisitor.visitLocalVariable("id", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("inv", "Lnet/minecraft/class_1661;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("extraData", "Lnet/minecraft/class_9129;", null, label0, label2, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;)V", "(Lnet/minecraft/class_3917<*>;ILnet/minecraft/class_1661;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;)V", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("inv", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon", "<init>", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_3917;", "Lnet/minecraft/class_3917<*>;", label0, label2, 1);
methodVisitor.visitLocalVariable("id", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("inv", "Lnet/minecraft/class_1661;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;", null, label0, label2, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "createGhostInventory", "()Lcom/simibubi/create/foundation/transfer/item/ItemStackHandler;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/transfer/item/ItemStackHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/transfer/item/ItemStackHandler", "<init>", "(I)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "addSlots", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 38);
methodVisitor.visitIntInsn(BIPUSH, 59);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "addPlayerSlots", "(II)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(ICONST_2);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(29, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "ghostInventory", "Lcom/simibubi/create/foundation/transfer/item/ItemStackHandler;");
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIntInsn(BIPUSH, 105);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler", "<init>", "(Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;Lcom/simibubi/create/foundation/transfer/item/IItemHandler;III)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "method_7621", "(Lnet/minecraft/class_1735;)Lnet/minecraft/class_1735;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(28, label5);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("i", "I", null, label2, label3, 1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;", null, label0, label6, 0);
methodVisitor.visitMaxs(9, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
