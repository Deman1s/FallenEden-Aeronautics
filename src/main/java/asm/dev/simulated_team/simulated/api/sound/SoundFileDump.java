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
public class SoundFileDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/api/sound/SoundFile", null, "java/lang/Record", null);

classWriter.visitSource("SoundFile.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/api/sound/SoundFile$Type");

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundFile$Type", "dev/simulated_team/simulated/api/sound/SoundFile", "Type", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_3542$class_7292", "net/minecraft/class_3542", "class_7292", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "com/mojang/serialization/codecs/RecordCodecBuilder", "Instance", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/mojang/datafixers/Products$P8", "com/mojang/datafixers/Products", "P8", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("name", "Lnet/minecraft/class_2960;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("volume", "F", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("pitch", "F", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("weight", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("stream", "Z", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("attenuationDistance", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("preload", "Z", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "name", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "volume", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "pitch", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "weight", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "stream", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "attenuationDistance", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "preload", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ldev/simulated_team/simulated/api/sound/SoundFile;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SIMPLE_CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ldev/simulated_team/simulated/api/sound/SoundFile;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FULL_CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ldev/simulated_team/simulated/api/sound/SoundFile;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2960;)V", null, null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "()F", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "()F", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "()I", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "()Z", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "()I", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "()Z", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "()Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundFile", "<init>", "(Lnet/minecraft/class_2960;FFIZIZLdev/simulated_team/simulated/api/sound/SoundFile$Type;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(36, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("name", "Lnet/minecraft/class_2960;", null, label0, label2, 1);
methodVisitor.visitMaxs(9, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2960;FFIZIZLdev/simulated_team/simulated/api/sound/SoundFile$Type;)V", null, null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitParameter("weight", 0);
methodVisitor.visitParameter("stream", 0);
methodVisitor.visitParameter("attenuationDistance", 0);
methodVisitor.visitParameter("preload", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Lnet/minecraft/class_2960;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label1, 3);
methodVisitor.visitLocalVariable("weight", "I", null, label0, label1, 4);
methodVisitor.visitLocalVariable("stream", "Z", null, label0, label1, 5);
methodVisitor.visitLocalVariable("attenuationDistance", "I", null, label0, label1, 6);
methodVisitor.visitLocalVariable("preload", "Z", null, label0, label1, 7);
methodVisitor.visitLocalVariable("type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", null, label0, label1, 8);
methodVisitor.visitMaxs(2, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isDefault", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "I");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "()I", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "F");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "()F", false);
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "F");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "()F", false);
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "Z");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "()Z", false);
methodVisitor.visitJumpInsn(IF_ICMPNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "Z");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "()Z", false);
methodVisitor.visitJumpInsn(IF_ICMPNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "I");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(44, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "()I", false);
methodVisitor.visitJumpInsn(IF_ICMPNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(45, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "()Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false);
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(39, label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label9, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/api/sound/SoundFile;"), "name;volume;pitch;weight;stream;attenuationDistance;preload;type", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/api/sound/SoundFile;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/api/sound/SoundFile;"), "name;volume;pitch;weight;stream;attenuationDistance;preload;type", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/api/sound/SoundFile;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/api/sound/SoundFile;"), "name;volume;pitch;weight;stream;attenuationDistance;preload;type", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "name", "()Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "Lnet/minecraft/class_2960;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "volume", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pitch", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "weight", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "stream", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "attenuationDistance", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "preload", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "type", "()Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Ldev/simulated_team/simulated/api/sound/SoundFile;)Lcom/mojang/serialization/DataResult;", null, null);
methodVisitor.visitParameter("sf", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "isDefault", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "()Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/DataResult", "success", "(Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "lambda$static$2", "()Ljava/lang/String;", false), Type.getType("()Ljava/lang/String;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/DataResult", "error", "(Ljava/util/function/Supplier;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/mojang/serialization/DataResult"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("sf", "Ldev/simulated_team/simulated/api/sound/SoundFile;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitLdcInsn("Object is not default");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lnet/minecraft/class_2960;)Lcom/mojang/serialization/DataResult;", null, null);
methodVisitor.visitParameter("rl", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundFile");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundFile", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/DataResult", "success", "(Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("rl", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2960", "field_25139", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("name");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "fieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "name", "()Lnet/minecraft/class_2960;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Lnet/minecraft/class_2960;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "FLOAT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("volume");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(18, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "()F", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "volume", "()F", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "FLOAT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("pitch");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(19, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "()F", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "pitch", "()F", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "INT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("weight");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(20, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "weight", "()I", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/Integer;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "BOOL", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("stream");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(21, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "()Z", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "stream", "()Z", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/Boolean;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "INT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("attenuation_distance");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(22, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "attenuationDistance", "()I", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/Integer;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "BOOL", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("preload");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(23, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "()Z", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "preload", "()Z", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ljava/lang/Boolean;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/api/sound/SoundFile$Type", "values", "()[Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false), Type.getType("()[Ldev/simulated_team/simulated/api/sound/SoundFile$Type;")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(24, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3542", "method_28140", "(Ljava/util/function/Supplier;)Lnet/minecraft/class_3542$class_7292;", true);
methodVisitor.visitLdcInsn("type");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "()Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3542$class_7292", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundFile", "type", "()Ldev/simulated_team/simulated/api/sound/SoundFile$Type;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Ldev/simulated_team/simulated/api/sound/SoundFile$Type;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(16, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "group", "(Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;)Lcom/mojang/datafixers/Products$P8;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function8;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundFile", "<init>", "(Lnet/minecraft/class_2960;FFIZIZLdev/simulated_team/simulated/api/sound/SoundFile$Type;)V", false), Type.getType("(Lnet/minecraft/class_2960;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ldev/simulated_team/simulated/api/sound/SoundFile$Type;)Ldev/simulated_team/simulated/api/sound/SoundFile;")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(26, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/datafixers/Products$P8", "apply", "(Lcom/mojang/datafixers/kinds/Applicative;Lcom/mojang/datafixers/util/Function8;)Lcom/mojang/datafixers/kinds/App;", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(16, label11);
methodVisitor.visitInsn(ARETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("instance", "Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;", null, label0, label12, 0);
methodVisitor.visitMaxs(11, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundFile");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("default");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60656", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile$Type", "FILE", "Ldev/simulated_team/simulated/api/sound/SoundFile$Type;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundFile", "<init>", "(Lnet/minecraft/class_2960;FFIZIZLdev/simulated_team/simulated/api/sound/SoundFile$Type;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "DEFAULT", "Ldev/simulated_team/simulated/api/sound/SoundFile;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "lambda$static$0", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", false), Type.getType("(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/codecs/RecordCodecBuilder", "create", "(Ljava/util/function/Function;)Lcom/mojang/serialization/Codec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "CODEC", "Lcom/mojang/serialization/Codec;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2960", "field_25139", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "lambda$static$1", "(Lnet/minecraft/class_2960;)Lcom/mojang/serialization/DataResult;", false), Type.getType("(Lnet/minecraft/class_2960;)Lcom/mojang/serialization/DataResult;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "lambda$static$3", "(Ldev/simulated_team/simulated/api/sound/SoundFile;)Lcom/mojang/serialization/DataResult;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundFile;)Lcom/mojang/serialization/DataResult;")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "flatXmap", "(Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/mojang/serialization/Codec;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "SIMPLE_CODEC", "Lcom/mojang/serialization/Codec;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(32, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "SIMPLE_CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimCodecUtil", "withAlternative", "(Lcom/mojang/serialization/Codec;Lcom/mojang/serialization/Codec;)Lcom/mojang/serialization/Codec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/api/sound/SoundFile", "FULL_CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(10, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
