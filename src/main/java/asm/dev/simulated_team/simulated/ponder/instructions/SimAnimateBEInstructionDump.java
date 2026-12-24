package asm.dev.simulated_team.simulated.ponder.instructions;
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
public class SimAnimateBEInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", null, "net/createmod/ponder/foundation/instruction/TickingInstruction", null);

classWriter.visitSource("SimAnimateBEInstruction.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "location", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "totalDelta", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "setter", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "getter", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "startValue", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "deltaPerTick", "F", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "(Lnet/minecraft/class_2338;FILjava/util/function/BiConsumer;Ljava/util/function/Function;)V", "(Lnet/minecraft/class_2338;FILjava/util/function/BiConsumer<Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;>;Ljava/util/function/Function<Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;>;)V", null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("totalDelta", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("setter", 0);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "<init>", "(ZI)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "location", "Lnet/minecraft/class_2338;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "totalDelta", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "setter", "Ljava/util/function/BiConsumer;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(35, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "getter", "Ljava/util/function/Function;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(36, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("totalDelta", "F", null, label0, label6, 2);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label6, 3);
methodVisitor.visitLocalVariable("setter", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;>;", label0, label6, 4);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;>;", label0, label6, 5);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "torsionSpring", "(Lnet/minecraft/class_2338;FI)Ldev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction;", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("totalDelta", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_2338;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$torsionSpring$1", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;)V", false), Type.getType("(Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;)V")});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_2338;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$torsionSpring$2", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;)Ljava/lang/Float;", false), Type.getType("(Lnet/createmod/ponder/api/level/PonderLevel;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "<init>", "(Lnet/minecraft/class_2338;FILjava/util/function/BiConsumer;Ljava/util/function/Function;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("totalDelta", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label1, 2);
methodVisitor.visitMaxs(7, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "steeringWheel", "(Lnet/minecraft/class_2338;FI)Ldev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction;", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("totalDelta", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_2338;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$steeringWheel$4", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;)V", false), Type.getType("(Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;)V")});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_2338;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$steeringWheel$6", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;)Ljava/lang/Float;", false), Type.getType("(Lnet/createmod/ponder/api/level/PonderLevel;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "<init>", "(Lnet/minecraft/class_2338;FILjava/util/function/BiConsumer;Ljava/util/function/Function;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("totalDelta", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label1, 2);
methodVisitor.visitMaxs(7, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(61, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "getter", "Ljava/util/function/Function;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getWorld", "()Lnet/createmod/ponder/api/level/PonderLevel;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Float");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Float", "floatValue", "()F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "startValue", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(62, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "totalTicks", "I");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNE, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "totalDelta", "F");
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "totalDelta", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "totalTicks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "net/createmod/ponder/foundation/PonderScene"}, 2, new Object[] {"dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", Opcodes.FLOAT});
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "deltaPerTick", "F");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(63, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label6, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(68, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "totalTicks", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "remainingTicks", "I");
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(69, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "setter", "Ljava/util/function/BiConsumer;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getWorld", "()Lnet/createmod/ponder/api/level/PonderLevel;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "startValue", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "deltaPerTick", "F");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(FADD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiConsumer", "accept", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(70, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("elapsed", "I", null, label2, label4, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "castIfPresent", "(Lnet/createmod/ponder/api/level/PonderLevel;Lnet/minecraft/class_2338;Ljava/lang/Class;)Ljava/util/Optional;", "<T:Ljava/lang/Object;>(Lnet/createmod/ponder/api/level/PonderLevel;Lnet/minecraft/class_2338;Ljava/lang/Class<TT;>;)Ljava/util/Optional<TT;>;", null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("beType", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/api/level/PonderLevel", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(74, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "isInstance", "(Ljava/lang/Object;)Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "cast", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "of", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2586"}, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/util/Optional"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("world", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("beType", "Ljava/lang/Class;", "Ljava/lang/Class<TT;>;", label0, label4, 2);
methodVisitor.visitLocalVariable("blockEntity", "Lnet/minecraft/class_2586;", null, label1, label4, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$steeringWheel$6", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;)Ljava/lang/Float;", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "castIfPresent", "(Lnet/createmod/ponder/api/level/PonderLevel;Lnet/minecraft/class_2338;Ljava/lang/Class;)Ljava/util/Optional;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$steeringWheel$5", "(Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;)Ljava/lang/Float;", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "map", "(Ljava/util/function/Function;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "orElse", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Float");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$steeringWheel$5", "(Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;)Ljava/lang/Float;", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity", "targetAngleToUpdate", "F");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$steeringWheel$4", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;)V", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "castIfPresent", "(Lnet/createmod/ponder/api/level/PonderLevel;Lnet/minecraft/class_2338;Ljava/lang/Class;)Ljava/util/Optional;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/lang/Float;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$steeringWheel$3", "(Ljava/lang/Float;Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;)V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "ifPresent", "(Ljava/util/function/Consumer;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Float;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$steeringWheel$3", "(Ljava/lang/Float;Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;)V", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Float", "floatValue", "()F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity", "targetAngleToUpdate", "F");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Float;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlockEntity;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$torsionSpring$2", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;)Ljava/lang/Float;", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "castIfPresent", "(Lnet/createmod/ponder/api/level/PonderLevel;Lnet/minecraft/class_2338;Ljava/lang/Class;)Ljava/util/Optional;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity", "getAngle", "()F", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "map", "(Ljava/util/function/Function;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "orElse", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Float");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$torsionSpring$1", "(Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/level/PonderLevel;Ljava/lang/Float;)V", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "castIfPresent", "(Lnet/createmod/ponder/api/level/PonderLevel;Lnet/minecraft/class_2338;Ljava/lang/Class;)Ljava/util/Optional;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/lang/Float;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/SimAnimateBEInstruction", "lambda$torsionSpring$0", "(Ljava/lang/Float;Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;)V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "ifPresent", "(Ljava/util/function/Consumer;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Float;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$torsionSpring$0", "(Ljava/lang/Float;Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;)V", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Float", "floatValue", "()F", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity", "setAngle", "(F)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Float;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
