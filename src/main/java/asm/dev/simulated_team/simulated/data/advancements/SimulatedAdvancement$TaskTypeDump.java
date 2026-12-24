package asm.dev.simulated_team.simulated.data.advancements;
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
public class SimulatedAdvancement$TaskTypeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "Ljava/lang/Enum<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;>;", "java/lang/Enum", null);

classWriter.visitSource("SimulatedAdvancement.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement");

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "TaskType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SILENT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "NORMAL", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "EXPERT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "advancementType", "Lnet/minecraft/class_189;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "toast", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "announce", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "hide", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(217, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "$VALUES", "[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(217, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILnet/minecraft/class_189;ZZZ)V", "(Lnet/minecraft/class_189;ZZZ)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("advancementType", ACC_FINAL);
methodVisitor.visitParameter("toast", ACC_FINAL);
methodVisitor.visitParameter("announce", ACC_FINAL);
methodVisitor.visitParameter("hide", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(229, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(230, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "advancementType", "Lnet/minecraft/class_189;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(231, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "toast", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(232, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "announce", "Z");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(233, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "hide", "Z");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(234, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("advancementType", "Lnet/minecraft/class_189;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("toast", "Z", null, label0, label6, 4);
methodVisitor.visitLocalVariable("announce", "Z", null, label0, label6, 5);
methodVisitor.visitLocalVariable("hide", "Z", null, label0, label6, 6);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(217, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SILENT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NORMAL", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "EXPERT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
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
methodVisitor.visitLineNumber(218, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SILENT");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_189", "field_1254", "Lnet/minecraft/class_189;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "<init>", "(Ljava/lang/String;ILnet/minecraft/class_189;ZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SILENT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(219, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("NORMAL");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_189", "field_1254", "Lnet/minecraft/class_189;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "<init>", "(Ljava/lang/String;ILnet/minecraft/class_189;ZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NORMAL", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(220, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("NOISY");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_189", "field_1254", "Lnet/minecraft/class_189;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "<init>", "(Ljava/lang/String;ILnet/minecraft/class_189;ZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(221, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("EXPERT");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_189", "field_1249", "Lnet/minecraft/class_189;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "<init>", "(Ljava/lang/String;ILnet/minecraft/class_189;ZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "EXPERT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(222, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SECRET");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_189", "field_1249", "Lnet/minecraft/class_189;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "<init>", "(Ljava/lang/String;ILnet/minecraft/class_189;ZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(217, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "$values", "()[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "$VALUES", "[Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(8, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
