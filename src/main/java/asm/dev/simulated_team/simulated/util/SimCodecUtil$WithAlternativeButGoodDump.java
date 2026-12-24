package asm.dev.simulated_team.simulated.util;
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
public class SimCodecUtil$WithAlternativeButGoodDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "<T:Ljava/lang/Object;>Ljava/lang/Record;Lcom/mojang/serialization/Codec<TT;>;", "java/lang/Record", new String[] { "com/mojang/serialization/Codec" });

classWriter.visitSource("SimCodecUtil.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/util/SimCodecUtil");

classWriter.visitInnerClass("dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "dev/simulated_team/simulated/util/SimCodecUtil", "WithAlternativeButGood", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("first", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<TT;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("second", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<TT;>;");
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "first", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<TT;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "second", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<TT;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Lcom/mojang/serialization/Codec;Lcom/mojang/serialization/Codec;)V", "(Lcom/mojang/serialization/Codec<TT;>;Lcom/mojang/serialization/Codec<TT;>;)V", null);
methodVisitor.visitParameter("first", 0);
methodVisitor.visitParameter("second", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("first", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<TT;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("second", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<TT;>;", label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "decode", "(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", "<T1:Ljava/lang/Object;>(Lcom/mojang/serialization/DynamicOps<TT1;>;TT1;)Lcom/mojang/serialization/DataResult<Lcom/mojang/datafixers/util/Pair<TT;TT1;>;>;", null);
methodVisitor.visitParameter("ops", 0);
methodVisitor.visitParameter("input", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "decode", "(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(43, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/DataResult", "isSuccess", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/mojang/serialization/DataResult"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "decode", "(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/mojang/serialization/DataResult"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("ops", "Lcom/mojang/serialization/DynamicOps;", "Lcom/mojang/serialization/DynamicOps<TT1;>;", label0, label4, 1);
methodVisitor.visitLocalVariable("input", "Ljava/lang/Object;", "TT1;", label0, label4, 2);
methodVisitor.visitLocalVariable("result", "Lcom/mojang/serialization/DataResult;", "Lcom/mojang/serialization/DataResult<Lcom/mojang/datafixers/util/Pair<TT;TT1;>;>;", label1, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "encode", "(Ljava/lang/Object;Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", "<T1:Ljava/lang/Object;>(TT;Lcom/mojang/serialization/DynamicOps<TT1;>;TT1;)Lcom/mojang/serialization/DataResult<TT1;>;", null);
methodVisitor.visitParameter("input", 0);
methodVisitor.visitParameter("ops", 0);
methodVisitor.visitParameter("prefix", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "encode", "(Ljava/lang/Object;Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/DataResult", "isSuccess", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/mojang/serialization/DataResult"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "encode", "(Ljava/lang/Object;Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/mojang/serialization/DataResult"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("input", "Ljava/lang/Object;", "TT;", label0, label4, 1);
methodVisitor.visitLocalVariable("ops", "Lcom/mojang/serialization/DynamicOps;", "Lcom/mojang/serialization/DynamicOps<TT1;>;", label0, label4, 2);
methodVisitor.visitLocalVariable("prefix", "Ljava/lang/Object;", "TT1;", label0, label4, 3);
methodVisitor.visitLocalVariable("result", "Lcom/mojang/serialization/DataResult;", "Lcom/mojang/serialization/DataResult<TT1;>;", label1, label4, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;"), "first;second", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;"), "first;second", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;"), "first;second", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "first", "()Lcom/mojang/serialization/Codec;", "()Lcom/mojang/serialization/Codec<TT;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "first", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "second", "()Lcom/mojang/serialization/Codec;", "()Lcom/mojang/serialization/Codec<TT;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood", "second", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood;", "Ldev/simulated_team/simulated/util/SimCodecUtil$WithAlternativeButGood<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
