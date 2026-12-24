package asm.dev.simulated_team.simulated.fabric.service;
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
public class FabricOffroadMountedStorageService$SidedBoreheadStorageDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", null, "com/simibubi/create/content/contraptions/MountedStorageManager", new String[] { "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadAttachedStorage", "falleneden/aero/Gate" });

classWriter.visitSource("FabricOffroadMountedStorageService.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService");

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService", "SidedBoreheadStorage", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemStorage", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemView", ACC_PRIVATE | ACC_FINAL);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "attachedBoreheadBearing", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference<Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "insertAllowed", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/MountedStorageManager", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/lang/ref/WeakReference");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/ref/WeakReference", "<init>", "(Ljava/lang/Object;)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "attachedBoreheadBearing", "Ljava/lang/ref/WeakReference;");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, label0, label2, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "falleneden$guard", "(Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", null, null);
methodVisitor.visitCode();
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "attachBlockEntity", "(Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/lang/ref/WeakReference");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/ref/WeakReference", "<init>", "(Ljava/lang/Object;)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "attachedBoreheadBearing", "Ljava/lang/ref/WeakReference;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("be", "Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setInsertAllowed", "(Z)V", null, null);
methodVisitor.visitParameter("insertionAllowed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "insertAllowed", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("insertionAllowed", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "invokeUnstall", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "attachedBoreheadBearing", "Ljava/lang/ref/WeakReference;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/ref/WeakReference", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(51, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity", "startUnstalling", "()V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("be", "Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;", null, label1, label4, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hasItems", "()Z", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/LeDok", "hasItems", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Z", false);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "isInsertAllowed", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "insertAllowed", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "hasAttachedBorehead", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(65, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "attachedBoreheadBearing", "Ljava/lang/ref/WeakReference;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/ref/WeakReference", "get", "()Ljava/lang/Object;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
