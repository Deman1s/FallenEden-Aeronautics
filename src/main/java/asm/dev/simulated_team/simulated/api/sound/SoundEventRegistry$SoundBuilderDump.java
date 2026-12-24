package asm.dev.simulated_team.simulated.api.sound;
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
public class SoundEventRegistry$SoundBuilderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", null, "java/lang/Object", null);

classWriter.visitSource("SoundEventRegistry.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/api/sound/SoundEventRegistry");

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "SoundBuilder", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundFile$Type", "dev/simulated_team/simulated/api/sound/SoundFile", "Type", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "name", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "volume", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "pitch", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "weight", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "stream", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "attenuationDistance", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "preload", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;Lnet/minecraft/class_2960;)V", null, null);
methodVisitor.visitParameter("this$0", ACC_FINAL | ACC_MANDATED);
methodVisitor.visitParameter("name", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(141, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "volume", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(142, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "pitch", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(143, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "weight", "I");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(144, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "stream", "Z");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(145, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "attenuationDistance", "I");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(146, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "preload", "Z");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(147, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile$Type", "FILE", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(150, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "name", "Lnet/minecraft/class_2960;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(151, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("this$0", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("name", "Lnet/minecraft/class_2960;", null, label0, label10, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;Ljava/lang/String;)V", null, null);
methodVisitor.visitParameter("this$0", ACC_FINAL | ACC_MANDATED);
methodVisitor.visitParameter("name", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(154, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "<init>", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;Lnet/minecraft/class_2960;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(155, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("this$0", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setVolume", "(F)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(158, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "volume", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(159, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setPitch", "(F)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(163, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "pitch", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(164, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setWeight", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("weight", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(168, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "weight", "I");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(169, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("weight", "I", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("stream", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(173, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "stream", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(174, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("stream", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("attenuationDistance", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(178, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "attenuationDistance", "I");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(179, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("attenuationDistance", "I", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setPreload", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("preload", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(183, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "preload", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(184, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("preload", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setType", "(Ldev/simulated_team/simulated/api/sound/SoundFile$Type;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(188, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(189, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "()Ldev/simulated_team/simulated/api/sound/SoundFile;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundFile");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "name", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "volume", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "pitch", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "weight", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "stream", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "attenuationDistance", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "preload", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundFile", "<init>", "(Lnet/minecraft/class_2960;FFIZIZLdev/simulated_team/simulated/api/sound/SoundFile$Type;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
