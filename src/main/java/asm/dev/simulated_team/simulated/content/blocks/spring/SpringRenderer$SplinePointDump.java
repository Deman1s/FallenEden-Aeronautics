package asm.dev.simulated_team.simulated.content.blocks.spring;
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
public class SpringRenderer$SplinePointDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", null, "java/lang/Record", null);

classWriter.visitSource("SpringRenderer.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/spring/SpringRenderer");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer", "SplinePoint", ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("point", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("normal", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "point", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "normal", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;)V", null, null);
methodVisitor.visitParameter("point", 0);
methodVisitor.visitParameter("normal", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(310, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "point", "Lorg/joml/Vector3dc;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "normal", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("point", "Lorg/joml/Vector3dc;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("normal", "Lorg/joml/Vector3dc;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(310, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;"), "point;normal", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "point", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "normal", "Lorg/joml/Vector3dc;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(310, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;"), "point;normal", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "point", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "normal", "Lorg/joml/Vector3dc;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(310, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;"), "point;normal", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "point", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "normal", "Lorg/joml/Vector3dc;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "point", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(310, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "point", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "normal", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(310, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint", "normal", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/spring/SpringRenderer$SplinePoint;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
