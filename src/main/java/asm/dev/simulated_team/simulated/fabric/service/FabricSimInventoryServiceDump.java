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
public class FabricSimInventoryServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricSimInventoryService", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/service/SimInventoryService" });

classWriter.visitSource("FabricSimInventoryService.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getInventory", "(Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", "<T:Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;>(Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)TT;", null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("dir", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(27, label2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_11002", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(32, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/transfer/v1/item/ItemStorage", "SIDED", "Lnet/fabricmc/fabric/api/lookup/v1/block/BlockApiLookup;");
methodVisitor.visitVarInsn(ALOAD, 1);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(33, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_10997", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(32, label6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/lookup/v1/block/BlockApiLookup", "find", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2586;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/fabricmc/fabric/api/transfer/v1/storage/Storage");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(34, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(35, label8);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricItemStorageWrapper");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricItemStorageWrapper", "<init>", "(Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_1263");
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1263");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(42, label10);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/VanillaContainerWrapper");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/VanillaContainerWrapper", "<init>", "(Lnet/minecraft/class_1263;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(44, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("storage", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", "Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", label7, label3, 3);
methodVisitor.visitLocalVariable("container", "Lnet/minecraft/class_1263;", null, label10, label9, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label0, label11, 2);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getWrappedAllItemsFromContraption", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", "<T:Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;>(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)TT;", null);
methodVisitor.visitParameter("manager", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricItemStorageWrapper");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/LeDok", "all", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", false), Type.getType("()Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricItemStorageWrapper", "<init>", "(Ljava/util/function/Supplier;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("manager", "Lcom/simibubi/create/content/contraptions/MountedStorageManager;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getWrappedMountedItemsFromContraption", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", "<T:Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;>(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)TT;", null);
methodVisitor.visitParameter("manager", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricItemStorageWrapper");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/LeDok", "mounted", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", false), Type.getType("()Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricItemStorageWrapper", "<init>", "(Ljava/util/function/Supplier;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("manager", "Lcom/simibubi/create/content/contraptions/MountedStorageManager;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerInventory", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", "<T:Lnet/minecraft/class_2586;>(Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;>;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer<Lnet/minecraft/class_2591<TT;>;>;", null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimInventoryService", "lambda$registerInventory$1", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2591;)V", false), Type.getType("(Lnet/minecraft/class_2591;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerTank", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", "<T:Lnet/minecraft/class_2586;>(Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;>;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer<Lnet/minecraft/class_2591<TT;>;>;", null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimInventoryService", "lambda$registerTank$3", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2591;)V", false), Type.getType("(Lnet/minecraft/class_2591;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerBattery", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", "<T:Lnet/minecraft/class_2586;>(Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/energy/SingleBattery;>;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer<Lnet/minecraft/class_2591<TT;>;>;", null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimInventoryService", "lambda$registerBattery$4", "(Lnet/minecraft/class_2591;)V", false), Type.getType("(Lnet/minecraft/class_2591;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimInventoryService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/energy/SingleBattery;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerBattery$4", "(Lnet/minecraft/class_2591;)V", null, null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2591;", null, label0, label1, 0);
methodVisitor.visitMaxs(0, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerTank$3", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2591;)V", null, null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/transfer/v1/fluid/FluidStorage", "SIDED", "Lnet/fabricmc/fabric/api/lookup/v1/block/BlockApiLookup;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ljava/util/function/BiFunction;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimInventoryService", "lambda$registerTank$2", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", false), Type.getType("(Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;")});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/lookup/v1/block/BlockApiLookup", "registerForBlockEntity", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2591;)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2591;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerTank$2", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", null, null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/multiloader/tanks/SingleTank");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(78, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ACONST_NULL);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/multiloader/tanks/SingleTank"}, 0, null);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricSingleTankStorage", "<init>", "(Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;)V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/fabricmc/fabric/api/transfer/v1/storage/Storage"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("tank", "Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;", null, label1, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerInventory$1", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2591;)V", null, null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/transfer/v1/item/ItemStorage", "SIDED", "Lnet/fabricmc/fabric/api/lookup/v1/block/BlockApiLookup;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ljava/util/function/BiFunction;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimInventoryService", "lambda$registerInventory$0", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", false), Type.getType("(Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;")});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/lookup/v1/block/BlockApiLookup", "registerForBlockEntity", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2591;)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2591;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerInventory$0", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", null, null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(69, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ACONST_NULL);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/multiloader/inventory/AbstractContainer"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/transfer/v1/item/InventoryStorage", "of", "(Lnet/minecraft/class_1263;Lnet/minecraft/class_2350;)Lnet/fabricmc/fabric/api/transfer/v1/item/InventoryStorage;", true);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/fabricmc/fabric/api/transfer/v1/storage/Storage"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/BiFunction;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("container", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label1, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
