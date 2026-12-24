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
public class FabricOffroadMountedStorageServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService", null, "java/lang/Object", new String[] { "dev/ryanhcode/offroad/service/OffroadMountedStorageService" });

classWriter.visitSource("FabricOffroadMountedStorageService.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage");

classWriter.visitNestMember("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView");

classWriter.visitNestMember("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage");

classWriter.visitNestMember("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1");

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService", "SidedBoreheadStorage", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemView", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemStorage", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", null, null, 0);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSidedBoreheadContraptionMountedStorage", "()Lcom/simibubi/create/content/contraptions/MountedStorageManager;", "<T:Lcom/simibubi/create/content/contraptions/MountedStorageManager;:Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadAttachedStorage;>()TT;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(187, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "<init>", "()V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
