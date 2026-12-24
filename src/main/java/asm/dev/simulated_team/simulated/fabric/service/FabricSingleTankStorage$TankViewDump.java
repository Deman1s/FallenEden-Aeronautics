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
public class FabricSingleTankStorage$TankViewDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "Ljava/lang/Object;Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;>;", "java/lang/Object", new String[] { "net/fabricmc/fabric/api/transfer/v1/storage/StorageView" });

classWriter.visitSource("FabricSingleTankStorage.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage");

classWriter.visitInnerClass("dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "TankView", ACC_PRIVATE | ACC_FINAL);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;)V", null, null);
methodVisitor.visitParameter(null, ACC_FINAL | ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "extract", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", null, null);
methodVisitor.visitParameter("resource", 0);
methodVisitor.visitParameter("maxAmount", 0);
methodVisitor.visitParameter("transaction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(109, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "extract", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", false);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("resource", "Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("maxAmount", "J", null, label0, label1, 2);
methodVisitor.visitLocalVariable("transaction", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;", null, label0, label1, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isResourceBlank", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(114, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "type", "Ldev/simulated_team/simulated/multiloader/tanks/CFluidType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/tanks/CFluidType", "isBlank", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "amount", "J");
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LCMP);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFGT, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label4, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getResource", "()Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(119, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "type", "Ldev/simulated_team/simulated/multiloader/tanks/CFluidType;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "variantOf", "(Ldev/simulated_team/simulated/multiloader/tanks/CFluidType;)Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAmount", "()J", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(124, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "amount", "J");
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getCapacity", "()J", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(129, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "capacity", "J");
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getUnderlyingView", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView;", "()Lnet/fabricmc/fabric/api/transfer/v1/storage/StorageView<Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(134, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "type", "Ldev/simulated_team/simulated/multiloader/tanks/CFluidType;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "valueOf", "(Ljava/lang/Object;)Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "amount", "J");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "this$0", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/multiloader/tanks/SingleTank", "capacity", "J");
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;JJ)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"FabricSingleTankStorage[\u0001 x \u0001/\u0001]"});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "getResource", "()Ljava/lang/Object;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "getResource", "()Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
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
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant");
methodVisitor.visitVarInsn(LLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView", "extract", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J", false);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSingleTankStorage$TankView;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
