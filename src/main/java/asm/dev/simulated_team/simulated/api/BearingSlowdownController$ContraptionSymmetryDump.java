package asm.dev.simulated_team.simulated.api;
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
public class BearingSlowdownController$ContraptionSymmetryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "Ljava/lang/Enum<Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;>;", "java/lang/Enum", null);

classWriter.visitSource("BearingSlowdownController.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/api/BearingSlowdownController");

classWriter.visitInnerClass("dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "dev/simulated_team/simulated/api/BearingSlowdownController", "ContraptionSymmetry", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "NONE", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "HALF", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "QUARTER", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL, "angle", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "$VALUES", "[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;IF)V", "(F)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("angle", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(188, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(189, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "angle", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(190, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("angle", "F", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAngle", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "angle", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "NONE", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "HALF", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "QUARTER", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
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
methodVisitor.visitLineNumber(182, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("NONE");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("360.0"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "<init>", "(Ljava/lang/String;IF)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "NONE", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(183, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("HALF");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn(Float.valueOf("180.0"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "<init>", "(Ljava/lang/String;IF)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "HALF", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(184, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("QUARTER");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn(Float.valueOf("90.0"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "<init>", "(Ljava/lang/String;IF)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "QUARTER", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(181, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "$values", "()[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "$VALUES", "[Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
