package asm.dev.simulated_team.simulated.index;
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
public class SimStatsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/index/SimStats", null, "java/lang/Object", null);

classWriter.visitSource("SimStats.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimStats$Stat");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimStats$Stat", "dev/simulated_team/simulated/index/SimStats", "Stat", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "FORMAT_MEALS", "Lnet/minecraft/class_3446;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "CHARACTERS_PER_SHORT_STORY", "D", null, Double.valueOf("30000.0"));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "FORMAT_SHORT_STORIES", "Lnet/minecraft/class_3446;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "INTERACT_WITH_ASSEMBLER", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "INTERACT_WITH_CONTRAPTION_DIAGRAM", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "INTERACT_WITH_HANDLE", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "INTERACT_WITH_STEERING_WHEEL", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "PORTABLE_ENGINES_FED", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "SIMULATED_CONTRAPTIONS_NAMED", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPEWRITER_KEY_PRESSES", "Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimStats;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("interact_with_assembler");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3446", "field_16975", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "INTERACT_WITH_ASSEMBLER", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("interact_with_contraption_diagram");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3446", "field_16975", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "INTERACT_WITH_CONTRAPTION_DIAGRAM", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(29, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("interact_with_handle");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3446", "field_16975", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "INTERACT_WITH_HANDLE", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("interact_with_steering_wheel");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3446", "field_16975", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "INTERACT_WITH_STEERING_WHEEL", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("portable_engines_fed");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimStats", "FORMAT_MEALS", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "PORTABLE_ENGINES_FED", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(32, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("simulated_contraptions_named");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3446", "field_16975", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "SIMULATED_CONTRAPTIONS_NAMED", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(33, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("typewriter_key_presses");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimStats", "FORMAT_SHORT_STORIES", "Lnet/minecraft/class_3446;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimStats", "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "TYPEWRITER_KEY_PRESSES", "Ldev/simulated_team/simulated/index/SimStats$Stat;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(34, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimStats;", null, label0, label8, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "makeCustomStat", "(Ljava/lang/String;Lnet/minecraft/class_3446;)Ldev/simulated_team/simulated/index/SimStats$Stat;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(I)Ljava/lang/String;", null, null);
methodVisitor.visitParameter("val", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("7500.0"));
methodVisitor.visitInsn(DCMPG);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFGE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(16, label2);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "valueOf", "(I)Ljava/lang/String;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitLdcInsn("stat.simulated.format.short_stories");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("30000.0"));
methodVisitor.visitInsn(DDIV);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/lang/LangNumberFormat", "format", "(D)Ljava/lang/String;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43469", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "getString", "()Ljava/lang/String;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(15, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/String"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("val", "I", null, label0, label4, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(I)Ljava/lang/String;", null, null);
methodVisitor.visitParameter("val", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(12, label2);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "valueOf", "(I)Ljava/lang/String;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitLdcInsn("stat.simulated.format.meals");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43469", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "getString", "()Ljava/lang/String;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(11, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/String"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("val", "I", null, label0, label4, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitInvokeDynamicInsn("format", "()Lnet/minecraft/class_3446;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(I)Ljava/lang/String;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimStats", "lambda$static$0", "(I)Ljava/lang/String;", false), Type.getType("(I)Ljava/lang/String;")});
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "FORMAT_MEALS", "Lnet/minecraft/class_3446;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitInvokeDynamicInsn("format", "()Lnet/minecraft/class_3446;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(I)Ljava/lang/String;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimStats", "lambda$static$1", "(I)Ljava/lang/String;", false), Type.getType("(I)Ljava/lang/String;")});
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimStats", "FORMAT_SHORT_STORIES", "Lnet/minecraft/class_3446;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
