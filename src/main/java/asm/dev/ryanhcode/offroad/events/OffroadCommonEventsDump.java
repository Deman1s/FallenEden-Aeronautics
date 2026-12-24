package asm.dev.ryanhcode.offroad.events;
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
public class OffroadCommonEventsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/events/OffroadCommonEvents", null, "java/lang/Object", null);

classWriter.visitSource("OffroadCommonEvents.java", null);

classWriter.visitInnerClass("net/minecraft/class_9326$class_9327", "net/minecraft/class_9326", "class_9327", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/events/OffroadCommonEvents;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "modifyDefaultComponents", "(Ljava/util/function/BiConsumer;)V", "(Ljava/util/function/BiConsumer<Lnet/minecraft/class_1935;Ljava/util/function/Consumer<Lnet/minecraft/class_9326$class_9327;>;>;)V", null);
methodVisitor.visitParameter("modify", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "FLYWHEEL", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "lambda$modifyDefaultComponents$0", "(Lnet/minecraft/class_9326$class_9327;)V", false), Type.getType("(Lnet/minecraft/class_9326$class_9327;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "LARGE_WATER_WHEEL", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "lambda$modifyDefaultComponents$1", "(Lnet/minecraft/class_9326$class_9327;)V", false), Type.getType("(Lnet/minecraft/class_9326$class_9327;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "CRUSHING_WHEEL", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "lambda$modifyDefaultComponents$2", "(Lnet/minecraft/class_9326$class_9327;)V", false), Type.getType("(Lnet/minecraft/class_9326$class_9327;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(22, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "WATER_WHEEL", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "lambda$modifyDefaultComponents$3", "(Lnet/minecraft/class_9326$class_9327;)V", false), Type.getType("(Lnet/minecraft/class_9326$class_9327;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "MECHANICAL_ROLLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "lambda$modifyDefaultComponents$4", "(Lnet/minecraft/class_9326$class_9327;)V", false), Type.getType("(Lnet/minecraft/class_9326$class_9327;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(24, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("modify", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Lnet/minecraft/class_1935;Ljava/util/function/Consumer<Lnet/minecraft/class_9326$class_9327;>;>;", label0, label6, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "physicsTick", "(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;D)V", null, null);
methodVisitor.visitParameter("physicsSystem", 0);
methodVisitor.visitParameter("timeStep", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem", "getLevel", "()Lnet/minecraft/class_3218;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity", "applyAllBatchedForces", "(Lnet/minecraft/class_3218;D)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(29, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("physicsSystem", "Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("timeStep", "D", null, label0, label3, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label1, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "tickLevelEvent", "(Lnet/minecraft/class_1937;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/server/MultiMiningServerManager", "tick", "(Lnet/minecraft/class_1937;)V", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "tick", "(Lnet/minecraft/class_1937;)V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(37, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$modifyDefaultComponents$4", "(Lnet/minecraft/class_9326$class_9327;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "MECHANICAL_ROLLER", "Ldev/ryanhcode/offroad/content/components/TireLike;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9326$class_9327;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$modifyDefaultComponents$3", "(Lnet/minecraft/class_9326$class_9327;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "WATER_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9326$class_9327;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$modifyDefaultComponents$2", "(Lnet/minecraft/class_9326$class_9327;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "CRUSHING_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9326$class_9327;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$modifyDefaultComponents$1", "(Lnet/minecraft/class_9326$class_9327;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "LARGE_WATER_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9326$class_9327;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$modifyDefaultComponents$0", "(Lnet/minecraft/class_9326$class_9327;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "FLYWHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9326$class_9327;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
