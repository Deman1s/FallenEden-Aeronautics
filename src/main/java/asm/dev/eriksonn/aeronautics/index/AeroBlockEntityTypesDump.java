package asm.dev.eriksonn.aeronautics.index;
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
public class AeroBlockEntityTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", null, "java/lang/Object", null);

classWriter.visitSource("AeroBlockEntityTypes.java", null);

classWriter.visitInnerClass("com/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory", "com/tterrag/registrate/builders/BlockEntityBuilder", "BlockEntityFactory", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GYROSCOPIC_PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENVELOPE_ENCASED_SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SMART_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry<Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroBlockEntityTypes;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$9", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("dir", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity", "getInventory", "()Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonInventory;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("be", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$7", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "com/simibubi/create/content/kinetics/base/ShaftRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false), Type.getType("(Lnet/minecraft/class_5614$class_5615;)Lnet/minecraft/class_827;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "getRegistrate", "()Ldev/eriksonn/aeronautics/registry/AeroRegistrate;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("steam_vent");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(31, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$0", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(33, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(34, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(35, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("adjustable_burner");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(36, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$1", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(38, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(39, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(40, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("propeller_bearing");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(44, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$2", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(46, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(47, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(48, label13);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "GYROSCOPIC_PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(52, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$3", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(54, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(55, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "GYROSCOPIC_PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(56, label17);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("envelope_encased_shaft");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "ENVELOPE_ENCASED_SHAFTS", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(58, label18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/block/DyedBlockList", "toArray", "()[Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$4", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(60, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(61, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "ENVELOPE_ENCASED_SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(62, label21);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("andesite_propeller");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(66, label22);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$5", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(68, label23);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(69, label24);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(70, label25);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("wooden_propeller");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(75, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$6", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(76, label27);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(77, label28);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(78, label29);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("smart_propeller");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "SMART_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(80, label30);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$7", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(81, label31);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(82, label32);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "SMART_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(83, label33);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("mounted_potato_cannon");
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_2586;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false), Type.getType("(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "blockEntity", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimInventoryService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimInventoryService;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$8", "(Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;")});
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(87, label34);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimInventoryService", "registerInventory", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockEntityBuilder");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/nullness/NonNullSupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(88, label35);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "validBlocks", "([Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "lambda$static$9", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(90, label36);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockEntityBuilder;", false);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(91, label37);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockEntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(83, label38);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
