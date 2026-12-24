package asm.dev.ryanhcode.offroad.content.components;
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
public class TireLikeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/ryanhcode/offroad/content/components/TireLike", null, "java/lang/Record", null);

classWriter.visitSource("TireLike.java", null);

classWriter.visitInnerClass("com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "com/mojang/serialization/codecs/RecordCodecBuilder", "Instance", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/mojang/datafixers/Products$P5", "com/mojang/datafixers/Products", "P5", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("radius", "F", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("rotation", "Lnet/minecraft/class_243;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("offset", "Lnet/minecraft/class_243;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("model", "Ljava/util/Optional;", "Ljava/util/Optional<Lnet/minecraft/class_2960;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("minimumFriction", "F", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "radius", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "rotation", "Lnet/minecraft/class_243;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "offset", "Lnet/minecraft/class_243;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "model", "Ljava/util/Optional;", "Ljava/util/Optional<Lnet/minecraft/class_2960;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "minimumFriction", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ldev/ryanhcode/offroad/content/components/TireLike;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SMALL_TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LARGE_TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MONSTROUS_TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CRUSHING_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WATER_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FLYWHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LARGE_WATER_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROCKCUTTING_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MECHANICAL_ROLLER", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_2960;F)V", null, null);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("rotation", 0);
methodVisitor.visitParameter("offset", 0);
methodVisitor.visitParameter("model", 0);
methodVisitor.visitParameter("minimumFriction", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "ofNullable", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 1);
methodVisitor.visitLocalVariable("rotation", "Lnet/minecraft/class_243;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("offset", "Lnet/minecraft/class_243;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("model", "Lnet/minecraft/class_2960;", null, label0, label2, 4);
methodVisitor.visitLocalVariable("minimumFriction", "F", null, label0, label2, 5);
methodVisitor.visitMaxs(6, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_2960;)V", null, null);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("rotation", 0);
methodVisitor.visitParameter("offset", 0);
methodVisitor.visitParameter("model", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "ofNullable", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 1);
methodVisitor.visitLocalVariable("rotation", "Lnet/minecraft/class_243;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("offset", "Lnet/minecraft/class_243;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("model", "Lnet/minecraft/class_2960;", null, label0, label2, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(F)V", null, null);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Double.valueOf("90.0"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(11, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FLnet/minecraft/class_2960;)V", null, null);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("model", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Double.valueOf("90.0"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "of", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 1);
methodVisitor.visitLocalVariable("model", "Lnet/minecraft/class_2960;", null, label0, label2, 2);
methodVisitor.visitMaxs(11, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;F)V", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional<Lnet/minecraft/class_2960;>;F)V", null);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("rotation", 0);
methodVisitor.visitParameter("offset", 0);
methodVisitor.visitParameter("model", 0);
methodVisitor.visitParameter("minimumFriction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "radius", "F");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "rotation", "Lnet/minecraft/class_243;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "offset", "Lnet/minecraft/class_243;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "model", "Ljava/util/Optional;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "minimumFriction", "F");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("rotation", "Lnet/minecraft/class_243;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("offset", "Lnet/minecraft/class_243;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("model", "Ljava/util/Optional;", "Ljava/util/Optional<Lnet/minecraft/class_2960;>;", label0, label1, 4);
methodVisitor.visitLocalVariable("minimumFriction", "F", null, label0, label1, 5);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/ryanhcode/offroad/content/components/TireLike;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/content/components/TireLike;"), "radius;rotation;offset;model;minimumFriction", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "radius", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "rotation", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "offset", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "model", "Ljava/util/Optional;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "minimumFriction", "F", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/ryanhcode/offroad/content/components/TireLike;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/content/components/TireLike;"), "radius;rotation;offset;model;minimumFriction", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "radius", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "rotation", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "offset", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "model", "Ljava/util/Optional;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "minimumFriction", "F", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/ryanhcode/offroad/content/components/TireLike;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/content/components/TireLike;"), "radius;rotation;offset;model;minimumFriction", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "radius", "F", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "rotation", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "offset", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "model", "Ljava/util/Optional;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "minimumFriction", "F", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "radius", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "radius", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "rotation", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "rotation", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "offset", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "offset", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "model", "()Ljava/util/Optional;", "()Ljava/util/Optional<Lnet/minecraft/class_2960;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "model", "Ljava/util/Optional;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "minimumFriction", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/components/TireLike", "minimumFriction", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/components/TireLike;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "FLOAT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("radius");
methodVisitor.visitInsn(FCONST_1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/components/TireLike", "radius", "()F", false), Type.getType("(Ldev/ryanhcode/offroad/content/components/TireLike;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_243", "field_38277", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("rotation");
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Double.valueOf("90.0"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(16, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/components/TireLike", "rotation", "()Lnet/minecraft/class_243;", false), Type.getType("(Ldev/ryanhcode/offroad/content/components/TireLike;)Lnet/minecraft/class_243;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_243", "field_38277", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("offset");
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(17, label3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/components/TireLike", "offset", "()Lnet/minecraft/class_243;", false), Type.getType("(Ldev/ryanhcode/offroad/content/components/TireLike;)Lnet/minecraft/class_243;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2960", "field_25139", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("model");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(18, label4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "optionalFieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/components/TireLike", "model", "()Ljava/util/Optional;", false), Type.getType("(Ldev/ryanhcode/offroad/content/components/TireLike;)Ljava/util/Optional;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "FLOAT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("minimumFriction");
methodVisitor.visitInsn(FCONST_0);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(19, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "optionalFieldOf", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/components/TireLike", "minimumFriction", "()F", false), Type.getType("(Ldev/ryanhcode/offroad/content/components/TireLike;)Ljava/lang/Float;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(14, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "group", "(Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;)Lcom/mojang/datafixers/Products$P5;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function5;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;F)V", false), Type.getType("(Ljava/lang/Float;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Ljava/util/Optional;Ljava/lang/Float;)Ldev/ryanhcode/offroad/content/components/TireLike;")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(21, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/datafixers/Products$P5", "apply", "(Lcom/mojang/datafixers/kinds/Applicative;Lcom/mojang/datafixers/util/Function5;)Lcom/mojang/datafixers/kinds/App;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(14, label8);
methodVisitor.visitInsn(ARETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("i", "Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;", null, label0, label9, 0);
methodVisitor.visitMaxs(13, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "lambda$static$0", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", false), Type.getType("(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/codecs/RecordCodecBuilder", "create", "(Ljava/util/function/Function;)Lcom/mojang/serialization/Codec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "CODEC", "Lcom/mojang/serialization/Codec;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "SMALL_TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("0.96875"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(25, label3);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("1.25"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "LARGE_TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(26, label4);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "MONSTROUS_TIRE", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(27, label5);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "CRUSHING_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(28, label6);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "WATER_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(29, label7);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("1.375"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "FLYWHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(30, label8);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("2.4375"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "LARGE_WATER_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(31, label9);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("0.8"));
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Double.valueOf("90.0"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_243", "field_1353", "Lnet/minecraft/class_243;");
methodVisitor.visitLdcInsn("block/rockcutting_wheel/wheel");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_2960;F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "ROCKCUTTING_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(32, label10);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/components/TireLike");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("0.7"));
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_243", "field_1353", "Lnet/minecraft/class_243;");
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("-0.5"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitLdcInsn("block/mechanical_roller/wheel");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(33, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/Create", "asResource", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/components/TireLike", "<init>", "(FLnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_2960;F)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "MECHANICAL_ROLLER", "Ldev/ryanhcode/offroad/content/components/TireLike;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(32, label12);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(12, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
