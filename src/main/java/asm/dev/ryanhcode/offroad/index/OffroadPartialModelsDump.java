package asm.dev.ryanhcode.offroad.index;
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
public class OffroadPartialModelsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/index/OffroadPartialModels", null, "java/lang/Object", null);

classWriter.visitSource("OffroadPartialModels.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIODE_LEFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIODE_RIGHT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TELE_OUTER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TELE_INNER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TELE_MOUNT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPRING_UPPER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPRING_MIDDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPRING_LOWER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROCK_CUTTING_WHEEL_WHEEL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/index/OffroadPartialModels;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModel", "of", "(Lnet/minecraft/class_2960;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "entity", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"entity/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModel", "of", "(Lnet/minecraft/class_2960;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"item/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModel", "of", "(Lnet/minecraft/class_2960;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(7, label0);
methodVisitor.visitLdcInsn("wheel_mount/diode_left");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "DIODE_LEFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(8, label1);
methodVisitor.visitLdcInsn("wheel_mount/diode_right");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "DIODE_RIGHT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(9, label2);
methodVisitor.visitLdcInsn("wheel_mount/tele_outer");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "TELE_OUTER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(10, label3);
methodVisitor.visitLdcInsn("wheel_mount/tele_inner");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "TELE_INNER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(11, label4);
methodVisitor.visitLdcInsn("wheel_mount/mount");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "TELE_MOUNT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(12, label5);
methodVisitor.visitLdcInsn("wheel_mount/spring_upper");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "SPRING_UPPER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(13, label6);
methodVisitor.visitLdcInsn("wheel_mount/spring_middle");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "SPRING_MIDDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(14, label7);
methodVisitor.visitLdcInsn("wheel_mount/spring_lower");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "SPRING_LOWER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(15, label8);
methodVisitor.visitLdcInsn("rockcutting_wheel/wheel");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "ROCK_CUTTING_WHEEL_WHEEL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
