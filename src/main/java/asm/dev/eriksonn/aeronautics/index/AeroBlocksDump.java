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
public class AeroBlocksDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroBlocks", null, "java/lang/Object", null);

classWriter.visitSource("AeroBlocks.java", null);

classWriter.visitInnerClass("net/minecraft/class_1792$class_1793", "net/minecraft/class_1792", "class_1793", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", "com/simibubi/create/foundation/data/modelgen/ConfiguredModel", "Builder", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "dev/eriksonn/aeronautics/index/AeroTags", "ItemTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant", "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "Variant", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile", "com/simibubi/create/foundation/data/modelgen/ModelFile", "ExistingModelFile", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock$Variant", "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock", "Variant", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "dev/eriksonn/aeronautics/index/AeroTags", "BlockTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType", "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "VisibilityType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_52$class_53", "net/minecraft/class_52", "class_53", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_55$class_56", "net/minecraft/class_55", "class_56", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_85$class_86", "net/minecraft/class_85", "class_86", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("net/minecraft/class_79$class_80", "net/minecraft/class_79", "class_80", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("net/minecraft/class_4970$class_4972", "net/minecraft/class_4970", "class_4972", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WHITE_ENVELOPE_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DYED_ENVELOPE_BLOCKS", "Lcom/simibubi/create/foundation/block/DyedBlockList;", "Lcom/simibubi/create/foundation/block/DyedBlockList<Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENVELOPE_ENCASED_SHAFTS", "Lcom/simibubi/create/foundation/block/DyedBlockList;", "Lcom/simibubi/create/foundation/block/DyedBlockList<Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GYROSCOPIC_PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SMART_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PEARLESCENT_LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
part15(classWriter);
part16(classWriter);
part17(classWriter);
part18(classWriter);
part19(classWriter);
part20(classWriter);
part21(classWriter);
part22(classWriter);
part23(classWriter);
part24(classWriter);
part25(classWriter);
part26(classWriter);
part27(classWriter);
part28(classWriter);
part29(classWriter);
part30(classWriter);
part31(classWriter);
part32(classWriter);
part33(classWriter);
part34(classWriter);
part35(classWriter);
part36(classWriter);
part37(classWriter);
part38(classWriter);
part39(classWriter);
part40(classWriter);
part41(classWriter);
part42(classWriter);
part43(classWriter);
part44(classWriter);
part45(classWriter);
part46(classWriter);
part47(classWriter);
part48(classWriter);
part49(classWriter);
part50(classWriter);
part51(classWriter);
part52(classWriter);
part53(classWriter);
part54(classWriter);
part55(classWriter);
part56(classWriter);
part57(classWriter);
part58(classWriter);
part59(classWriter);
part60(classWriter);
part61(classWriter);
part62(classWriter);
part63(classWriter);
part64(classWriter);
part65(classWriter);
part66(classWriter);
part67(classWriter);
part68(classWriter);
part69(classWriter);
part70(classWriter);
part71(classWriter);
part72(classWriter);
part73(classWriter);
part74(classWriter);
part75(classWriter);
part76(classWriter);
part77(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroBlocks;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "neverSpawn", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_1299;)Ljava/lang/Boolean;", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_1299<*>;)Ljava/lang/Boolean;", null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("blockGetter", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(478, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("blockGetter", "Lnet/minecraft/class_1922;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1299;", "Lnet/minecraft/class_1299<*>;", label0, label1, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "flammable", "(II)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "<B:Lnet/minecraft/class_2248;R:Ljava/lang/Object;>(II)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lcom/tterrag/registrate/builders/BlockBuilder<TB;TR;>;>;", null);
methodVisitor.visitParameter("encouragement", 0);
methodVisitor.visitParameter("flamability", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(482, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(II)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$flammable$72", "(IILcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("encouragement", "I", null, label0, label1, 0);
methodVisitor.visitLocalVariable("flamability", "I", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(488, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$flammable$72", "(IILcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", null, null);
methodVisitor.visitParameter("encouragement", 0);
methodVisitor.visitParameter("flamability", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(482, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41254", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(II)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$flammable$71", "(IILnet/minecraft/class_2248;)V", false), Type.getType("(Lnet/minecraft/class_2248;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "onRegisterAfter", "(Lnet/minecraft/class_5321;Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("encouragement", "I", null, label0, label1, 0);
methodVisitor.visitLocalVariable("flamability", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/BlockBuilder;", null, label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$flammable$71", "(IILnet/minecraft/class_2248;)V", null, null);
methodVisitor.visitParameter("encouragement", 0);
methodVisitor.visitParameter("flamability", 0);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(483, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_10036", "Lnet/minecraft/class_2248;");
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2358");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2358", "method_10189", "(Lnet/minecraft/class_2248;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("encouragement", "I", null, label0, label1, 0);
methodVisitor.visitLocalVariable("flamability", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("block", "Lnet/minecraft/class_2248;", null, label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$70", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(473, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "LEVITATING", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Levitating", "PEARLESCENT_LEVITITE", "Ldev/eriksonn/aeronautics/content/components/Levitating;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_57349", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_1792$class_1793;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$69", "()Lcom/simibubi/create/foundation/block/connected/ConnectedTextureBehaviour;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(469, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/block/connected/SimpleCTBehaviour");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSpriteShift", "PEARLESCENT_LEVITITE", "Lcom/simibubi/create/foundation/block/connected/CTSpriteShiftEntry;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/connected/SimpleCTBehaviour", "<init>", "(Lcom/simibubi/create/foundation/block/connected/CTSpriteShiftEntry;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$68", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(456, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/sounds/SimLazySoundType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(460, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$65", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(462, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$66", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$67", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "<init>", "(FFLjava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(456, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label4, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$67", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(464, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26981", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$66", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(463, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26982", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$65", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(461, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26941", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$64", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(454, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("7.0"));
methodVisitor.visitLdcInsn(Float.valueOf("20.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9629", "(FF)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$63", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(452, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("applyAsInt", "()Ljava/util/function/ToIntFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)I"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$62", "(Lnet/minecraft/class_2680;)I", false), Type.getType("(Lnet/minecraft/class_2680;)I")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9631", "(Ljava/util/function/ToIntFunction;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$62", "(Lnet/minecraft/class_2680;)I", null, null);
methodVisitor.visitParameter("$", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(452, label0);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("$", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$61", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(448, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "LEVITATING", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Levitating", "LEVITITE", "Ldev/eriksonn/aeronautics/content/components/Levitating;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_57349", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_1792$class_1793;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$60", "()Lcom/simibubi/create/foundation/block/connected/ConnectedTextureBehaviour;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(444, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/block/connected/SimpleCTBehaviour");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSpriteShift", "LEVITITE", "Lcom/simibubi/create/foundation/block/connected/CTSpriteShiftEntry;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/connected/SimpleCTBehaviour", "<init>", "(Lcom/simibubi/create/foundation/block/connected/CTSpriteShiftEntry;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$59", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(431, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/sounds/SimLazySoundType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(435, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$56", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(437, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$57", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$58", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "<init>", "(FFLjava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(431, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label4, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$58", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(439, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26981", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$57", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(438, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26982", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$56", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(436, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26941", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$55", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(429, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("7.0"));
methodVisitor.visitLdcInsn(Float.valueOf("20.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9629", "(FF)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$54", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(427, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("applyAsInt", "()Ljava/util/function/ToIntFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)I"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$53", "(Lnet/minecraft/class_2680;)I", false), Type.getType("(Lnet/minecraft/class_2680;)I")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9631", "(Ljava/util/function/ToIntFunction;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$53", "(Lnet/minecraft/class_2680;)I", null, null);
methodVisitor.visitParameter("$", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(427, label0);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("$", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part24(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$52", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(406, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2450", "method_10448", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2450;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(407, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10454", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitLdcInsn("aeronautics:propeller_style");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(408, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10452", "(Ljava/lang/String;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "PROPELLER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(409, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10442", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(410, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001_from_andesite"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_17972", "(Lnet/minecraft/class_8790;Lnet/minecraft/class_2960;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(406, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label6, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$51", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(402, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_11547", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part26(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$50", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(380, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2450", "method_10448", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2450;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(381, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10454", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitLdcInsn("aeronautics:propeller_style");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(382, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10452", "(Ljava/lang/String;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "PROPELLER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(383, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10442", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(384, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001_from_andesite"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_17972", "(Lnet/minecraft/class_8790;Lnet/minecraft/class_2960;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(385, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("P");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(386, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("C");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(387, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("S");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(388, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 80);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(389, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "PROPELLER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 67);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(390, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_15534", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10433", "(Ljava/lang/Character;Lnet/minecraft/class_6862;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(391, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "PROPELLER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(392, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(393, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(394, label14);
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label15, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part27(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$49", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(373, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_11547", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part28(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$48", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(357, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("P");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(358, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("G");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(359, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("B");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(360, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 80);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(361, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "PROPELLER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 71);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(362, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "GYRO_MECHANISM", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 66);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(363, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "BRASS_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "GYRO_MECHANISM", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(364, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(365, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(357, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part29(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$47", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(345, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getEntry", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "getVariantBuilder", "(Lnet/minecraft/class_2248;)Lcom/simibubi/create/foundation/data/modelgen/VariantBlockStateBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$46", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lnet/minecraft/class_2680;)[Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel;", false), Type.getType("(Lnet/minecraft/class_2680;)[Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel;")});
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(346, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/VariantBlockStateBuilder", "forAllStates", "(Ljava/util/function/Function;)Lcom/simibubi/create/foundation/data/modelgen/VariantBlockStateBuilder;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(345, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label3, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part30(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$46", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lnet/minecraft/class_2680;)[Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel;", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(347, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/modelgen/ConfiguredModel", "builder", "()Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(348, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/AssetLookup", "partialBaseModel", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;[Ljava/lang/String;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", "modelFile", "(Lcom/simibubi/create/foundation/data/modelgen/ModelFile;)Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(349, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12529", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11048", "Lnet/minecraft/class_2350$class_2351;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label3);
methodVisitor.visitIntInsn(BIPUSH, 90);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "net/minecraft/class_2680"}, 2, new Object[] {"com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", "rotationY", "(I)Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(350, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlock", "CEILING", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitIntInsn(SIPUSH, 180);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "net/minecraft/class_2680"}, 2, new Object[] {"com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", "rotationX", "(I)Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(351, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/ConfiguredModel$Builder", "build", "()[Lcom/simibubi/create/foundation/data/modelgen/ConfiguredModel;", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(347, label9);
methodVisitor.visitInsn(ARETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label10, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part31(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$45", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(327, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn(" A ");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(328, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn(" G ");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(329, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn(" B ");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(330, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 65);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(331, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_15534", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10433", "(Ljava/lang/Character;Lnet/minecraft/class_6862;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 66);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(332, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "BRASS_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 71);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(333, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "GYRO_MECHANISM", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "BRASS_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(334, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(335, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(327, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part32(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$44", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(322, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("block/gyroscopic_propeller_bearing/block");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "facingBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part33(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$43", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_27204", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part34(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$42", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(304, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn(" A ");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(305, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn(" S ");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(306, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn(" B ");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(307, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 65);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(308, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_15534", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10433", "(Ljava/lang/Character;Lnet/minecraft/class_6862;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 66);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(309, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "BRASS_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(310, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/data/recipe/CommonMetal", "IRON", "Lcom/simibubi/create/foundation/data/recipe/CommonMetal;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/foundation/data/recipe/CommonMetal", "plates", "Lnet/minecraft/class_1935;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "BRASS_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(311, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(312, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(304, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part35(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$41", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(299, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("block/propeller_bearing/block");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "facingBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part36(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$40", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(296, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_27204", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part37(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$39", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(283, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("G");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(284, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("C");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(285, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 71);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(286, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "GOLD_SHEET", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10433", "(Ljava/lang/Character;Lnet/minecraft/class_6862;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 67);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(287, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_27119", "Lnet/minecraft/class_2248;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/data/recipe/CommonMetal", "COPPER", "Lcom/simibubi/create/foundation/data/recipe/CommonMetal;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/foundation/data/recipe/CommonMetal", "ingots", "Lnet/minecraft/class_1935;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(288, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(289, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(283, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label8, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part38(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$38", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;)V", null, null);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(280, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDisplaySources", "GAS_DISPLAY", "Ldev/eriksonn/aeronautics/content/display_sources/GasDisplaySource;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/RegistryBridge", "assignBlock", "(Ljava/lang/Object;Lnet/minecraft/class_2248;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("block", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part39(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$37", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(268, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(269, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$36", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(268, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "horizontalBlock", "(Lnet/minecraft/class_2248;Ljava/util/function/Function;)V", false);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label3, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part40(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$36", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(270, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(273, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "VARIANT", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant", "method_15434", "()Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block_\u0001"});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(272, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(271, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(270, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label5, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part41(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$35", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(265, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_22150", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part42(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$34", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(251, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("S S");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(252, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("SCS");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(253, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("ARA");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(254, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(255, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/data/recipe/CommonMetal", "IRON", "Lcom/simibubi/create/foundation/data/recipe/CommonMetal;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/foundation/data/recipe/CommonMetal", "plates", "Lnet/minecraft/class_1935;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 65);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(256, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "ANDESITE_ALLOY", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 67);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(257, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "BURNER_FIRE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10433", "(Ljava/lang/Character;Lnet/minecraft/class_6862;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 82);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(258, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8725", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8725", "Lnet/minecraft/class_1792;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(259, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(260, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(251, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label11, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part43(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$33", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock;)V", null, null);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(246, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDisplaySources", "GAS_DISPLAY", "Ldev/eriksonn/aeronautics/content/display_sources/GasDisplaySource;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/RegistryBridge", "assignBlock", "(Ljava/lang/Object;Lnet/minecraft/class_2248;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("block", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part44(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$32", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(232, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$31", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "simpleBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/Function;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part45(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$31", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(235, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(239, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock", "VARIANT", "Lnet/minecraft/class_2754;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(241, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock$Variant");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock$Variant", "method_15434", "()Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block_\u0001"});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(237, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(236, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(235, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label6, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part46(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$30", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(230, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("applyAsInt", "()Ljava/util/function/ToIntFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)I"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock", "getLightPower", "(Lnet/minecraft/class_2680;)I", false), Type.getType("(Lnet/minecraft/class_2680;)I")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9631", "(Ljava/util/function/ToIntFunction;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part47(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$29", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(228, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_22150", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part48(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$28", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1767", "method_15434", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(166, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001_envelope_encased_shaft"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$17", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "wooden", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(169, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$18", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(170, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(171, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$21", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(172, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$22", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(185, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$23", "(Lcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(186, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$25", "(Ljava/lang/String;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(187, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$26", "(Lnet/minecraft/class_1767;Lcom/tterrag/registrate/providers/loot/RegistrateBlockLootTables;Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/loot/RegistrateBlockLootTables;Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;)V")});
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(196, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "loot", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(208, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(209, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOnly", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(210, label12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/decoration/encasing/EncasingRegistry", "addVariantTo", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType", "INVISIBLE", "Ldev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(211, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType", "applyBlock", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(212, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(213, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$27", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/ItemBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/ItemBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;")});
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(214, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(220, label17);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(166, label18);
methodVisitor.visitInsn(ARETURN);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label19, 0);
methodVisitor.visitLocalVariable("colorName", "Ljava/lang/String;", null, label1, label19, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
}

private static void part49(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$27", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/ItemBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", null, null);
methodVisitor.visitParameter("colorName", 0);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(218, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"envelope_block/envelope_\u0001"});
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("envelope_encased_shaft/item");
methodVisitor.visitInsn(AASTORE);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(216, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "coloredBlockItemModel", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(215, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "model", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(218, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "build", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("colorName", "Ljava/lang/String;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("b", "Lcom/tterrag/registrate/builders/ItemBuilder;", null, label0, label4, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
}

private static void part50(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$26", "(Lnet/minecraft/class_1767;Lcom/tterrag/registrate/providers/loot/RegistrateBlockLootTables;Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;)V", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(197, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "DYED_ENVELOPE_BLOCKS", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(199, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/block/DyedBlockList", "get", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/loot/RegistrateBlockLootTables", "method_45976", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_52$class_53;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(202, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(203, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_55", "method_347", "()Lnet/minecraft/class_55$class_56;", false);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_44", "method_32448", "(F)Lnet/minecraft/class_44;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_55$class_56", "method_352", "(Lnet/minecraft/class_5658;)Lnet/minecraft/class_55$class_56;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_77", "method_411", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_85$class_86;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_55$class_56", "method_351", "(Lnet/minecraft/class_79$class_80;)Lnet/minecraft/class_55$class_56;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(201, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/loot/RegistrateBlockLootTables", "method_45978", "(Lnet/minecraft/class_1935;Lnet/minecraft/class_192;)Lnet/minecraft/class_192;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_55$class_56");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(200, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_52$class_53", "method_336", "(Lnet/minecraft/class_55$class_56;)Lnet/minecraft/class_52$class_53;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(197, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/loot/RegistrateBlockLootTables", "method_45988", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_52$class_53;)V", false);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/loot/RegistrateBlockLootTables;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("b", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;", null, label0, label7, 2);
methodVisitor.visitMaxs(7, 3);
methodVisitor.visitEnd();
}
}

private static void part51(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$25", "(Ljava/lang/String;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("colorName", 0);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(188, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$24", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "axisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/Function;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("colorName", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part52(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$24", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitParameter("colorName", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(192, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(191, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001_envelope_encased_shaft"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/envelope_encased_shaft/block");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(192, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "withExistingParent", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/data/modelgen/BlockModelBuilder");
methodVisitor.visitLdcInsn("0");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/envelope_block/envelope_\u0001"});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(193, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelBuilder", "texture", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(192, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("colorName", "Ljava/lang/String;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label5, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part53(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$23", "(Lcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(186, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "SHAFT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/decoration/encasing/EncasingRegistry", "addVariantTo", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Lcom/tterrag/registrate/builders/BlockBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part54(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$22", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(185, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_51517", "(Lnet/minecraft/class_1767;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part55(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$21", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(173, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/sounds/SimLazySoundType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(177, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$19", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(179, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_HIT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(180, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$20", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "<init>", "(FFLjava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(173, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label5, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
}

private static void part56(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$20", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15048", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part57(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$19", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(178, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15181", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part58(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$18", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(170, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_16498", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part59(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$17", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock", "withCanvas", "(Lnet/minecraft/class_4970$class_2251;Lnet/minecraft/class_1767;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeEncasedShaftBlock;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part60(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$16", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(118, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1767", "method_15434", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(119, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1767", "field_7952", "Lnet/minecraft/class_1767;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(120, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WHITE_ENVELOPE_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(160, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/lang/String"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001_envelope"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$8", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(121, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(122, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1767", "method_7792", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateLangProvider", "toEnglishName", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001 Hot Air Envelope"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "lang", "(Ljava/lang/String;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "wooden", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(123, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$9", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(124, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$12", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(125, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$13", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(138, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$14", "(Ljava/lang/String;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(139, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$15", "(Lnet/minecraft/class_1767;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(142, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(152, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3481", "field_33713", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(153, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType", "SEARCH_ONLY", "Ldev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(154, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType", "applyBlock", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitIntInsn(BIPUSH, 60);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(155, label16);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "flammable", "(II)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(156, label17);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(157, label18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "SHAFTLESS_ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(158, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(159, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "build", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(160, label21);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(119, label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/tterrag/registrate/util/entry/BlockEntry"});
methodVisitor.visitInsn(ARETURN);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label22, 0);
methodVisitor.visitLocalVariable("colorName", "Ljava/lang/String;", null, label1, label22, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
}

private static void part61(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$15", "(Lnet/minecraft/class_1767;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(143, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("WS");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(144, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("SW");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(145, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 87);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(146, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/DyeHelper", "getWoolOfDye", "(Lnet/minecraft/class_1767;)Lnet/minecraft/class_1935;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(147, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8600", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("aeronautics:envelope");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(148, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10435", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_15544", "Lnet/minecraft/class_6862;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(149, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(150, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(143, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label9, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part62(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$14", "(Ljava/lang/String;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("colorName", 0);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(140, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/envelope_block/envelope_\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "cubeAll", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "simpleBlock", "(Lnet/minecraft/class_2248;Lcom/simibubi/create/foundation/data/modelgen/ModelFile;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("colorName", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
}

private static void part63(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$13", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(138, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_51517", "(Lnet/minecraft/class_1767;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part64(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$12", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(126, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/sounds/SimLazySoundType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(130, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$10", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(132, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_HIT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(133, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$11", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "<init>", "(FFLjava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(126, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label5, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
}

private static void part65(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$11", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(134, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15048", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part66(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$10", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(131, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15181", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part67(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$9", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(124, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("test", "()Lnet/minecraft/class_4970$class_4972;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/lang/Object;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "neverSpawn", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_1299;)Ljava/lang/Boolean;", false), Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_1299;)Z")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_26235", "(Lnet/minecraft/class_4970$class_4972;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part68(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Lnet/minecraft/class_1767;Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;", null, null);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;Lnet/minecraft/class_1767;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("color", "Lnet/minecraft/class_1767;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part69(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$7", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(99, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("WS");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(100, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("SW");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(101, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 87);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(102, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1767", "field_7952", "Lnet/minecraft/class_1767;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/DyeHelper", "getWoolOfDye", "(Lnet/minecraft/class_1767;)Lnet/minecraft/class_1935;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(103, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8600", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("aeronautics:envelope");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(104, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10435", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_15544", "Lnet/minecraft/class_6862;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(105, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(106, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(99, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label9, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part70(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1767", "field_7952", "Lnet/minecraft/class_1767;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1767", "method_7792", "()Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/envelope_block/envelope_\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "cubeAll", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "simpleBlock", "(Lnet/minecraft/class_2248;Lcom/simibubi/create/foundation/data/modelgen/ModelFile;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
}

private static void part71(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1767", "field_7952", "Lnet/minecraft/class_1767;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_51517", "(Lnet/minecraft/class_1767;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part72(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/sounds/SimLazySoundType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$2", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_HIT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(DUP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(89, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$3", "()Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "<init>", "(FFLjava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(82, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label5, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
}

private static void part73(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15048", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part74(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15181", "Lnet/minecraft/class_3414;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part75(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("test", "()Lnet/minecraft/class_4970$class_4972;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/lang/Object;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "neverSpawn", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_1299;)Ljava/lang/Boolean;", false), Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_1299;)Z")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_26235", "(Lnet/minecraft/class_4970$class_4972;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part76(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1767", "field_7952", "Lnet/minecraft/class_1767;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;Lnet/minecraft/class_1767;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
}

private static void part77(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "getRegistrate", "()Ldev/eriksonn/aeronautics/registry/AeroRegistrate;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(75, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("white_envelope");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$0", "(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/envelope/EnvelopeBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn("Hot Air Envelope");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(78, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "lang", "(Ljava/lang/String;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "wooden", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(79, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$1", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(80, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$4", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(81, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$5", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(94, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$6", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(95, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$7", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(98, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(108, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3481", "field_33713", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(109, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitIntInsn(BIPUSH, 60);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(110, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "flammable", "(II)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(111, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(112, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "SHAFTLESS_ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(113, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(114, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "build", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(115, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WHITE_ENVELOPE_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(116, label17);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/block/DyedBlockList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$16", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;", false), Type.getType("(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/DyedBlockList", "<init>", "(Ljava/util/function/Function;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "DYED_ENVELOPE_BLOCKS", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(163, label18);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/block/DyedBlockList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$28", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;", false), Type.getType("(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/DyedBlockList", "<init>", "(Ljava/util/function/Function;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "ENVELOPE_ENCASED_SHAFTS", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(223, label19);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("adjustable_burner");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn("Hot Air Burner");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(226, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "lang", "(Ljava/lang/String;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "stone", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(227, label21);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$29", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(228, label22);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(229, label23);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$30", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(230, label24);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$32", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(231, label25);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$33", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerBlock;)V")});
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(246, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(247, label27);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "pickaxeOnly", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(248, label28);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(249, label29);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$34", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(250, label30);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(262, label31);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(263, label32);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("steam_vent");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "stone", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(264, label33);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$35", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(265, label34);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(266, label35);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$37", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(267, label36);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(278, label37);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(279, label38);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$38", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;)V")});
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(280, label39);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3481", "field_33715", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(281, label40);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$39", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(282, label41);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(291, label42);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(292, label43);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("propeller_bearing");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "stone", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(295, label44);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$40", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label45 = new Label();
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(296, label45);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLineNumber(297, label46);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn(Double.valueOf("2.0"));
Label label47 = new Label();
methodVisitor.visitLabel(label47);
methodVisitor.visitLineNumber(298, label47);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/server/AeroStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$41", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label48 = new Label();
methodVisitor.visitLabel(label48);
methodVisitor.visitLineNumber(299, label48);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label49 = new Label();
methodVisitor.visitLabel(label49);
methodVisitor.visitLineNumber(300, label49);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOrPickaxe", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label50 = new Label();
methodVisitor.visitLabel(label50);
methodVisitor.visitLineNumber(301, label50);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label51 = new Label();
methodVisitor.visitLabel(label51);
methodVisitor.visitLineNumber(302, label51);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$42", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label52 = new Label();
methodVisitor.visitLabel(label52);
methodVisitor.visitLineNumber(303, label52);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label53 = new Label();
methodVisitor.visitLabel(label53);
methodVisitor.visitLineNumber(314, label53);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label54 = new Label();
methodVisitor.visitLabel(label54);
methodVisitor.visitLineNumber(315, label54);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "stone", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label55 = new Label();
methodVisitor.visitLabel(label55);
methodVisitor.visitLineNumber(318, label55);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$43", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label56 = new Label();
methodVisitor.visitLabel(label56);
methodVisitor.visitLineNumber(319, label56);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn(Double.valueOf("2.0"));
Label label57 = new Label();
methodVisitor.visitLabel(label57);
methodVisitor.visitLineNumber(320, label57);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/server/AeroStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label58 = new Label();
methodVisitor.visitLabel(label58);
methodVisitor.visitLineNumber(321, label58);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$44", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label59 = new Label();
methodVisitor.visitLabel(label59);
methodVisitor.visitLineNumber(322, label59);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label60 = new Label();
methodVisitor.visitLabel(label60);
methodVisitor.visitLineNumber(323, label60);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOrPickaxe", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label61 = new Label();
methodVisitor.visitLabel(label61);
methodVisitor.visitLineNumber(324, label61);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label62 = new Label();
methodVisitor.visitLabel(label62);
methodVisitor.visitLineNumber(325, label62);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$45", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label63 = new Label();
methodVisitor.visitLabel(label63);
methodVisitor.visitLineNumber(326, label63);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label64 = new Label();
methodVisitor.visitLabel(label64);
methodVisitor.visitLineNumber(337, label64);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "GYROSCOPIC_PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label65 = new Label();
methodVisitor.visitLabel(label65);
methodVisitor.visitLineNumber(338, label65);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("smart_propeller");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/propeller/small/smart_propeller/SmartPropellerBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "softMetal", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label66 = new Label();
methodVisitor.visitLabel(label66);
methodVisitor.visitLineNumber(341, label66);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label67 = new Label();
methodVisitor.visitLabel(label67);
methodVisitor.visitLineNumber(342, label67);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOrPickaxe", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitLdcInsn(Double.valueOf("4.0"));
Label label68 = new Label();
methodVisitor.visitLabel(label68);
methodVisitor.visitLineNumber(343, label68);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/server/AeroStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$47", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label69 = new Label();
methodVisitor.visitLabel(label69);
methodVisitor.visitLineNumber(344, label69);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label70 = new Label();
methodVisitor.visitLabel(label70);
methodVisitor.visitLineNumber(354, label70);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label71 = new Label();
methodVisitor.visitLabel(label71);
methodVisitor.visitLineNumber(355, label71);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$48", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label72 = new Label();
methodVisitor.visitLabel(label72);
methodVisitor.visitLineNumber(356, label72);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label73 = new Label();
methodVisitor.visitLabel(label73);
methodVisitor.visitLineNumber(367, label73);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "SMART_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label74 = new Label();
methodVisitor.visitLabel(label74);
methodVisitor.visitLineNumber(368, label74);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("andesite_propeller");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "wooden", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label75 = new Label();
methodVisitor.visitLabel(label75);
methodVisitor.visitLineNumber(371, label75);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label76 = new Label();
methodVisitor.visitLabel(label76);
methodVisitor.visitLineNumber(372, label76);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOrPickaxe", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$49", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label77 = new Label();
methodVisitor.visitLabel(label77);
methodVisitor.visitLineNumber(373, label77);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn(Double.valueOf("4.0"));
Label label78 = new Label();
methodVisitor.visitLabel(label78);
methodVisitor.visitLineNumber(374, label78);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/server/AeroStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ICONST_1);
Label label79 = new Label();
methodVisitor.visitLabel(label79);
methodVisitor.visitLineNumber(375, label79);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "directionalBlockProvider", "(Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label80 = new Label();
methodVisitor.visitLabel(label80);
methodVisitor.visitLineNumber(376, label80);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label81 = new Label();
methodVisitor.visitLabel(label81);
methodVisitor.visitLineNumber(377, label81);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$50", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label82 = new Label();
methodVisitor.visitLabel(label82);
methodVisitor.visitLineNumber(378, label82);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label83 = new Label();
methodVisitor.visitLabel(label83);
methodVisitor.visitLineNumber(396, label83);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label84 = new Label();
methodVisitor.visitLabel(label84);
methodVisitor.visitLineNumber(397, label84);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("wooden_propeller");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/propeller/small/wooden/WoodenPropellerBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "wooden", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label85 = new Label();
methodVisitor.visitLabel(label85);
methodVisitor.visitLineNumber(400, label85);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label86 = new Label();
methodVisitor.visitLabel(label86);
methodVisitor.visitLineNumber(401, label86);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOrPickaxe", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$51", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label87 = new Label();
methodVisitor.visitLabel(label87);
methodVisitor.visitLineNumber(402, label87);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn(Double.valueOf("4.0"));
Label label88 = new Label();
methodVisitor.visitLabel(label88);
methodVisitor.visitLineNumber(403, label88);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/server/AeroStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ICONST_1);
Label label89 = new Label();
methodVisitor.visitLabel(label89);
methodVisitor.visitLineNumber(404, label89);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "directionalBlockProvider", "(Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$52", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label90 = new Label();
methodVisitor.visitLabel(label90);
methodVisitor.visitLineNumber(405, label90);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label91 = new Label();
methodVisitor.visitLabel(label91);
methodVisitor.visitLineNumber(412, label91);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label92 = new Label();
methodVisitor.visitLabel(label92);
methodVisitor.visitLineNumber(413, label92);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label93 = new Label();
methodVisitor.visitLabel(label93);
methodVisitor.visitLineNumber(414, label93);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label94 = new Label();
methodVisitor.visitLabel(label94);
methodVisitor.visitLineNumber(415, label94);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("mounted_potato_cannon");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "stone", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label95 = new Label();
methodVisitor.visitLabel(label95);
methodVisitor.visitLineNumber(418, label95);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroBlockStateGen", "directionalPoweredAxisBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label96 = new Label();
methodVisitor.visitLabel(label96);
methodVisitor.visitLineNumber(419, label96);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label97 = new Label();
methodVisitor.visitLabel(label97);
methodVisitor.visitLineNumber(420, label97);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn(Double.valueOf("2.0"));
Label label98 = new Label();
methodVisitor.visitLabel(label98);
methodVisitor.visitLineNumber(421, label98);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/server/AeroStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label99 = new Label();
methodVisitor.visitLabel(label99);
methodVisitor.visitLineNumber(422, label99);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "pickaxeOnly", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label100 = new Label();
methodVisitor.visitLabel(label100);
methodVisitor.visitLineNumber(423, label100);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label101 = new Label();
methodVisitor.visitLabel(label101);
methodVisitor.visitLineNumber(424, label101);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label102 = new Label();
methodVisitor.visitLabel(label102);
methodVisitor.visitLineNumber(425, label102);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label103 = new Label();
methodVisitor.visitLabel(label103);
methodVisitor.visitLineNumber(426, label103);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("levitite");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_2248", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_2248;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$54", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label104 = new Label();
methodVisitor.visitLabel(label104);
methodVisitor.visitLineNumber(427, label104);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_42327", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label105 = new Label();
methodVisitor.visitLabel(label105);
methodVisitor.visitLineNumber(428, label105);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$55", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label106 = new Label();
methodVisitor.visitLabel(label106);
methodVisitor.visitLineNumber(429, label106);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$59", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label107 = new Label();
methodVisitor.visitLabel(label107);
methodVisitor.visitLineNumber(430, label107);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3481", "field_33715", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "LEVITITE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label108 = new Label();
methodVisitor.visitLabel(label108);
methodVisitor.visitLineNumber(443, label108);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$60", "()Lcom/simibubi/create/foundation/block/connected/ConnectedTextureBehaviour;", false), Type.getType("()Lcom/simibubi/create/foundation/block/connected/ConnectedTextureBehaviour;")});
Label label109 = new Label();
methodVisitor.visitLabel(label109);
methodVisitor.visitLineNumber(444, label109);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/CreateRegistrate", "connectedTextures", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableTags", "ALWAYS_CHUNK_RENDERING", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label110 = new Label();
methodVisitor.visitLabel(label110);
methodVisitor.visitLineNumber(445, label110);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullBiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_1747", "<init>", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_1792$class_1793;)V", false), Type.getType("(Lnet/minecraft/class_2248;Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1747;")});
Label label111 = new Label();
methodVisitor.visitLabel(label111);
methodVisitor.visitLineNumber(446, label111);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "(Lcom/tterrag/registrate/util/nullness/NonNullBiFunction;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "LEVITITE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label112 = new Label();
methodVisitor.visitLabel(label112);
methodVisitor.visitLineNumber(447, label112);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$61", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;")});
Label label113 = new Label();
methodVisitor.visitLabel(label113);
methodVisitor.visitLineNumber(448, label113);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label114 = new Label();
methodVisitor.visitLabel(label114);
methodVisitor.visitLineNumber(449, label114);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "build", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label115 = new Label();
methodVisitor.visitLabel(label115);
methodVisitor.visitLineNumber(450, label115);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label116 = new Label();
methodVisitor.visitLabel(label116);
methodVisitor.visitLineNumber(451, label116);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("pearlescent_levitite");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_2248", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_2248;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$63", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label117 = new Label();
methodVisitor.visitLabel(label117);
methodVisitor.visitLineNumber(452, label117);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_42327", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label118 = new Label();
methodVisitor.visitLabel(label118);
methodVisitor.visitLineNumber(453, label118);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$64", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label119 = new Label();
methodVisitor.visitLabel(label119);
methodVisitor.visitLineNumber(454, label119);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$68", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label120 = new Label();
methodVisitor.visitLabel(label120);
methodVisitor.visitLineNumber(455, label120);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3481", "field_33715", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "LEVITITE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label121 = new Label();
methodVisitor.visitLabel(label121);
methodVisitor.visitLineNumber(468, label121);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$69", "()Lcom/simibubi/create/foundation/block/connected/ConnectedTextureBehaviour;", false), Type.getType("()Lcom/simibubi/create/foundation/block/connected/ConnectedTextureBehaviour;")});
Label label122 = new Label();
methodVisitor.visitLabel(label122);
methodVisitor.visitLineNumber(469, label122);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/CreateRegistrate", "connectedTextures", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableTags", "ALWAYS_CHUNK_RENDERING", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label123 = new Label();
methodVisitor.visitLabel(label123);
methodVisitor.visitLineNumber(470, label123);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullBiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_1747", "<init>", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_1792$class_1793;)V", false), Type.getType("(Lnet/minecraft/class_2248;Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1747;")});
Label label124 = new Label();
methodVisitor.visitLabel(label124);
methodVisitor.visitLineNumber(471, label124);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "(Lcom/tterrag/registrate/util/nullness/NonNullBiFunction;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "LEVITITE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label125 = new Label();
methodVisitor.visitLabel(label125);
methodVisitor.visitLineNumber(472, label125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "lambda$static$70", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;")});
Label label126 = new Label();
methodVisitor.visitLabel(label126);
methodVisitor.visitLineNumber(473, label126);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label127 = new Label();
methodVisitor.visitLabel(label127);
methodVisitor.visitLineNumber(474, label127);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "build", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label128 = new Label();
methodVisitor.visitLabel(label128);
methodVisitor.visitLineNumber(475, label128);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PEARLESCENT_LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label129 = new Label();
methodVisitor.visitLabel(label129);
methodVisitor.visitLineNumber(451, label129);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
}
}
