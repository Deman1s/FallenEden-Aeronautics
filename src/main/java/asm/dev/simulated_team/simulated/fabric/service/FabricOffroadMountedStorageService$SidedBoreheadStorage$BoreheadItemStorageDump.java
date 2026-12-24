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
public class FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorageDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "Ljava/lang/Object;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", "java/lang/Object", new String[] { "net/fabricmc/fabric/api/transfer/v1/storage/Storage" });

classWriter.visitSource("FabricOffroadMountedStorageService.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService");

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService", "SidedBoreheadStorage", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemStorage", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "OuterCloseCallback", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", null, null, 0);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "Result", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)V", "(Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;)V", null);
methodVisitor.visitParameter(null, ACC_FINAL | ACC_SYNTHETIC);
methodVisitor.visitParameter("delegate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(73, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "supportsInsertion", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "isInsertAllowed", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/Storage", "supportsInsertion", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label1);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "supportsExtraction", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "hasAttachedBorehead", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/Storage", "supportsExtraction", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label1);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "insert", "(Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", null, null);
methodVisitor.visitParameter("resource", 0);
methodVisitor.visitParameter("maxAmount", 0);
methodVisitor.visitParameter("transaction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "isInsertAllowed", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(90, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/Storage", "insert", "(Ljava/lang/Object;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", true);
methodVisitor.visitInsn(LRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("resource", "Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("maxAmount", "J", null, label0, label3, 2);
methodVisitor.visitLocalVariable("transaction", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;", null, label0, label3, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "extract", "(Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", null, null);
methodVisitor.visitParameter("resource", 0);
methodVisitor.visitParameter("maxAmount", 0);
methodVisitor.visitParameter("transaction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "hasAttachedBorehead", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(96, label2);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(99, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/Storage", "extract", "(Ljava/lang/Object;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", true);
methodVisitor.visitVarInsn(LSTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(100, label3);
methodVisitor.visitVarInsn(LLOAD, 5);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LCMP);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFLE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(103, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("afterOuterClose", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;)Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "lambda$extract$0", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", false), Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "addOuterCloseCallback", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback;)V", true);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(109, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.LONG}, 0, null);
methodVisitor.visitVarInsn(LLOAD, 5);
methodVisitor.visitInsn(LRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("resource", "Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("maxAmount", "J", null, label0, label6, 2);
methodVisitor.visitLocalVariable("transaction", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("extracted", "J", null, label3, label6, 5);
methodVisitor.visitMaxs(5, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "iterator", "()Ljava/util/Iterator;", "()Ljava/util/Iterator<Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;>;", null);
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
methodVisitor.visitLineNumber(114, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/Storage", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(115, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage$1", "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;Ljava/util/Iterator;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("iterator", "Ljava/util/Iterator;", "Ljava/util/Iterator<Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;>;", label1, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "extract", "(Ljava/lang/Object;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/item/ItemVariant");
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "extract", "(Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", false);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "insert", "(Ljava/lang/Object;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/item/ItemVariant");
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "insert", "(Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", false);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$extract$0", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", null, null);
methodVisitor.visitParameter("result", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(104, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "wasCommitted", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(105, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "invokeUnstall", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(107, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemStorage;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("result", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;", null, label0, label3, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
