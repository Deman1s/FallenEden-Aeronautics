package asm.falleneden.aero;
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
public class LeDokDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "falleneden/aero/LeDok", null, "java/lang/Object", null);

classWriter.visitSource("LeDok.java", null);

classWriter.visitInnerClass("com/simibubi/create/foundation/transfer/fluid/FluidType$Properties", "com/simibubi/create/foundation/transfer/fluid/FluidType", "Properties", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_6880$class_6883", "net/minecraft/class_6880", "class_6883", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "lazy", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", "<T:Ljava/lang/Object;>(Ljava/util/function/Supplier<TT;>;)Lcom/tterrag/registrate/util/nullness/NonNullSupplier<TT;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true), Type.getType("()Ljava/lang/Object;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/util/nullness/NonNullSupplier", "lazy", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "attributes", "(Lcom/tterrag/registrate/builders/FluidBuilder;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/FluidBuilder;", "(Lcom/tterrag/registrate/builders/FluidBuilder<**>;Lcom/tterrag/registrate/util/nullness/NonNullSupplier<Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariantAttributeHandler;>;)Lcom/tterrag/registrate/builders/FluidBuilder<**>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/LeDok", "lambda$1", "(Lcom/simibubi/create/foundation/transfer/fluid/FluidType$Properties;)V", false), Type.getType("(Lcom/simibubi/create/foundation/transfer/fluid/FluidType$Properties;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/FluidBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/FluidBuilder;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "ammo", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2586;)Ljava/util/Optional;", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2586;)Ljava/util/Optional<Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_10997", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1937"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_30349", "()Lnet/minecraft/class_5455;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType", "getTypeForItem", "(Lnet/minecraft/class_5455;Lnet/minecraft/class_1792;)Ljava/util/Optional;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/LeDok", "lambda$2", "(Lnet/minecraft/class_6880$class_6883;)Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", false), Type.getType("(Lnet/minecraft/class_6880$class_6883;)Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "map", "(Ljava/util/function/Function;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "all", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/transfer/capability/bridge/ItemHandlerStorage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/contraptions/MountedStorageManager", "getAllItems", "()Lcom/simibubi/create/foundation/transfer/item/wrapper/CombinedInvWrapper;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/transfer/capability/bridge/ItemHandlerStorage", "<init>", "(Lcom/simibubi/create/foundation/transfer/item/IItemHandler;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/LeDok", "wrap", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "mounted", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/transfer/capability/bridge/ItemHandlerStorage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/contraptions/MountedStorageManager", "getMountedItems", "()Lcom/simibubi/create/api/contraption/storage/item/MountedItemStorageWrapper;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/transfer/capability/bridge/ItemHandlerStorage", "<init>", "(Lcom/simibubi/create/foundation/transfer/item/IItemHandler;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/LeDok", "wrap", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "wrap", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage<Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(INSTANCEOF, "falleneden/aero/Gate");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "falleneden/aero/Gate");
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/Gate", "falleneden$guard", "(Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;)Lnet/fabricmc/fabric/api/transfer/v1/storage/Storage;", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/fabricmc/fabric/api/transfer/v1/storage/Storage"});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "hasItems", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/contraptions/MountedStorageManager", "isInitialized", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/contraptions/MountedStorageManager", "getAllItemStorages", "()Lcom/google/common/collect/ImmutableMap;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/google/common/collect/ImmutableMap", "isEmpty", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitInsn(ICONST_0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "falleneden/aero/mixins/ItemsAccess");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/mixins/ItemsAccess", "falleneden$itemsBuilder", "()Ljava/util/Map;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "isEmpty", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitInsn(ICONST_0);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$1", "(Lcom/simibubi/create/foundation/transfer/fluid/FluidType$Properties;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/transfer/fluid/FluidType$Properties", "viscosity", "(I)Lcom/simibubi/create/foundation/transfer/fluid/FluidType$Properties;", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$2", "(Lnet/minecraft/class_6880$class_6883;)Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_6880$class_6883", "comp_349", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
