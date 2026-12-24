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
public class SimIconsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimIcons", null, "com/simibubi/create/foundation/gui/AllIcons", null);

classWriter.visitSource("SimIcons.java", null);

classWriter.visitInnerClass("net/minecraft/class_4587$class_4665", "net/minecraft/class_4587", "class_4665", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/gui/element/FadableScreenElement", "net/createmod/catnip/gui/element/DelegatedStencilElement", "ElementRenderer", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ICON_ATLAS", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ICON_ATLAS_SIZE", "I", null, Integer.valueOf(64));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "x", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "y", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "iconX", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "iconY", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HALF_EXTEND", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FULL_EXTEND", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ADD_OR_EDIT", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HAMBURGER", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CANCEL", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONFIG", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "KEY_ARROW_UP", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "KEY_ARROW_LEFT", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "KEY_ARROW_DOWN", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "KEY_ARROW_RIGHT", "Ldev/simulated_team/simulated/index/SimIcons;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(II)V", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/gui/AllIcons", "<init>", "(II)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconX", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(38, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconY", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(39, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("x", "I", null, label0, label4, 1);
methodVisitor.visitLocalVariable("y", "I", null, label0, label4, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "next", "()Ldev/simulated_team/simulated/index/SimIcons;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimIcons");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimIcons", "x", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "x", "I");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimIcons", "y", "I");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimIcons", "<init>", "(II)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "newRow", "()Ldev/simulated_team/simulated/index/SimIcons;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "x", "I");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimIcons");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimIcons", "y", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "y", "I");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimIcons", "<init>", "(II)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "bind", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimIcons", "ICON_ATLAS", "Lnet/minecraft/class_2960;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderTexture", "(ILnet/minecraft/class_2960;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Lnet/minecraft/class_332;II)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimIcons", "ICON_ATLAS", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconX", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconY", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 64);
methodVisitor.visitIntInsn(BIPUSH, 64);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_332", "method_25291", "(Lnet/minecraft/class_2960;IIIFFIIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(56, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("x", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("y", "I", null, label0, label2, 3);
methodVisitor.visitMaxs(11, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;I)V", null, null);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("buffer", 0);
methodVisitor.visitParameter("color", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimIcons", "ICON_ATLAS", "Lnet/minecraft/class_2960;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_23028", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4597", "getBuffer", "(Lnet/minecraft/class_1921;)Lnet/minecraft/class_4588;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(60, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_23760", "()Lnet/minecraft/class_4587$class_4665;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587$class_4665", "method_23761", "()Lorg/joml/Matrix4f;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(61, label2);
methodVisitor.visitTypeInsn(NEW, "net/createmod/catnip/theme/Color");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/theme/Color", "<init>", "(I)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(62, label3);
methodVisitor.visitLdcInsn(Integer.valueOf(15728880));
methodVisitor.visitVarInsn(ISTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(63, label4);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(64, label5);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(65, label6);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(66, label7);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(67, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconX", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("64.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitVarInsn(FSTORE, 12);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(68, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconX", "I");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("64.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitVarInsn(FSTORE, 13);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(69, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconY", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("64.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitVarInsn(FSTORE, 14);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(70, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimIcons", "iconY", "I");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("64.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitVarInsn(FSTORE, 15);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(71, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 12);
methodVisitor.visitVarInsn(FLOAD, 14);
methodVisitor.visitLdcInsn(Integer.valueOf(15728880));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimIcons", "vertex", "(Lnet/minecraft/class_4588;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/createmod/catnip/theme/Color;FFI)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(72, label13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 12);
methodVisitor.visitVarInsn(FLOAD, 15);
methodVisitor.visitLdcInsn(Integer.valueOf(15728880));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimIcons", "vertex", "(Lnet/minecraft/class_4588;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/createmod/catnip/theme/Color;FFI)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(73, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 13);
methodVisitor.visitVarInsn(FLOAD, 15);
methodVisitor.visitLdcInsn(Integer.valueOf(15728880));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimIcons", "vertex", "(Lnet/minecraft/class_4588;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/createmod/catnip/theme/Color;FFI)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(74, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 13);
methodVisitor.visitVarInsn(FLOAD, 14);
methodVisitor.visitLdcInsn(Integer.valueOf(15728880));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimIcons", "vertex", "(Lnet/minecraft/class_4588;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/createmod/catnip/theme/Color;FFI)V", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(75, label16);
methodVisitor.visitInsn(RETURN);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label17, 0);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_4587;", null, label0, label17, 1);
methodVisitor.visitLocalVariable("buffer", "Lnet/minecraft/class_4597;", null, label0, label17, 2);
methodVisitor.visitLocalVariable("color", "I", null, label0, label17, 3);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_4588;", null, label1, label17, 4);
methodVisitor.visitLocalVariable("matrix", "Lorg/joml/Matrix4f;", null, label2, label17, 5);
methodVisitor.visitLocalVariable("rgb", "Lnet/createmod/catnip/theme/Color;", null, label3, label17, 6);
methodVisitor.visitLocalVariable("light", "I", null, label4, label17, 7);
methodVisitor.visitLocalVariable("vec1", "Lnet/minecraft/class_243;", null, label5, label17, 8);
methodVisitor.visitLocalVariable("vec2", "Lnet/minecraft/class_243;", null, label6, label17, 9);
methodVisitor.visitLocalVariable("vec3", "Lnet/minecraft/class_243;", null, label7, label17, 10);
methodVisitor.visitLocalVariable("vec4", "Lnet/minecraft/class_243;", null, label8, label17, 11);
methodVisitor.visitLocalVariable("u1", "F", null, label9, label17, 12);
methodVisitor.visitLocalVariable("u2", "F", null, label10, label17, 13);
methodVisitor.visitLocalVariable("v1", "F", null, label11, label17, 14);
methodVisitor.visitLocalVariable("v2", "F", null, label12, label17, 15);
methodVisitor.visitMaxs(8, 16);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "vertex", "(Lnet/minecraft/class_4588;Lorg/joml/Matrix4f;Lnet/minecraft/class_243;Lnet/createmod/catnip/theme/Color;FFI)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("matrix", 0);
methodVisitor.visitParameter("vec", 0);
methodVisitor.visitParameter("rgb", 0);
methodVisitor.visitParameter("u", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitParameter("light", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4588", "method_22918", "(Lorg/joml/Matrix4f;FFF)Lnet/minecraft/class_4588;", true);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(79, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/theme/Color", "getRed", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/theme/Color", "getGreen", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/theme/Color", "getBlue", "()I", false);
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4588", "method_1336", "(IIII)Lnet/minecraft/class_4588;", true);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(80, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4588", "method_22913", "(FF)Lnet/minecraft/class_4588;", true);
methodVisitor.visitVarInsn(ILOAD, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(81, label3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4588", "method_60803", "(I)Lnet/minecraft/class_4588;", true);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(82, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_4588;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("matrix", "Lorg/joml/Matrix4f;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("vec", "Lnet/minecraft/class_243;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("rgb", "Lnet/createmod/catnip/theme/Color;", null, label0, label5, 4);
methodVisitor.visitLocalVariable("u", "F", null, label0, label5, 5);
methodVisitor.visitLocalVariable("v", "F", null, label0, label5, 6);
methodVisitor.visitLocalVariable("light", "I", null, label0, label5, 7);
methodVisitor.visitMaxs(6, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "asStencil", "()Lnet/createmod/catnip/gui/element/DelegatedStencilElement;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitTypeInsn(NEW, "net/createmod/catnip/gui/element/DelegatedStencilElement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/gui/element/DelegatedStencilElement", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("render", "(Ldev/simulated_team/simulated/index/SimIcons;)Lnet/createmod/catnip/gui/element/FadableScreenElement;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_332;IIF)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimIcons", "lambda$asStencil$0", "(Lnet/minecraft/class_332;IIF)V", false), Type.getType("(Lnet/minecraft/class_332;IIF)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/gui/element/DelegatedStencilElement", "withStencilRenderer", "(Lnet/createmod/catnip/gui/element/FadableScreenElement;)Lnet/createmod/catnip/gui/element/DelegatedStencilElement;", false);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/gui/element/DelegatedStencilElement", "withBounds", "(II)Lnet/createmod/catnip/gui/element/RenderElement;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/gui/element/DelegatedStencilElement");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$asStencil$0", "(Lnet/minecraft/class_332;IIF)V", null, null);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("w", 0);
methodVisitor.visitParameter("h", 0);
methodVisitor.visitParameter("alpha", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimIcons", "render", "(Lnet/minecraft/class_332;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimIcons;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_332;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("w", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("h", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("alpha", "F", null, label0, label1, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitLdcInsn("textures/gui/icons.png");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "ICON_ATLAS", "Lnet/minecraft/class_2960;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "x", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitInsn(ICONST_M1);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "y", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(24, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "newRow", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "HALF_EXTEND", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(25, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "FULL_EXTEND", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(26, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "newRow", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "ADD_OR_EDIT", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(27, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "HAMBURGER", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(28, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "CANCEL", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(29, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "CONFIG", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(30, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "newRow", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "KEY_ARROW_UP", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(31, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "KEY_ARROW_LEFT", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(32, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "KEY_ARROW_DOWN", "Ldev/simulated_team/simulated/index/SimIcons;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(33, label12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimIcons", "next", "()Ldev/simulated_team/simulated/index/SimIcons;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimIcons", "KEY_ARROW_RIGHT", "Ldev/simulated_team/simulated/index/SimIcons;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
