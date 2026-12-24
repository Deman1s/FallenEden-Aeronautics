package asm.dev.simulated_team.simulated.content.blocks.rope.strand.client;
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
public class RopeStrandRenderer$RopeRenderPointDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", null, "java/lang/Record", null);

classWriter.visitSource("RopeStrandRenderer.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer", "RopeRenderPoint", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("orientation", "Lorg/joml/Quaternionf;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("position", "Lorg/joml/Vector3d;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "orientation", "Lorg/joml/Quaternionf;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "position", "Lorg/joml/Vector3d;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lorg/joml/Quaternionf;Lorg/joml/Vector3d;)V", null, null);
methodVisitor.visitParameter("orientation", 0);
methodVisitor.visitParameter("position", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "orientation", "Lorg/joml/Quaternionf;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "position", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("orientation", "Lorg/joml/Quaternionf;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("position", "Lorg/joml/Vector3d;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;"), "orientation;position", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "orientation", "Lorg/joml/Quaternionf;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "position", "Lorg/joml/Vector3d;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;"), "orientation;position", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "orientation", "Lorg/joml/Quaternionf;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "position", "Lorg/joml/Vector3d;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;"), "orientation;position", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "orientation", "Lorg/joml/Quaternionf;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "position", "Lorg/joml/Vector3d;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "orientation", "()Lorg/joml/Quaternionf;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "orientation", "Lorg/joml/Quaternionf;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "position", "()Lorg/joml/Vector3d;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint", "position", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/RopeStrandRenderer$RopeRenderPoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
