package asm.dev.simulated_team.simulated.content.blocks.portable_engine;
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
public class PortableEngineInventoryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineInventory", null, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", null);

classWriter.visitSource("PortableEngineInventory.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "be", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineBlockEntity;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineBlockEntity;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 64);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "<init>", "(I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineInventory", "be", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineBlockEntity;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(13, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineInventory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineBlockEntity;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;)Z", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimItemService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimItemService;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper", "type", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792", "method_7854", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimItemService", "getBurnTime", "(Lnet/minecraft/class_1799;)I", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFLE, label1);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineInventory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5431", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineInventory", "be", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineBlockEntity;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineBlockEntity", "notifyUpdate", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/portable_engine/PortableEngineInventory;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
