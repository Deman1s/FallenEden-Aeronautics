package asm.dev.simulated_team.simulated.content.entities.honey_glue;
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
public class HoneyGlueItemDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueItem", null, "net/minecraft/class_1792", null);

classWriter.visitSource("HoneyGlueItem.java", null);

classWriter.visitInnerClass("net/minecraft/class_1792$class_1793", "net/minecraft/class_1792", "class_1793", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1792", "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueItem;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_1792$class_1793;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_7885", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;)Z", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("pLevel", 0);
methodVisitor.visitParameter("pPos", 0);
methodVisitor.visitParameter("pPlayer", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueItem;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pLevel", "Lnet/minecraft/class_1937;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pPos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("pPlayer", "Lnet/minecraft/class_1657;", null, label0, label1, 4);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
