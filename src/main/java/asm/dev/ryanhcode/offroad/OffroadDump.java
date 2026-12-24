package asm.dev.ryanhcode.offroad;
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
public class OffroadDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/Offroad", null, "java/lang/Object", null);

classWriter.visitSource("Offroad.java", null);

classWriter.visitInnerClass("net/createmod/catnip/lang/FontHelper$Palette", "com/simibubi/create/foundation/item/TooltipHelper", "Palette", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/item/ItemDescription$Modifier", "com/simibubi/create/foundation/item/ItemDescription", "Modifier", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MOD_ID", "Ljava/lang/String;", null, "offroad");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LOGGER", "Lorg/slf4j/Logger;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier<Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/Offroad;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "setTooltips", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/tterrag/registrate/providers/ProviderType", "LANG", "Lcom/tterrag/registrate/providers/ProviderType;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadLang", "registrateLang", "(Lcom/tterrag/registrate/providers/RegistrateLangProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/RegistrateLangProvider;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "addDataGenerator", "(Lcom/tterrag/registrate/providers/ProviderType;Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/AbstractRegistrate;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "init", "()V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(42, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlockEntityTypes", "init", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(43, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadEntityTypes", "init", "()V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(44, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "init", "()V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(45, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadItems", "init", "()V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(46, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadSoundEvents", "init", "()V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(47, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/network/OffroadPacketManager", "init", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(48, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadContraptionTypes", "init", "()V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(49, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "listenCommonEvents", "()V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(50, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "register", "()V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(52, label12);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/config/OffroadConfig", "INSTANCE", "Ldev/ryanhcode/offroad/config/OffroadConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/config/OffroadConfig", "getServerConfig", "()Ldev/ryanhcode/offroad/config/server/OffroadServer;", true);
methodVisitor.visitInsn(POP);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(53, label13);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setTooltips", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "lambda$setTooltips$1", "(Lnet/minecraft/class_1792;)Lcom/simibubi/create/foundation/item/TooltipModifier;", false), Type.getType("(Lnet/minecraft/class_1792;)Lcom/simibubi/create/foundation/item/TooltipModifier;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "setTooltipModifierFactory", "(Ljava/util/function/Function;)Lcom/simibubi/create/foundation/data/CreateRegistrate;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "listenCommonEvents", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/platform/SableEventPlatform", "INSTANCE", "Ldev/ryanhcode/sable/platform/SableEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("prePhysicsTick", "()Ldev/ryanhcode/sable/api/event/SablePrePhysicsTickEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;D)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "physicsTick", "(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;D)V", false), Type.getType("(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;D)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/platform/SableEventPlatform", "onPhysicsTick", "(Ldev/ryanhcode/sable/api/event/SablePrePhysicsTickEvent;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(69, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/Offroad", "REGISTRATE", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/tterrag/registrate/util/nullness/NonNullSupplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/registrate/SimulatedRegistrate");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitLdcInsn("offroad");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_43902", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$setTooltips$1", "(Lnet/minecraft/class_1792;)Lcom/simibubi/create/foundation/item/TooltipModifier;", null, null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792", "method_7854", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7932", "()Lnet/minecraft/class_1814;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/lang/FontHelper$Palette", "STANDARD_CREATE", "Lnet/createmod/catnip/lang/FontHelper$Palette;");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(59, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1814", "field_8904", "Lnet/minecraft/class_1814;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(60, label4);
methodVisitor.visitTypeInsn(NEW, "net/createmod/catnip/lang/FontHelper$Palette");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimColors", "EPIC_OURPLE", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/item/TooltipHelper", "styleFromColor", "(I)Lnet/minecraft/class_2583;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1814", "method_58413", "()Lnet/minecraft/class_124;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/item/TooltipHelper", "styleFromColor", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/lang/FontHelper$Palette", "<init>", "(Lnet/minecraft/class_2583;Lnet/minecraft/class_2583;)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(63, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_1814", "net/createmod/catnip/lang/FontHelper$Palette"}, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/item/ItemDescription$Modifier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/item/ItemDescription$Modifier", "<init>", "(Lnet/minecraft/class_1792;Lnet/createmod/catnip/lang/FontHelper$Palette;)V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/item/KineticStats", "create", "(Lnet/minecraft/class_1792;)Lcom/simibubi/create/foundation/item/KineticStats;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/item/TooltipModifier", "mapNull", "(Lcom/simibubi/create/foundation/item/TooltipModifier;)Lcom/simibubi/create/foundation/item/TooltipModifier;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/item/ItemDescription$Modifier", "andThen", "(Lcom/simibubi/create/foundation/item/TooltipModifier;)Lcom/simibubi/create/foundation/item/TooltipModifier;", false);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1792;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("rarity", "Lnet/minecraft/class_1814;", null, label1, label5, 1);
methodVisitor.visitLocalVariable("color", "Lnet/createmod/catnip/lang/FontHelper$Palette;", null, label2, label5, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/registrate/SimulatedRegistrate");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("offroad");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitLdcInsn("offroad");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "<init>", "(Lnet/minecraft/class_2960;Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_5321");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "defaultCreativeTab", "(Lnet/minecraft/class_5321;)Lcom/tterrag/registrate/AbstractRegistrate;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/registrate/SimulatedRegistrate");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitLdcInsn("offroad");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/slf4j/LoggerFactory", "getLogger", "(Ljava/lang/String;)Lorg/slf4j/Logger;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/Offroad", "LOGGER", "Lorg/slf4j/Logger;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "lambda$static$0", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false), Type.getType("()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/LeDok", "lazy", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/Offroad", "REGISTRATE", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
