package asm.dev.ryanhcode.offroad.content.items.tire;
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
public class TireItemDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/content/items/tire/TireItem", null, "net/minecraft/class_1792", null);

classWriter.visitSource("TireItem.java", null);

classWriter.visitInnerClass("net/minecraft/class_1792$class_1793", "net/minecraft/class_1792", "class_1793", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1792", "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/items/tire/TireItem;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_1792$class_1793;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_7884", "(Lnet/minecraft/class_1838;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("context", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1838", "method_8036", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(21, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("item.offroad.tire.placement_error");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2583", "field_24360", "Lnet/minecraft/class_2583;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimColors", "NUH_UH_RED", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2583", "method_36139", "(I)Lnet/minecraft/class_2583;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10862", "(Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_7353", "(Lnet/minecraft/class_2561;Z)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1657"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1792", "method_7884", "(Lnet/minecraft/class_1838;)Lnet/minecraft/class_1269;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/items/tire/TireItem;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1838;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label1, label4, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
