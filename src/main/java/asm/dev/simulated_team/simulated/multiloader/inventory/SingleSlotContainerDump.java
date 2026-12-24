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
public class SingleSlotContainerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer" });

classWriter.visitSource("SingleSlotContainer.java", null);

classWriter.visitInnerClass("net/minecraft/class_7225$class_7874", "net/minecraft/class_7225", "class_7874", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxStackSize", "I", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(I)V", null, null);
methodVisitor.visitParameter("maxStackSize", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "maxStackSize", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(18, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_8037", "Lnet/minecraft/class_1799;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8162", "Lnet/minecraft/class_1792;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "<init>", "(ILnet/minecraft/class_1799;Lnet/minecraft/class_1792;Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(19, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("maxStackSize", "I", null, label0, label4, 1);
methodVisitor.visitMaxs(7, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "insertGeneral", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;IZ)I", null, null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("amountToInsert", 0);
methodVisitor.visitParameter("simulate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "commonInsert", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;IZ)I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("item", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("amountToInsert", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("simulate", "Z", null, label0, label1, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "insertSlot", "(Lnet/minecraft/class_1799;IZ)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("simulate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper", "generateFromStack", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7947", "()I", false);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "commonInsert", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;IZ)I", false);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFLE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7972", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7934", "(I)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(32, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(34, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("copied", "Lnet/minecraft/class_1799;", null, label4, label2, 5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("slot", "I", null, label0, label6, 2);
methodVisitor.visitLocalVariable("simulate", "Z", null, label0, label6, 3);
methodVisitor.visitLocalVariable("inserted", "I", null, label1, label6, 4);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "extractGeneral", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;IZ)I", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("amountToExtract", 0);
methodVisitor.visitParameter("simulate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "commonExtract", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;IZ)I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("amountToExtract", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("simulate", "Z", null, label0, label1, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "extractSlot", "(IIZ)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitParameter("index", 0);
methodVisitor.visitParameter("amountToExtract", 0);
methodVisitor.visitParameter("simulate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_8037", "Lnet/minecraft/class_1799;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "getStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7972", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(49, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper", "generateFromStack", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "commonExtract", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;IZ)I", false);
methodVisitor.visitInsn(I2L);
methodVisitor.visitVarInsn(LSTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(50, label4);
methodVisitor.visitVarInsn(LLOAD, 5);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LCMP);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFLE, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(51, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(LLOAD, 5);
methodVisitor.visitInsn(L2I);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7939", "(I)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(52, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(54, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_1799", Opcodes.LONG}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_8037", "Lnet/minecraft/class_1799;");
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("newStack", "Lnet/minecraft/class_1799;", null, label3, label8, 4);
methodVisitor.visitLocalVariable("extracted", "J", null, label4, label8, 5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("index", "I", null, label0, label8, 1);
methodVisitor.visitLocalVariable("amountToExtract", "I", null, label0, label8, 2);
methodVisitor.visitLocalVariable("simulate", "Z", null, label0, label8, 3);
methodVisitor.visitMaxs(5, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getInventoryAsList", "()Ljava/util/List;", "()Ljava/util/List<Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/List", "of", "(Ljava/lang/Object;)Ljava/util/List;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPopulatedSlots", "()Ljava/util/Set;", "()Ljava/util/Set<Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "isEmpty", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Set", "of", "(Ljava/lang/Object;)Ljava/util/Set;", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/util/HashSet");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashSet", "<init>", "()V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/util/Set"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "write", "(Lnet/minecraft/class_7225$class_7874;)Lnet/minecraft/class_2487;", null, null);
methodVisitor.visitParameter("provider", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "write", "(Lnet/minecraft/class_7225$class_7874;)Lnet/minecraft/class_2487;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_7225$class_7874;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "read", "(Lnet/minecraft/class_7225$class_7874;Lnet/minecraft/class_2487;)V", null, null);
methodVisitor.visitParameter("provider", 0);
methodVisitor.visitParameter("nbt", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "read", "(Lnet/minecraft/class_7225$class_7874;Lnet/minecraft/class_2487;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(77, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_7225$class_7874;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("nbt", "Lnet/minecraft/class_2487;", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5439", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;)Z", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("info", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;)Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5442", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(93, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "isEmpty", "()Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5438", "(I)Lnet/minecraft/class_1799;", null, null);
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
methodVisitor.visitLineNumber(99, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_8037", "Lnet/minecraft/class_1799;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "getStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_1799"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("slot", "I", null, label0, label3, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5447", "(ILnet/minecraft/class_1799;)V", null, null);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitParameter("stack", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(104, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(105, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "setStack", "(Lnet/minecraft/class_1799;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(107, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("slot", "I", null, label0, label3, 1);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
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
methodVisitor.visitLineNumber(111, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "method_5431", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(112, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("oldSlotStack", "Lnet/minecraft/class_1799;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("newSlotStack", "Lnet/minecraft/class_1799;", null, label0, label2, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5444", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(116, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "maxStackSize", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5448", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "clear", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(122, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5431", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(126, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", null, label0, label1, 0);
methodVisitor.visitMaxs(0, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
