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
public class CustomAnimateWorldSectionInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateElementInstruction<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", "dev/simulated_team/simulated/ponder/instructions/CustomAnimateElementInstruction", null);

classWriter.visitSource("CustomAnimateWorldSectionInstruction.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILjava/util/function/BiConsumer;Ljava/util/function/Function;Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)V", "(Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/minecraft/class_243;ILjava/util/function/BiConsumer<Lnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;>;Ljava/util/function/Function<Lnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;>;Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)V", null);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("totalDelta", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("setter", 0);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitParameter("positionFunc", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateElementInstruction", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILjava/util/function/BiConsumer;Ljava/util/function/Function;Ljava/util/function/UnaryOperator;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label2, 1);
methodVisitor.visitLocalVariable("totalDelta", "Lnet/minecraft/class_243;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("setter", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Lnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;>;", label0, label2, 4);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;>;", label0, label2, 5);
methodVisitor.visitLocalVariable("positionFunc", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", null, label0, label2, 6);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "rotate", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", "(Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", null);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("rotation", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("positionFunc", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(I)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "lambda$rotate$0", "(ILnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;)V", false), Type.getType("(Lnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;)V")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "getAnimatedRotation", "()Lnet/minecraft/class_243;", true), Type.getType("(Lnet/createmod/ponder/api/element/WorldSectionElement;)Lnet/minecraft/class_243;")});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILjava/util/function/BiConsumer;Ljava/util/function/Function;Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("rotation", "Lnet/minecraft/class_243;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("positionFunc", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", null, label0, label1, 3);
methodVisitor.visitMaxs(8, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "move", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", "(Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/minecraft/class_243;ILit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)Ldev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction;", null);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("offset", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("positionFunc", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(I)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "lambda$move$1", "(ILnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;)V", false), Type.getType("(Lnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;)V")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "getAnimatedOffset", "()Lnet/minecraft/class_243;", true), Type.getType("(Lnet/createmod/ponder/api/element/WorldSectionElement;)Lnet/minecraft/class_243;")});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/ponder/instructions/CustomAnimateWorldSectionInstruction", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_243;ILjava/util/function/BiConsumer;Ljava/util/function/Function;Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("offset", "Lnet/minecraft/class_243;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("positionFunc", "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;", null, label0, label1, 3);
methodVisitor.visitMaxs(8, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$move$1", "(ILnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;)V", null, null);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("wse", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {Opcodes.INTEGER, "net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243"}, 2, new Object[] {"net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {Opcodes.INTEGER, "net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243"}, 3, new Object[] {"net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "setAnimatedOffset", "(Lnet/minecraft/class_243;Z)V", true);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label3, 0);
methodVisitor.visitLocalVariable("wse", "Lnet/createmod/ponder/api/element/WorldSectionElement;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("v", "Lnet/minecraft/class_243;", null, label0, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$rotate$0", "(ILnet/createmod/ponder/api/element/WorldSectionElement;Lnet/minecraft/class_243;)V", null, null);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("wse", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {Opcodes.INTEGER, "net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243"}, 2, new Object[] {"net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {Opcodes.INTEGER, "net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243"}, 3, new Object[] {"net/createmod/ponder/api/element/WorldSectionElement", "net/minecraft/class_243", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "setAnimatedRotation", "(Lnet/minecraft/class_243;Z)V", true);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label3, 0);
methodVisitor.visitLocalVariable("wse", "Lnet/createmod/ponder/api/element/WorldSectionElement;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("v", "Lnet/minecraft/class_243;", null, label0, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
