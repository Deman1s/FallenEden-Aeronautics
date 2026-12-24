package asm.dev.ryanhcode.offroad.content.blocks.wheel_mount;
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
public class WheelMountBlockEntity$TerrainCastResultDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", null, "java/lang/Record", null);

classWriter.visitSource("WheelMountBlockEntity.java", null);

classWriter.visitNestHost("dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity");

classWriter.visitInnerClass("dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity", "TerrainCastResult", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("maxExtension", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("normal", "Lnet/minecraft/class_2350;", null);
{
annotationVisitor0 = recordComponentVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null);
{
annotationVisitor0 = recordComponentVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("minInteractingBlock", "Lnet/minecraft/class_2338;", null);
{
annotationVisitor0 = recordComponentVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "maxExtension", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "normal", "Lnet/minecraft/class_2350;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "minInteractingBlock", "Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(DLnet/minecraft/class_2350;Ldev/ryanhcode/sable/sublevel/SubLevel;Lnet/minecraft/class_2338;)V", null, null);
methodVisitor.visitParameter("maxExtension", 0);
methodVisitor.visitParameter("normal", 0);
methodVisitor.visitParameter("subLevel", 0);
methodVisitor.visitParameter("minInteractingBlock", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "maxExtension", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "normal", "Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "minInteractingBlock", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("maxExtension", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("normal", "Lnet/minecraft/class_2350;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("minInteractingBlock", "Lnet/minecraft/class_2338;", null, label0, label1, 5);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;"), "maxExtension;normal;subLevel;minInteractingBlock", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "maxExtension", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "normal", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "minInteractingBlock", "Lnet/minecraft/class_2338;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;"), "maxExtension;normal;subLevel;minInteractingBlock", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "maxExtension", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "normal", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "minInteractingBlock", "Lnet/minecraft/class_2338;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;"), "maxExtension;normal;subLevel;minInteractingBlock", new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "maxExtension", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "normal", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "minInteractingBlock", "Lnet/minecraft/class_2338;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "maxExtension", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "maxExtension", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "normal", "()Lnet/minecraft/class_2350;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "normal", "Lnet/minecraft/class_2350;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "subLevel", "()Ldev/ryanhcode/sable/sublevel/SubLevel;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "minInteractingBlock", "()Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(487, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult", "minInteractingBlock", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$TerrainCastResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
