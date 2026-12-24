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
public class FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemViewDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "Ljava/lang/Object;Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", "java/lang/Object", new String[] { "net/fabricmc/fabric/api/transfer/v1/storage/StorageView" });

classWriter.visitSource("FabricOffroadMountedStorageService.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService");

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService", "SidedBoreheadStorage", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "BoreheadItemView", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "OuterCloseCallback", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "Result", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;)V", "(Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;)V", null);
methodVisitor.visitParameter(null, ACC_FINAL | ACC_SYNTHETIC);
methodVisitor.visitParameter("delegate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(138, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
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
methodVisitor.visitLineNumber(142, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "hasAttachedBorehead", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(143, label2);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(146, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView", "extract", "(Ljava/lang/Object;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", true);
methodVisitor.visitVarInsn(LSTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(147, label3);
methodVisitor.visitVarInsn(LLOAD, 5);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LCMP);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFLE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(148, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("afterOuterClose", "(Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;)Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "lambda$extract$0", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", false), Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "addOuterCloseCallback", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback;)V", true);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(154, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.LONG}, 0, null);
methodVisitor.visitVarInsn(LLOAD, 5);
methodVisitor.visitInsn(LRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("resource", "Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("maxAmount", "J", null, label0, label6, 2);
methodVisitor.visitLocalVariable("transaction", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("extracted", "J", null, label3, label6, 5);
methodVisitor.visitMaxs(5, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isResourceBlank", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(159, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView", "isResourceBlank", "()Z", true);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getResource", "()Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(164, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView", "getResource", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/item/ItemVariant");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAmount", "()J", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(169, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView", "getAmount", "()J", true);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getCapacity", "()J", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(174, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView", "getCapacity", "()J", true);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getUnderlyingView", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(179, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "delegate", "Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/storage/StorageView", "getUnderlyingView", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "getResource", "()Ljava/lang/Object;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(133, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "getResource", "()Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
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
methodVisitor.visitLineNumber(133, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/item/ItemVariant");
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "extract", "(Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", false);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$extract$0", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", null, null);
methodVisitor.visitParameter("result", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "wasCommitted", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(150, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage", "invokeUnstall", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(152, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadMountedStorageService$SidedBoreheadStorage$BoreheadItemView;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("result", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;", null, label0, label3, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
