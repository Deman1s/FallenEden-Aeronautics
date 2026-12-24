package asm.dev.simulated_team.simulated.util.click_interactions;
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
public class InteractCallbackDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/util/click_interactions/InteractCallback", null, "java/lang/Object", null);

classWriter.visitSource("InteractCallback.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result");

classWriter.visitNestMember("dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings");

classWriter.visitNestMember("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input");

classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "KeyMappings", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "Input", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "Result", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "filterInteract", "(Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Input;IILdev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("clickInteraction", 0);
methodVisitor.visitParameter("input", 0);
methodVisitor.visitParameter("modifiers", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("associatedMappings", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input", "matches", "(Lnet/minecraft/class_304;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(16, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "onAttack", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input", "matches", "(Lnet/minecraft/class_304;)Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(18, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "onPick", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(20, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input", "matches", "(Lnet/minecraft/class_304;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "onUse", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", true);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result"});
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("clickInteraction", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("input", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Input;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("modifiers", "I", null, label0, label7, 2);
methodVisitor.visitLocalVariable("action", "I", null, label0, label7, 3);
methodVisitor.visitLocalVariable("associatedMappings", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label7, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onPick", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("modifiers", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("middleKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("modifiers", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("action", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("middleKey", "Lnet/minecraft/class_304;", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onAttack", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("modifiers", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("leftKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("modifiers", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("action", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("leftKey", "Lnet/minecraft/class_304;", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onUse", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("modifiers", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("rightKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("modifiers", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("action", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("rightKey", "Lnet/minecraft/class_304;", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onScroll", "(DD)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("deltaX", 0);
methodVisitor.visitParameter("deltaY", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("deltaX", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("deltaY", "D", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onMouseMove", "(DD)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("yaw", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("yaw", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pitch", "D", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientTick", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_746;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_746;", null, label0, label1, 2);
methodVisitor.visitMaxs(0, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
