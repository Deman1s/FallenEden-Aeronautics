package asm.dev.ryanhcode.offroad.network.borehead_bearing;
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
public class ClientboundMultiMiningSync$InboundProgressDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", null, "java/lang/Record", null);

classWriter.visitSource("ClientboundMultiMiningSync.java", null);

classWriter.visitNestHost("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync");

classWriter.visitInnerClass("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "InboundProgress", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("invalid", "Z", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("destroyProgress", "B", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "invalid", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "destroyProgress", "B", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(ZB)V", null, null);
methodVisitor.visitParameter("invalid", 0);
methodVisitor.visitParameter("destroyProgress", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "Z");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "destroyProgress", "B");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("invalid", "Z", null, label0, label1, 1);
methodVisitor.visitLocalVariable("destroyProgress", "B", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;"), "invalid;destroyProgress", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "destroyProgress", "B", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;"), "invalid;destroyProgress", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "destroyProgress", "B", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;"), "invalid;destroyProgress", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "Z", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "destroyProgress", "B", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "invalid", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "destroyProgress", "()B", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "destroyProgress", "B");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
