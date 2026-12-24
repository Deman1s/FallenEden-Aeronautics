package asm.dev.simulated_team.simulated.content.blocks.auger_shaft;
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
public class AugerShaftBlock$BarrelSectionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "Ljava/lang/Enum<Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;>;Lnet/minecraft/class_3542;", "java/lang/Enum", new String[] { "net/minecraft/class_3542" });

classWriter.visitSource("AugerShaftBlock.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock", "BarrelSection", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "FRONT", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MIDDLE", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "END", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SINGLE", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(240, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(240, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection");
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
methodVisitor.visitLineNumber(240, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_15434", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(247, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "java/util/Locale", "ROOT", "Ljava/util/Locale;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "toLowerCase", "(Ljava/util/Locale;)Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(240, label0);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "FRONT", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "MIDDLE", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "END", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "SINGLE", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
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
methodVisitor.visitLineNumber(241, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("FRONT");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "FRONT", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(242, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MIDDLE");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "MIDDLE", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(243, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("END");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "END", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(244, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SINGLE");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "SINGLE", "Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(240, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "$values", "()[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock$BarrelSection;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
