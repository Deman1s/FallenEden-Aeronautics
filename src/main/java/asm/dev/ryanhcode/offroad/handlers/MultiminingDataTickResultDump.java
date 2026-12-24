package asm.dev.ryanhcode.offroad.handlers;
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
public class MultiminingDataTickResultDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "Ljava/lang/Enum<Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;>;", "java/lang/Enum", null);

classWriter.visitSource("MultiminingDataTickResult.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CONTINUE", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "STOP", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "BROKEN", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "$VALUES", "[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "CONTINUE", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "STOP", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "BROKEN", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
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
methodVisitor.visitLineNumber(4, label0);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CONTINUE");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "CONTINUE", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(5, label1);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("STOP");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "STOP", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(6, label2);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("BROKEN");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "BROKEN", "Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(3, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "$values", "()[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/handlers/MultiminingDataTickResult", "$VALUES", "[Ldev/ryanhcode/offroad/handlers/MultiminingDataTickResult;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
