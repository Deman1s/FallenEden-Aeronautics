package asm.dev.simulated_team.simulated.mixin.physics_staff;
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
public class GuiGraphicsMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/mixin/physics_staff/GuiGraphicsMixin", null, "java/lang/Object", null);

classWriter.visitSource("GuiGraphicsMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_332;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("net/minecraft/class_4587$class_4665", "net/minecraft/class_4587", "class_4665", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "field_44656", "Lnet/minecraft/class_310;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Final;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "field_44657", "Lnet/minecraft/class_4587;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Final;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/physics_staff/GuiGraphicsMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_51421", "()I", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "method_25294", "(IIIII)V", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$renderPhysicsStaff", "(Lnet/minecraft/class_1309;Lnet/minecraft/class_1937;Lnet/minecraft/class_1799;IIIILcom/llamalad7/mixinextras/injector/wrapoperation/Operation;)V", "(Lnet/minecraft/class_1309;Lnet/minecraft/class_1937;Lnet/minecraft/class_1799;IIIILcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Void;>;)V", null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("seed", 0);
methodVisitor.visitParameter("guiOffset", 0);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapmethod/WrapMethod;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_51425(Lnet/minecraft/class_1309;Lnet/minecraft/class_1937;Lnet/minecraft/class_1799;IIII)V");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "PHYSICS_STAFF", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31574", "(Lnet/minecraft/class_1792;)Z", false);
methodVisitor.visitVarInsn(ISTORE, 9);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitVarInsn(ILOAD, 9);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(39, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_22683", "()Lnet/minecraft/class_1041;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(40, label4);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1041", "method_4495", "()D", false);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(FSTORE, 11);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(41, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/mixin/physics_staff/GuiGraphicsMixin", "field_44657", "Lnet/minecraft/class_4587;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_23760", "()Lnet/minecraft/class_4587$class_4665;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587$class_4665", "method_23761", "()Lorg/joml/Matrix4f;", false);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(42, label6);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3f");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3f", "<init>", "(FFF)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Matrix4fc", "transformPosition", "(Lorg/joml/Vector3f;)Lorg/joml/Vector3f;", true);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(43, label7);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3f");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3f", "<init>", "(FFF)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Matrix4fc", "transformPosition", "(Lorg/joml/Vector3f;)Lorg/joml/Vector3f;", true);
methodVisitor.visitVarInsn(ASTORE, 14);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(44, label8);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(FLOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "mul", "(F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(45, label9);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(FLOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "mul", "(F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(46, label10);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "y", "F");
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "y", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ISTORE, 15);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(47, label11);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "x", "F");
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1041", "method_4506", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "y", "F");
methodVisitor.visitInsn(F2I);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "x", "F");
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "x", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "enableScissor", "(IIII)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(50, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(51, label12);
methodVisitor.visitVarInsn(ILOAD, 9);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label13);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(52, label14);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "disableScissor", "()V", false);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(54, label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("window", "Lnet/minecraft/class_1041;", null, label4, label2, 10);
methodVisitor.visitLocalVariable("scale", "F", null, label5, label2, 11);
methodVisitor.visitLocalVariable("pose", "Lorg/joml/Matrix4fc;", null, label6, label2, 12);
methodVisitor.visitLocalVariable("position", "Lorg/joml/Vector3f;", null, label7, label2, 13);
methodVisitor.visitLocalVariable("corner", "Lorg/joml/Vector3f;", null, label8, label2, 14);
methodVisitor.visitLocalVariable("slotHeight", "I", null, label11, label2, 15);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/physics_staff/GuiGraphicsMixin;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1309;", null, label0, label15, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label15, 2);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label15, 3);
methodVisitor.visitLocalVariable("x", "I", null, label0, label15, 4);
methodVisitor.visitLocalVariable("y", "I", null, label0, label15, 5);
methodVisitor.visitLocalVariable("seed", "I", null, label0, label15, 6);
methodVisitor.visitLocalVariable("guiOffset", "I", null, label0, label15, 7);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Void;>;", label0, label15, 8);
methodVisitor.visitLocalVariable("isStaff", "Z", null, label1, label15, 9);
methodVisitor.visitMaxs(6, 16);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
