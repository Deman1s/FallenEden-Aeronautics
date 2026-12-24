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
public class LinkedTypewriterMenuImpl$GhostSlotHandlerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler", null, "com/simibubi/create/foundation/transfer/item/SlotItemHandler", null);

classWriter.visitSource("LinkedTypewriterMenuImpl.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler", "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "GhostSlotHandler", ACC_PRIVATE);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;Lcom/simibubi/create/foundation/transfer/item/IItemHandler;III)V", null, null);
methodVisitor.visitParameter(null, ACC_FINAL | ACC_SYNTHETIC);
methodVisitor.visitParameter("itemHandler", ACC_FINAL);
methodVisitor.visitParameter("index", ACC_FINAL);
methodVisitor.visitParameter("xPosition", ACC_FINAL);
methodVisitor.visitParameter("yPosition", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler", "this$0", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/transfer/item/SlotItemHandler", "<init>", "(Lcom/simibubi/create/foundation/transfer/item/IItemHandler;III)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("itemHandler", "Lcom/simibubi/create/foundation/transfer/item/IItemHandler;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("index", "I", null, label0, label3, 3);
methodVisitor.visitLocalVariable("xPosition", "I", null, label0, label3, 4);
methodVisitor.visitLocalVariable("yPosition", "I", null, label0, label3, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_55059", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_7682", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler", "this$0", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "slotsActive", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl$GhostSlotHandler;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
