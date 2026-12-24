package asm.dev.simulated_team.simulated.content.blocks.nav_table.navigation_target;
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
public class RenderableNavigationTargetDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/content/blocks/nav_table/navigation_target/RenderableNavigationTarget", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget" });

classWriter.visitSource("RenderableNavigationTarget.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "renderInNavTable", "(Lnet/minecraft/class_1799;Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;Lnet/minecraft/class_2680;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter("self", 0);
methodVisitor.visitParameter("navBE", 0);
methodVisitor.visitParameter("navState", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("buffer", 0);
methodVisitor.visitParameter("light", 0);
methodVisitor.visitParameter("overlay", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_1480", "()Lnet/minecraft/class_918;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_811", "field_4319", "Lnet/minecraft/class_811;");
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "method_10997", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_918", "method_23178", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_811;IILnet/minecraft/class_4587;Lnet/minecraft/class_4597;Lnet/minecraft/class_1937;I)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(18, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/RenderableNavigationTarget;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("self", "Lnet/minecraft/class_1799;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("navBE", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("navState", "Lnet/minecraft/class_2680;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label3, 4);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_4587;", null, label0, label3, 5);
methodVisitor.visitLocalVariable("buffer", "Lnet/minecraft/class_4597;", null, label0, label3, 6);
methodVisitor.visitLocalVariable("light", "I", null, label0, label3, 7);
methodVisitor.visitLocalVariable("overlay", "I", null, label0, label3, 8);
methodVisitor.visitLocalVariable("itemRenderer", "Lnet/minecraft/class_918;", null, label1, label3, 9);
methodVisitor.visitMaxs(9, 10);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
