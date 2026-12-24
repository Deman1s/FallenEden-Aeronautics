package asm.dev.simulated_team.simulated.content.entities.diagram.screen;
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
public class Greeble$TextureSliceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", null, "java/lang/Record", null);

classWriter.visitSource("Greeble.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/entities/diagram/screen/Greeble");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble", "TextureSlice", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("x", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("y", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("width", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("height", "I", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "x", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "y", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "width", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "height", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/List;)V", "(Ljava/util/List<Ljava/lang/Integer;>;)V", null);
methodVisitor.visitParameter("list", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Integer");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Integer");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Integer");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Integer");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "<init>", "(IIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("list", "Ljava/util/List;", "Ljava/util/List<Ljava/lang/Integer;>;", label0, label2, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(IIII)V", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("width", 0);
methodVisitor.visitParameter("height", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "I");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("y", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("width", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("height", "I", null, label0, label1, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "asList", "()Ljava/util/List;", "()Ljava/util/List<Ljava/lang/Integer;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/List", "of", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;"), "x;y;width;height", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "I", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;"), "x;y;width;height", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "I", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;"), "x;y;width;height", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "I", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "x", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "y", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "width", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "height", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "INT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "listOf", "(II)Lcom/mojang/serialization/Codec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "<init>", "(Ljava/util/List;)V", false), Type.getType("(Ljava/util/List;)Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "asList", "()Ljava/util/List;", false), Type.getType("(Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;)Ljava/util/List;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "xmap", "(Ljava/util/function/Function;Ljava/util/function/Function;)Lcom/mojang/serialization/Codec;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
