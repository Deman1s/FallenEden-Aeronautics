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
public class CreateRopeStrandInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/CreateRopeStrandInstruction", "Lnet/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction<Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;>;", "net/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction", null);

classWriter.visitSource("CreateRopeStrandInstruction.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(ILnet/minecraft/class_2350;Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;)V", null, null);
methodVisitor.visitParameter("fadeInTicks", 0);
methodVisitor.visitParameter("fadeInFrom", 0);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction", "<init>", "(ILnet/minecraft/class_2350;Lnet/createmod/ponder/api/element/AnimatedSceneElement;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(10, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/CreateRopeStrandInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("fadeInTicks", "I", null, label0, label2, 1);
methodVisitor.visitLocalVariable("fadeInFrom", "Lnet/minecraft/class_2350;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("element", "Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;)V", null, null);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction", "<init>", "(ILnet/minecraft/class_2350;Lnet/createmod/ponder/api/element/AnimatedSceneElement;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(14, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/CreateRopeStrandInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("element", "Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getElementClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/CreateRopeStrandInstruction;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
