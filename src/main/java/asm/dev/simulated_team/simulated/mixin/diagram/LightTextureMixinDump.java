package asm.dev.simulated_team.simulated.mixin.diagram;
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
public class LightTextureMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/mixin_interface/diagram/LightTextureExtension" });

classWriter.visitSource("LightTextureMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_765;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "field_4135", "Z", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "field_4138", "Lnet/minecraft/class_1043;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "field_4137", "Lnet/minecraft/class_310;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "field_4133", "Lnet/minecraft/class_1011;", null, null);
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
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/diagram/LightTextureMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_STATIC, "method_46557", "(Lorg/joml/Vector3f;)V", null, null);
methodVisitor.visitParameter("color", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("color", "Lorg/joml/Vector3f;", null, label0, label1, 0);
methodVisitor.visitMaxs(0, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "method_23795", "(F)F", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$getBrightness", "(I)F", null, null);
methodVisitor.visitParameter("lightLevel", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitInsn(I2F);
methodVisitor.visitLdcInsn(Float.valueOf("15.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitVarInsn(FSTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitLdcInsn(Float.valueOf("4.0"));
methodVisitor.visitLdcInsn(Float.valueOf("3.0"));
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(FRETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("lightLevel", "I", null, label0, label2, 0);
methodVisitor.visitLocalVariable("f", "F", null, label1, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "simulated$makeDiagramLightTexture", "(F)V", null, null);
methodVisitor.visitParameter("brightnessMultiplier", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3f");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3f", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"org/joml/Vector3f", Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitIntInsn(BIPUSH, 16);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(46, label4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitIntInsn(BIPUSH, 16);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(47, label7);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "simulated$getBrightness", "(I)F", false);
methodVisitor.visitLdcInsn(Float.valueOf("0.6"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("0.15"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(48, label8);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitLdcInsn(Float.valueOf("0.6"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("0.4"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitLdcInsn(Float.valueOf("0.6"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("0.4"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(49, label9);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("0.6"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitLdcInsn(Float.valueOf("0.4"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitVarInsn(FSTORE, 7);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(50, label10);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "set", "(FFF)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(51, label11);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3f");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("0.99"));
methodVisitor.visitLdcInsn(Float.valueOf("1.12"));
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3f", "<init>", "(FFF)V", false);
methodVisitor.visitLdcInsn(Float.valueOf("0.25"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "lerp", "(Lorg/joml/Vector3fc;F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(52, label12);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "method_46557", "(Lorg/joml/Vector3f;)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(53, label13);
methodVisitor.visitLdcInsn(Float.valueOf("0.55"));
methodVisitor.visitVarInsn(FSTORE, 8);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(54, label14);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3f");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "x", "F");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "method_23795", "(F)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "y", "F");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "method_23795", "(F)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3f", "z", "F");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "method_23795", "(F)F", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3f", "<init>", "(FFF)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(55, label15);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("0.55"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(FF)F", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "lerp", "(Lorg/joml/Vector3fc;F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(56, label16);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3f");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3f", "<init>", "(FFF)V", false);
methodVisitor.visitLdcInsn(Float.valueOf("0.04"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "lerp", "(Lorg/joml/Vector3fc;F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(57, label17);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "method_46557", "(Lorg/joml/Vector3f;)V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(58, label18);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn(Float.valueOf("255.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "mul", "(F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(59, label19);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "mul", "(F)Lorg/joml/Vector3f;", false);
methodVisitor.visitInsn(POP);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(60, label20);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "x", "()F", false);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ISTORE, 10);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(61, label21);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "y", "()F", false);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ISTORE, 11);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(62, label22);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3f", "z", "()F", false);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ISTORE, 12);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(63, label23);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "field_4133", "Lnet/minecraft/class_1011;");
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitLdcInsn(Integer.valueOf(-16777216));
methodVisitor.visitVarInsn(ILOAD, 12);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ILOAD, 11);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ILOAD, 10);
methodVisitor.visitInsn(IOR);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1011", "method_4305", "(III)V", false);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(46, label24);
methodVisitor.visitIincInsn(4, 1);
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(45, label6);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(67, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "field_4135", "Z");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(68, label25);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/mixin/diagram/LightTextureMixin", "field_4138", "Lnet/minecraft/class_1043;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1043", "method_4524", "()V", false);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(69, label26);
methodVisitor.visitInsn(RETURN);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLocalVariable("brightness", "F", null, label8, label24, 5);
methodVisitor.visitLocalVariable("brightnessG", "F", null, label9, label24, 6);
methodVisitor.visitLocalVariable("brightnessB", "F", null, label10, label24, 7);
methodVisitor.visitLocalVariable("gamma", "F", null, label14, label24, 8);
methodVisitor.visitLocalVariable("notGamma", "Lorg/joml/Vector3f;", null, label15, label24, 9);
methodVisitor.visitLocalVariable("r", "I", null, label21, label24, 10);
methodVisitor.visitLocalVariable("g", "I", null, label22, label24, 11);
methodVisitor.visitLocalVariable("b", "I", null, label23, label24, 12);
methodVisitor.visitLocalVariable("y", "I", null, label5, label6, 4);
methodVisitor.visitLocalVariable("x", "I", null, label2, label3, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/diagram/LightTextureMixin;", null, label0, label27, 0);
methodVisitor.visitLocalVariable("brightnessMultiplier", "F", null, label0, label27, 1);
methodVisitor.visitLocalVariable("color", "Lorg/joml/Vector3f;", null, label1, label27, 2);
methodVisitor.visitMaxs(6, 13);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
