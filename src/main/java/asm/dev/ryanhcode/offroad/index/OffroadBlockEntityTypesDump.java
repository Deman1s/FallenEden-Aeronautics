package asm.dev.ryanhcode.offroad.index;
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
public class OffroadBlockEntityTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", null, "java/lang/Object", null);

classWriter.visitSource("OffroadBlockEntityTypes.java", null);

classWriter.visitInnerClass("com/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory", "com/tterrag/registrate/builders/BlockEntityBuilder", "BlockEntityFactory", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WHEEL_MOUNT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BOREHEAD_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROCKCUTTING_WHEEL_BLOCK_ENTITY", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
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
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/index/OffroadBlockEntityTypes;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("dir", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity", "getContraptionWrappedInventory", "()Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("be", "Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("dir", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity", "getInventory", "()Ldev/simulated_team/simulated/multiloader/inventory/SingleSlotContainer;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("be", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("wheel_mount");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimInventoryService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimInventoryService;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "lambda$static$0", "(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", false), Type.getType("(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimInventoryService", "registerInventory", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockEntityBuilder");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "WHEEL_MOUNT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(22, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "lambda$static$1", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(24, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(25, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "WHEEL_MOUNT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(26, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("borehead_bearing");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "BOREHEAD_BEARING_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(31, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlock", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimInventoryService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimInventoryService;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "lambda$static$2", "(Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", false), Type.getType("(Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(32, label8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimInventoryService", "registerInventory", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockEntityBuilder");
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "lambda$static$3", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(33, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(34, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "BOREHEAD_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(35, label11);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("rockcutting_wheel");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "lambda$static$4", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(38, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "ROCK_CUTTER_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(39, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "validBlock", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(40, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "ROCKCUTTING_WHEEL_BLOCK_ENTITY", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(35, label15);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
