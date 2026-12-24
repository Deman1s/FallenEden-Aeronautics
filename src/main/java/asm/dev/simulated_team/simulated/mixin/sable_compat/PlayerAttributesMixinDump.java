package asm.dev.simulated_team.simulated.mixin.sable_compat;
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
public class PlayerAttributesMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/mixin/sable_compat/PlayerAttributesMixin", null, "java/lang/Object", null);

classWriter.visitSource("PlayerAttributesMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_5135;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("net/minecraft/class_5132$class_5133", "net/minecraft/class_5132", "class_5133", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "simulated$playerSupplier", "Lnet/minecraft/class_5132;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/sable_compat/PlayerAttributesMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$addSablePunchAttributes", "(Lnet/minecraft/class_1299;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V", "(Lnet/minecraft/class_1299<+Lnet/minecraft/class_1309;>;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Lnet/minecraft/class_5132;>;)V", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("cir", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_26873(Lnet/minecraft/class_1299;)Lnet/minecraft/class_5132;");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "RETURN");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("cancellable", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1299", "field_6097", "Lnet/minecraft/class_1299;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableAttributes", "PUNCH_STRENGTH", "Lnet/minecraft/class_6880;");
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableAttributes", "PUNCH_COOLDOWN", "Lnet/minecraft/class_6880;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "getReturnValue", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_5132");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableAttributes", "PUNCH_COOLDOWN", "Lnet/minecraft/class_6880;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5132", "method_27310", "(Lnet/minecraft/class_6880;)Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(35, label5);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(37, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_5132"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/mixin/sable_compat/PlayerAttributesMixin", "simulated$playerSupplier", "Lnet/minecraft/class_5132;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(38, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1657", "method_26956", "()Lnet/minecraft/class_5132$class_5133;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableAttributes", "PUNCH_STRENGTH", "Lnet/minecraft/class_6880;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5132$class_5133", "method_26867", "(Lnet/minecraft/class_6880;)Lnet/minecraft/class_5132$class_5133;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/index/SableAttributes", "PUNCH_COOLDOWN", "Lnet/minecraft/class_6880;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5132$class_5133", "method_26867", "(Lnet/minecraft/class_6880;)Lnet/minecraft/class_5132$class_5133;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5132$class_5133", "method_26866", "()Lnet/minecraft/class_5132;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/mixin/sable_compat/PlayerAttributesMixin", "simulated$playerSupplier", "Lnet/minecraft/class_5132;");
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(40, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/mixin/sable_compat/PlayerAttributesMixin", "simulated$playerSupplier", "Lnet/minecraft/class_5132;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "setReturnValue", "(Ljava/lang/Object;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(41, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_1299;", "Lnet/minecraft/class_1299<+Lnet/minecraft/class_1309;>;", label0, label9, 0);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Lnet/minecraft/class_5132;>;", label0, label9, 1);
methodVisitor.visitLocalVariable("original", "Lnet/minecraft/class_5132;", null, label3, label9, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
