package asm.dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter.screen;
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
public class LinkedTypewriterScreenStubDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreenStub", "Lnet/minecraft/class_465<Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;>;", "net/minecraft/class_465", null);

classWriter.visitSource("LinkedTypewriterScreenStub.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)V", null, null);
methodVisitor.visitParameter("menu", 0);
methodVisitor.visitParameter("inventory", 0);
methodVisitor.visitParameter("title", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_465", "<init>", "(Lnet/minecraft/class_1703;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreenStub;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("menu", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("inventory", "Lnet/minecraft/class_1661;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("title", "Lnet/minecraft/class_2561;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_2389", "(Lnet/minecraft/class_332;FII)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitParameter("mouseX", 0);
methodVisitor.visitParameter("mouseY", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreenStub;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("mouseX", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("mouseY", "I", null, label0, label1, 4);
methodVisitor.visitMaxs(0, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
