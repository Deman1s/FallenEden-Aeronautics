package asm.dev.simulated_team.simulated.content.blocks.spring;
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
public class SpringBlock$SizeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "Ljava/lang/Enum<Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;>;Lnet/minecraft/class_3542;", "java/lang/Enum", new String[] { "net/minecraft/class_3542" });

classWriter.visitSource("SpringBlock.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/spring/SpringBlock");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "dev/simulated_team/simulated/content/blocks/spring/SpringBlock", "Size", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SMALL", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MEDIUM", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LARGE", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "name", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "(Ljava/lang/String;)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("name", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(161, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(162, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "name", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(163, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "name", "Ljava/lang/String;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_15434", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(171, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "name", "Ljava/lang/String;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "cycle", "()Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(175, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitInsn(IREM);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "SMALL", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "MEDIUM", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "LARGE", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(154, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SMALL");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("small");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "SMALL", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(155, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MEDIUM");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("medium");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "MEDIUM", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(156, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LARGE");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("large");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "LARGE", "Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(153, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "$values", "()[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(158, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "values", "()[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size", "VALUES", "[Ldev/simulated_team/simulated/content/blocks/spring/SpringBlock$Size;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
