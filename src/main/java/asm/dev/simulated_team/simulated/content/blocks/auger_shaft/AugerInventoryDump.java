package asm.dev.simulated_team.simulated.content.blocks.auger_shaft;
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
public class AugerInventoryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerInventory", null, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", null);

classWriter.visitSource("AugerInventory.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "be", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlockEntity;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlockEntity;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 64);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "<init>", "(I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerInventory", "be", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlockEntity;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(12, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerInventory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlockEntity;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;)Z", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerInventory;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5431", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerInventory", "be", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlockEntity;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlockEntity", "notifyUpdate", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(22, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerInventory;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
