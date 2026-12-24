package asm.dev.simulated_team.simulated.client;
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
public class BlockPropertiesTooltip$ConditionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "Ljava/lang/Enum<Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;>;", "java/lang/Enum", null);

classWriter.visitSource("BlockPropertiesTooltip.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/client/BlockPropertiesTooltip");

classWriter.visitInnerClass("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "Condition", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ALWAYS", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SHIFT", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SHIFT_GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "NEVER", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "allow", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "requireShift", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "requireGoggles", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(194, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "$VALUES", "[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(194, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;IZZZ)V", "(ZZZ)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("allow", ACC_FINAL);
methodVisitor.visitParameter("requireShift", ACC_FINAL);
methodVisitor.visitParameter("requireGoggles", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(205, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(206, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "allow", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(207, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "requireShift", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(208, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "requireGoggles", "Z");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(209, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("allow", "Z", null, label0, label5, 3);
methodVisitor.visitLocalVariable("requireShift", "Z", null, label0, label5, 4);
methodVisitor.visitLocalVariable("requireGoggles", "Z", null, label0, label5, 5);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "test", "(ZZ)Z", null, null);
methodVisitor.visitParameter("shift", 0);
methodVisitor.visitParameter("goggles", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(212, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "allow", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "requireShift", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "requireGoggles", "Z");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("shift", "Z", null, label0, label5, 1);
methodVisitor.visitLocalVariable("goggles", "Z", null, label0, label5, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "allows", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(216, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "allow", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(194, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "ALWAYS", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "SHIFT", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "SHIFT_GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "NEVER", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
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
methodVisitor.visitLineNumber(195, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ALWAYS");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "<init>", "(Ljava/lang/String;IZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "ALWAYS", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(196, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SHIFT");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "<init>", "(Ljava/lang/String;IZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "SHIFT", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(197, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("GOGGLES");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "<init>", "(Ljava/lang/String;IZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(198, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SHIFT_GOGGLES");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "<init>", "(Ljava/lang/String;IZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "SHIFT_GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(199, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("NEVER");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "<init>", "(Ljava/lang/String;IZZZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "NEVER", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(194, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "$values", "()[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "$VALUES", "[Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
