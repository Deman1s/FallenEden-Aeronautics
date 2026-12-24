package asm.falleneden.aero.compat.event.client;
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
public class FogEvents$FogDataDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "falleneden/aero/compat/event/client/FogEvents$FogData", null, "java/lang/Object", null);

classWriter.visitSource("FogEvents.java", null);

classWriter.visitNestHost("falleneden/aero/compat/event/client/FogEvents");

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$FogData", "falleneden/aero/compat/event/client/FogEvents", "FogData", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "farPlaneDistance", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "nearPlaneDistance", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "fogShape", "Lnet/minecraft/class_6854;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FFLnet/minecraft/class_6854;)V", null, null);
methodVisitor.visitParameter("nearPlaneDistance", 0);
methodVisitor.visitParameter("farPlaneDistance", 0);
methodVisitor.visitParameter("fogShape", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(60, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "setFarPlaneDistance", "(F)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(61, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "setNearPlaneDistance", "(F)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(62, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "setFogShape", "(Lnet/minecraft/class_6854;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(63, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("nearPlaneDistance", "F", null, label0, label5, 1);
methodVisitor.visitLocalVariable("farPlaneDistance", "F", null, label0, label5, 2);
methodVisitor.visitLocalVariable("fogShape", "Lnet/minecraft/class_6854;", null, label0, label5, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getFarPlaneDistance", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "farPlaneDistance", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getNearPlaneDistance", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "nearPlaneDistance", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getFogShape", "()Lnet/minecraft/class_6854;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "fogShape", "Lnet/minecraft/class_6854;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setFarPlaneDistance", "(F)V", null, null);
methodVisitor.visitParameter("distance", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "farPlaneDistance", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(79, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("distance", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setNearPlaneDistance", "(F)V", null, null);
methodVisitor.visitParameter("distance", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "nearPlaneDistance", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(83, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("distance", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setFogShape", "(Lnet/minecraft/class_6854;)V", null, null);
methodVisitor.visitParameter("shape", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "fogShape", "Lnet/minecraft/class_6854;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(87, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("shape", "Lnet/minecraft/class_6854;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "scaleFarPlaneDistance", "(F)V", null, null);
methodVisitor.visitParameter("factor", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "farPlaneDistance", "F");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitFieldInsn(PUTFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "farPlaneDistance", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(91, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("factor", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "scaleNearPlaneDistance", "(F)V", null, null);
methodVisitor.visitParameter("factor", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "nearPlaneDistance", "F");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitFieldInsn(PUTFIELD, "falleneden/aero/compat/event/client/FogEvents$FogData", "nearPlaneDistance", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(95, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("factor", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
