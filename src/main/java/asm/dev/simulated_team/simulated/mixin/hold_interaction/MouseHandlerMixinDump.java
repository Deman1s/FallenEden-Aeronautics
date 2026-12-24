package asm.dev.simulated_team.simulated.mixin.hold_interaction;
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
public class MouseHandlerMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/hold_interaction/MouseHandlerMixin", null, "java/lang/Object", null);

classWriter.visitSource("MouseHandlerMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_312;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "Result", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "Input", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("org/spongepowered/asm/mixin/injection/At$Shift", "org/spongepowered/asm/mixin/injection/At", "Shift", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/hold_interaction/MouseHandlerMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$turnPlayer", "(DLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;DDI)V", null, null);
methodVisitor.visitParameter("d", 0);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("yaw", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitParameter("invert", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_1606(D)V");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("cancellable", Boolean.TRUE);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visitEnum("shift", "Lorg/spongepowered/asm/mixin/injection/At$Shift;", "BEFORE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_746;method_5872(DD)V");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("index", Integer.valueOf(3));
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("index", Integer.valueOf(5));
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("index", Integer.valueOf(13));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_7325", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(23, label2);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "onMouseMove", "(DD)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(24, label3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "cancelled", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(25, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfo", "cancel", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("status", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, label3, label1, 9);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/hold_interaction/MouseHandlerMixin;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("d", "D", null, label0, label5, 1);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("yaw", "D", null, label0, label5, 4);
methodVisitor.visitLocalVariable("pitch", "D", null, label0, label5, 6);
methodVisitor.visitLocalVariable("invert", "I", null, label0, label5, 8);
methodVisitor.visitMaxs(6, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$preOnPress", "(JIIILorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;IJ)V", null, null);
methodVisitor.visitParameter("windowPointer", 0);
methodVisitor.visitParameter("button", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("modifiers", 0);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("l", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_1601(JIII)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_310;method_18506()Lnet/minecraft/class_4071;");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("cancellable", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(7, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(6, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_7325", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(45, label2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Input", "mouse", "(I)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Input;", false);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "onBeforeMouseInput", "(Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Input;II)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(46, label3);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "cancelled", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(47, label4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfo", "cancel", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("status", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, label3, label1, 10);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/hold_interaction/MouseHandlerMixin;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("windowPointer", "J", null, label0, label5, 1);
methodVisitor.visitLocalVariable("button", "I", null, label0, label5, 3);
methodVisitor.visitLocalVariable("action", "I", null, label0, label5, 4);
methodVisitor.visitLocalVariable("modifiers", "I", null, label0, label5, 5);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label5, 6);
methodVisitor.visitLocalVariable("i", "I", null, label0, label5, 7);
methodVisitor.visitLocalVariable("l", "J", null, label0, label5, 8);
methodVisitor.visitMaxs(3, 11);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$preOnScroll", "(JDDLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;DD)V", null, null);
methodVisitor.visitParameter("l", 0);
methodVisitor.visitParameter("d", 0);
methodVisitor.visitParameter("e", 0);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("deltaX", 0);
methodVisitor.visitParameter("deltaY", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_1598(JDD)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_310;method_18506()Lnet/minecraft/class_4071;");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("cancellable", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(3));
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(4));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_7325", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(59, label2);
methodVisitor.visitVarInsn(DLOAD, 8);
methodVisitor.visitVarInsn(DLOAD, 10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "onMouseScroll", "(DD)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(60, label3);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "cancelled", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(61, label4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfo", "cancel", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(64, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("status", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, label3, label1, 12);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/hold_interaction/MouseHandlerMixin;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("l", "J", null, label0, label5, 1);
methodVisitor.visitLocalVariable("d", "D", null, label0, label5, 3);
methodVisitor.visitLocalVariable("e", "D", null, label0, label5, 5);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label5, 7);
methodVisitor.visitLocalVariable("deltaX", "D", null, label0, label5, 8);
methodVisitor.visitLocalVariable("deltaY", "D", null, label0, label5, 10);
methodVisitor.visitMaxs(4, 13);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
