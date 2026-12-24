package asm.dev.ryanhcode.offroad.content.contraptions.borehead_contraption;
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
public class BoreheadBearingContraptionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", null, "com/simibubi/create/content/contraptions/bearing/BearingContraption", null);

classWriter.visitSource("BoreheadBearingContraption.java", null);

classWriter.visitInnerClass("net/minecraft/class_3499$class_3501", "net/minecraft/class_3499", "class_3501", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "rockCuttingWheelAmount", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "multiLoaderWrappedInventory", "Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/bearing/BearingContraption", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "rockCuttingWheelAmount", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/service/OffroadMountedStorageService", "INSTANCE", "Ldev/ryanhcode/offroad/service/OffroadMountedStorageService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/service/OffroadMountedStorageService", "getSidedBoreheadContraptionMountedStorage", "()Lcom/simibubi/create/content/contraptions/MountedStorageManager;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "storage", "Lcom/simibubi/create/content/contraptions/MountedStorageManager;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption;", null, label0, label4, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2350;)V", null, null);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/bearing/BearingContraption", "<init>", "(ZLnet/minecraft/class_2350;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "rockCuttingWheelAmount", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(30, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/service/OffroadMountedStorageService", "INSTANCE", "Ldev/ryanhcode/offroad/service/OffroadMountedStorageService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/service/OffroadMountedStorageService", "getSidedBoreheadContraptionMountedStorage", "()Lcom/simibubi/create/content/contraptions/MountedStorageManager;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "storage", "Lcom/simibubi/create/content/contraptions/MountedStorageManager;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label4, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "assemble", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Z", null, new String[] { "com/simibubi/create/content/contraptions/AssemblyException" });
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/bearing/BearingContraption", "assemble", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Z", false);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "rockCuttingWheelAmount", "I");
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/contraptions/AssemblyException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("exceptions.borehead_bearing.insuffecient_rockcutting_wheels");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/AssemblyException", "<init>", "(Lnet/minecraft/class_2561;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(37, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "storage", "Lcom/simibubi/create/content/contraptions/MountedStorageManager;");
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadAttachedStorage");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadAttachedStorage", "hasItems", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(38, label5);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/contraptions/AssemblyException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("exceptions.borehead_bearing.insuffecient_inventory_blocks");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/AssemblyException", "<init>", "(Lnet/minecraft/class_2561;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(40, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("assemble", "Z", null, label1, label6, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getType", "()Lcom/simibubi/create/api/contraption/ContraptionType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadContraptionTypes", "BOREHEAD_CONTRAPTION_TYPE", "Lcom/simibubi/create/api/contraption/ContraptionType;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "addBlock", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lorg/apache/commons/lang3/tuple/Pair;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/bearing/BearingContraption", "addBlock", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lorg/apache/commons/lang3/tuple/Pair;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/apache/commons/lang3/tuple/Pair", "getKey", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3499$class_3501");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3499$class_3501", "comp_1342", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlock");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(51, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "rockCuttingWheelAmount", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "rockCuttingWheelAmount", "I");
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSimWrappedStorage", "()Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "multiLoaderWrappedInventory", "Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(57, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimInventoryService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimInventoryService;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "storage", "Lcom/simibubi/create/content/contraptions/MountedStorageManager;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimInventoryService", "getWrappedAllItemsFromContraption", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "multiLoaderWrappedInventory", "Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(60, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption", "multiLoaderWrappedInventory", "Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;");
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/contraptions/borehead_contraption/BoreheadBearingContraption;", null, label0, label3, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
