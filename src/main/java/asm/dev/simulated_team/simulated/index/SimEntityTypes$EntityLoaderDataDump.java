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
public class SimEntityTypes$EntityLoaderDataDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", null, "java/lang/Record", null);

classWriter.visitSource("SimEntityTypes.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimEntityTypes");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "dev/simulated_team/simulated/index/SimEntityTypes", "EntityLoaderData", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("clientTrackingRange", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("updateFrequency", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("width", "F", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("height", "F", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("eyeHeight", "F", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("sendVelocity", "Z", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("immuneToFire", "Z", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("fixed", "Z", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientTrackingRange", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "updateFrequency", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "width", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "height", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "eyeHeight", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "sendVelocity", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "immuneToFire", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "fixed", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(IIFFFZZZ)V", null, null);
methodVisitor.visitParameter("clientTrackingRange", 0);
methodVisitor.visitParameter("updateFrequency", 0);
methodVisitor.visitParameter("width", 0);
methodVisitor.visitParameter("height", 0);
methodVisitor.visitParameter("eyeHeight", 0);
methodVisitor.visitParameter("sendVelocity", 0);
methodVisitor.visitParameter("immuneToFire", 0);
methodVisitor.visitParameter("fixed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "clientTrackingRange", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "updateFrequency", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "width", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "height", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "eyeHeight", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "sendVelocity", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "immuneToFire", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "fixed", "Z");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("clientTrackingRange", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("updateFrequency", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("width", "F", null, label0, label1, 3);
methodVisitor.visitLocalVariable("height", "F", null, label0, label1, 4);
methodVisitor.visitLocalVariable("eyeHeight", "F", null, label0, label1, 5);
methodVisitor.visitLocalVariable("sendVelocity", "Z", null, label0, label1, 6);
methodVisitor.visitLocalVariable("immuneToFire", "Z", null, label0, label1, 7);
methodVisitor.visitLocalVariable("fixed", "Z", null, label0, label1, 8);
methodVisitor.visitMaxs(2, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;"), "clientTrackingRange;updateFrequency;width;height;eyeHeight;sendVelocity;immuneToFire;fixed", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "clientTrackingRange", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "updateFrequency", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "width", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "height", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "eyeHeight", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "sendVelocity", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "immuneToFire", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "fixed", "Z", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;"), "clientTrackingRange;updateFrequency;width;height;eyeHeight;sendVelocity;immuneToFire;fixed", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "clientTrackingRange", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "updateFrequency", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "width", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "height", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "eyeHeight", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "sendVelocity", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "immuneToFire", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "fixed", "Z", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;"), "clientTrackingRange;updateFrequency;width;height;eyeHeight;sendVelocity;immuneToFire;fixed", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "clientTrackingRange", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "updateFrequency", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "width", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "height", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "eyeHeight", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "sendVelocity", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "immuneToFire", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "fixed", "Z", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientTrackingRange", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "clientTrackingRange", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "updateFrequency", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "updateFrequency", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "width", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "width", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "height", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "height", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "eyeHeight", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "eyeHeight", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "sendVelocity", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "sendVelocity", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "immuneToFire", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "immuneToFire", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fixed", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "fixed", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
