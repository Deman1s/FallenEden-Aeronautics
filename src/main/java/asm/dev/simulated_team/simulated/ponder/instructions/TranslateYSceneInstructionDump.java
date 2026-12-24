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
public class TranslateYSceneInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", null, "net/createmod/ponder/foundation/instruction/TickingInstruction", null);

classWriter.visitSource("TranslateYSceneInstruction.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(0, "yOffset", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "oldY", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "ticks", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "progress", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "smoothing", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FI)V", null, null);
methodVisitor.visitParameter("yOffset", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(F)F"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "lambda$new$0", "(F)F", false), Type.getType("(F)F")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "<init>", "(FILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("yOffset", "F", null, label0, label2, 1);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label2, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)V", null, null);
methodVisitor.visitParameter("yOffset", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("smoothing", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "<init>", "(ZI)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(22, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "yOffset", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(23, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "ticks", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(24, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "smoothing", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(25, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("yOffset", "F", null, label0, label5, 1);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label5, 2);
methodVisitor.visitLocalVariable("smoothing", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", null, label0, label5, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onScheduled", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "onScheduled", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/mixin_interface/ponder/PonderSceneExtension");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/mixin_interface/ponder/PonderSceneExtension", "simulated$setYOffset", "(F)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(30, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getYOffset", "()F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "oldY", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "progress", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "progress", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "progress", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "progress", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "ticks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15363", "(FFF)F", false);
methodVisitor.visitVarInsn(FSTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(42, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "smoothing", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/floats/FloatUnaryOperator", "apply", "(F)F", true);
methodVisitor.visitVarInsn(FSTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(43, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "yOffset", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "oldY", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction", "oldY", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(FSTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(44, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/mixin_interface/ponder/PonderSceneExtension");
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/mixin_interface/ponder/PonderSceneExtension", "simulated$setYOffset", "(F)V", true);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(45, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/TranslateYSceneInstruction;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("percentage", "F", null, label3, label7, 2);
methodVisitor.visitLocalVariable("currentScale", "F", null, label5, label7, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "(F)F", null, null);
methodVisitor.visitParameter("f", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("f", "F", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
