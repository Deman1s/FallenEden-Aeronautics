package asm.dev.simulated_team.simulated.multiloader.inventory;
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
public class AbstractContainerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/multiloader/inventory/NBTSerializable", "net/minecraft/class_1263" });

classWriter.visitSource("AbstractContainer.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "commonInsert", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;IZ)I", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("insertAmount", 0);
methodVisitor.visitParameter("simulate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "insertStack", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;IZ)I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("insertAmount", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("simulate", "Z", null, label0, label1, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "commonExtract", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;IZ)I", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("extractAmount", 0);
methodVisitor.visitParameter("simulate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "extractStack", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;IZ)I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("extractAmount", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("simulate", "Z", null, label0, label1, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "insertGeneral", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;IZ)I", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "insertSlot", "(Lnet/minecraft/class_1799;IZ)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "extractGeneral", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;IZ)I", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "extractSlot", "(IIZ)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;)Z", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canExtractFromSlot", "(Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;)Z", null, null);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "populateFields", "(Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;)V", null, null);
methodVisitor.visitParameter("containerSlot", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("containerSlot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onStackItemChange", "(Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)V", null, null);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("oldSlotStack", 0);
methodVisitor.visitParameter("newSlotStack", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("oldSlotStack", "Lnet/minecraft/class_1799;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("newSlotStack", "Lnet/minecraft/class_1799;", null, label0, label1, 3);
methodVisitor.visitMaxs(0, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5434", "(II)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("amount", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer", "method_5438", "(I)Lnet/minecraft/class_1799;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(44, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7971", "(I)Lnet/minecraft/class_1799;", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("slot", "I", null, label0, label2, 1);
methodVisitor.visitLocalVariable("amount", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1799;", null, label1, label2, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5441", "(I)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitParameter("slot", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer", "method_5438", "(I)Lnet/minecraft/class_1799;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_8037", "Lnet/minecraft/class_1799;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer", "method_5447", "(ILnet/minecraft/class_1799;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(51, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("slot", "I", null, label0, label3, 1);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1799;", null, label1, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5443", "(Lnet/minecraft/class_1657;)Z", null, null);
methodVisitor.visitParameter("player", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5439", "()I", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5444", "()I", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5442", "()Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5438", "(I)Lnet/minecraft/class_1799;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5447", "(ILnet/minecraft/class_1799;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getInventoryAsList", "()Ljava/util/List;", "()Ljava/util/List<Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getPopulatedSlots", "()Ljava/util/Set;", "()Ljava/util/Set<Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5448", "()V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_5431", "()V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
