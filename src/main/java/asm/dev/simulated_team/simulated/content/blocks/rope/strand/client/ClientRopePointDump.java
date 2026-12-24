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
public class ClientRopePointDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", null, "java/lang/Record", null);

classWriter.visitSource("ClientRopePoint.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot", "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "Snapshot", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("position", "Lorg/joml/Vector3d;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("previousPosition", "Lorg/joml/Vector3d;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;", "Lit/unimi/dsi/fastutil/objects/ObjectList<Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot;>;");
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "position", "Lorg/joml/Vector3d;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "previousPosition", "Lorg/joml/Vector3d;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;", "Lit/unimi/dsi/fastutil/objects/ObjectList<Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lorg/joml/Vector3d;Lorg/joml/Vector3d;Lit/unimi/dsi/fastutil/objects/ObjectList;)V", "(Lorg/joml/Vector3d;Lorg/joml/Vector3d;Lit/unimi/dsi/fastutil/objects/ObjectList<Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot;>;)V", null);
methodVisitor.visitParameter("position", 0);
methodVisitor.visitParameter("previousPosition", 0);
methodVisitor.visitParameter("snapshots", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "position", "Lorg/joml/Vector3d;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "previousPosition", "Lorg/joml/Vector3d;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("position", "Lorg/joml/Vector3d;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("previousPosition", "Lorg/joml/Vector3d;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;", "Lit/unimi/dsi/fastutil/objects/ObjectList<Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot;>;", label0, label1, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "renderPos", "(FLorg/joml/Vector3d;)Lorg/joml/Vector3d;", null, null);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("dest", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "previousPosition", "Lorg/joml/Vector3d;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3d", "set", "(Lorg/joml/Vector3dc;)Lorg/joml/Vector3d;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "position", "Lorg/joml/Vector3d;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3d", "lerp", "(Lorg/joml/Vector3dc;D)Lorg/joml/Vector3d;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("dest", "Lorg/joml/Vector3d;", null, label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;"), "position;previousPosition;snapshots", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "position", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "previousPosition", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;"), "position;previousPosition;snapshots", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "position", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "previousPosition", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;"), "position;previousPosition;snapshots", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "position", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "previousPosition", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "position", "()Lorg/joml/Vector3d;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "position", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "previousPosition", "()Lorg/joml/Vector3d;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "previousPosition", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "snapshots", "()Lit/unimi/dsi/fastutil/objects/ObjectList;", "()Lit/unimi/dsi/fastutil/objects/ObjectList<Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint$Snapshot;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint", "snapshots", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/strand/client/ClientRopePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
