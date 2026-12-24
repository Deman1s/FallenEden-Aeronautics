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
public class FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1Dump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "Ljava/lang/Object;Ljava/util/Iterator<Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;>;", "java/lang/Object", new String[] { "java/util/Iterator" });

classWriter.visitSource("FabricOffroadMountedStorageService.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService");

classWriter.visitOuterClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "iterator", "()Ljava/util/Iterator;");

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService", "SidedBoreheadStorage", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemStorage", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", null, null, 0);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemView", ACC_PRIVATE | ACC_FINAL);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "val$iterator", "Ljava/util/Iterator;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$1", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;Ljava/util/Iterator;)V", null, null);
methodVisitor.visitParameter("this$1", ACC_FINAL | ACC_MANDATED);
methodVisitor.visitParameter(null, ACC_FINAL | ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(115, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "this$1", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "val$iterator", "Ljava/util/Iterator;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("this$1", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hasNext", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(118, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "val$iterator", "Ljava/util/Iterator;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "next", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(123, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "this$1", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "val$iterator", "Ljava/util/Iterator;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "next", "()Ljava/lang/Object;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(115, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "next", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
