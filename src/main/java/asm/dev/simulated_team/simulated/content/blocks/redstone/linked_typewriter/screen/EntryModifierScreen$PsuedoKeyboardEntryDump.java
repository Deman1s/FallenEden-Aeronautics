package asm.dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;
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
public class EntryModifierScreen$PsuedoKeyboardEntryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", null, "java/lang/Object", null);

classWriter.visitSource("EntryModifierScreen.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "PsuedoKeyboardEntry", ACC_PUBLIC);

classWriter.visitInnerClass("com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler", "Frequency", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries", "KeyboardEntry", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "glfwKeyCode", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;)V", null, null);
methodVisitor.visitParameter("this$0", ACC_FINAL | ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(133, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(134, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_M1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "glfwKeyCode", "I");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "keyCode", "(I)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, null);
methodVisitor.visitParameter("newCode", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "glfwKeyCode", "I");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(140, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("newCode", "I", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "first", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, null);
methodVisitor.visitParameter("newFrequency", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(144, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(145, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("newFrequency", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "second", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, null);
methodVisitor.visitParameter("newFrequency", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(150, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("newFrequency", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "finishModifications", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(154, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "glfwKeyCode", "I");
methodVisitor.visitInsn(ICONST_M1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(155, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "parentScreen", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen", "method_17577", "()Lnet/minecraft/class_1703;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon", "ghostInventory", "Lcom/simibubi/create/foundation/transfer/item/ItemStackHandler;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/transfer/item/ItemStackHandler", "getStackInSlot", "(I)Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "of", "(Lnet/minecraft/class_1799;)Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "first", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(156, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "parentScreen", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen", "method_17577", "()Lnet/minecraft/class_1703;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon", "ghostInventory", "Lcom/simibubi/create/foundation/transfer/item/ItemStackHandler;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/transfer/item/ItemStackHandler", "getStackInSlot", "(I)Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "of", "(Lnet/minecraft/class_1799;)Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "second", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(157, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "psuedoEntry", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "psuedoEntry", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "psuedoEntry", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "glfwKeyCode", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "parentScreen", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen", "clientBe", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(161, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "<init>", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;ILnet/minecraft/class_2338;)V", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(163, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "finishedEntryCallback", "Ljava/util/function/Consumer;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Consumer", "accept", "(Ljava/lang/Object;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(164, label7);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(165, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "finishWithoutEntry", "()V", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(168, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry", "this$0", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen", "disable", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(169, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("entry", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label6, label7, 1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/EntryModifierScreen$PsuedoKeyboardEntry;", null, label0, label10, 0);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
