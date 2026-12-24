package asm.dev.simulated_team.simulated.content.blocks.analog_transmission;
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
public class AnalogTransmissionBlockDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "Lcom/simibubi/create/content/kinetics/base/RotatedPillarKineticBlock;Lcom/simibubi/create/foundation/block/IBE<Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity;>;Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock;", "com/simibubi/create/content/kinetics/base/RotatedPillarKineticBlock", new String[] { "com/simibubi/create/foundation/block/IBE", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock" });

classWriter.visitSource("AnalogTransmissionBlock.java", null);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2689$class_2690", "net/minecraft/class_2689", "class_2690", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity", "AnalogTransmissionCogwheel", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "ExtraKineticsBlock", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "placementHelperId", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "POWERED", "Lnet/minecraft/class_2746;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/RotatedPillarKineticBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_4970$class_2251;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", null, null);
methodVisitor.visitParameter("itemStack", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("blockPos", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("interactionHand", 0);
methodVisitor.visitParameter("blockHitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "placementHelperId", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/placement/PlacementHelpers", "get", "(I)Lnet/createmod/catnip/placement/IPlacementHelper;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(49, label2);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/placement/IPlacementHelper", "matchesItem", "(Lnet/minecraft/class_1799;)Z", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(51, label4);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(50, label5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/catnip/placement/IPlacementHelper", "getOffset", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_3965;)Lnet/createmod/catnip/placement/PlacementOffset;", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 8);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(51, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1747");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/placement/PlacementOffset", "placeInWorld", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1747;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", false);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(52, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_1799", "net/createmod/catnip/placement/IPlacementHelper"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/RotatedPillarKineticBlock", "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", false);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(49, label7);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_9062"});
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("itemStack", "Lnet/minecraft/class_1799;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label8, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label8, 3);
methodVisitor.visitLocalVariable("blockPos", "Lnet/minecraft/class_2338;", null, label0, label8, 4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label8, 5);
methodVisitor.visitLocalVariable("interactionHand", "Lnet/minecraft/class_1268;", null, label0, label8, 6);
methodVisitor.visitLocalVariable("blockHitResult", "Lnet/minecraft/class_3965;", null, label0, label8, 7);
methodVisitor.visitLocalVariable("heldItem", "Lnet/minecraft/class_1799;", null, label1, label8, 8);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/catnip/placement/IPlacementHelper;", null, label2, label8, 9);
methodVisitor.visitMaxs(8, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", "(Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;)V", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_2769");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2689$class_2690", "method_11667", "([Lnet/minecraft/class_2769;)Lnet/minecraft/class_2689$class_2690;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/RotatedPillarKineticBlock", "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_2689$class_2690;", "Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;", label0, label2, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/RotatedPillarKineticBlock", "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8045", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8037", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_49803", "(Lnet/minecraft/class_2338;)Z", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getExtraKineticsRotationConfiguration", "()Lcom/simibubi/create/content/kinetics/base/IRotate;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(65, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "EXTRA_COGWHEEL_CONFIG", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRotationAxis", "(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "AXIS", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350$class_2351");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hasShaftTowards", "(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("face", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "AXIS", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_4538;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("face", "Lnet/minecraft/class_2350;", null, label0, label3, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityType", "()Lnet/minecraft/class_2591;", "()Lnet/minecraft/class_2591<+Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockEntityTypes", "SIMPLE_BE", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_1799;)Z", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/simibubi/create/content/kinetics/simpleRelays/CogwheelBlockItem");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("i", "Lnet/minecraft/class_1799;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/placement_helpers/CogwheelPlacementExtension");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("test", "()Ljava/util/function/Predicate;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "lambda$static$0", "(Lnet/minecraft/class_1799;)Z", false), Type.getType("(Lnet/minecraft/class_1799;)Z")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "ANALOG_TRANSMISSION", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(36, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("test", "(Lcom/tterrag/registrate/util/entry/BlockEntry;)Ljava/util/function/Predicate;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Z"), new Handle(Opcodes.H_INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "has", "(Lnet/minecraft/class_2680;)Z", false), Type.getType("(Lnet/minecraft/class_2680;)Z")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/placement_helpers/CogwheelPlacementExtension", "<init>", "(Ljava/util/function/Predicate;Ljava/util/function/Predicate;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/placement/PlacementHelpers", "register", "(Lnet/createmod/catnip/placement/IPlacementHelper;)I", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "placementHelperId", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(38, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
