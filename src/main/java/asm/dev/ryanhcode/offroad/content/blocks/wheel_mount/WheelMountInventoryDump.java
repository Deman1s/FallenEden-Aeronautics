package asm.dev.ryanhcode.offroad.content.blocks.wheel_mount;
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
public class WheelMountInventoryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory", null, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", null);

classWriter.visitSource("WheelMountInventory.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "be", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "suppressUpdate", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer", "<init>", "(I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(10, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory", "suppressUpdate", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(14, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory", "be", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(15, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("be", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;", null, label0, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canInsertItem", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;)Z", null, null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper", "generateFromInfo", "(Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57824", "(Lnet/minecraft/class_9331;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/offroad/content/components/TireLike"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("item", "Ldev/simulated_team/simulated/multiloader/inventory/ItemInfoWrapper;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("tireLike", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label1, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5431", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory", "suppressUpdate", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory", "be", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity", "notifyUpdate", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountInventory;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
