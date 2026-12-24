package asm.dev.simulated_team.simulated.mixin.extra_kinetics;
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
public class RotationPropagatorMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", null, "java/lang/Object", null);

classWriter.visitSource("RotationPropagatorMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/kinetics/RotationPropagator;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "ExtraKineticsBlockEntity", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "ExtraKineticsBlock", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$accountForExtraKinetics", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;)Lnet/minecraft/class_2586;", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Lnet/minecraft/class_2586;>;)Lnet/minecraft/class_2586;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "handleRemoved(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)V");
annotationVisitor1.visit(null, "propagateMissingSource(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)V");
annotationVisitor1.visit(null, "findConnectedNeighbour(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lnet/minecraft/class_2338;)Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_1937;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2586");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos");
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "getExtraKinetics", "()Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2586"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2586"});
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("ek", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics;", null, label3, label2, 4);
methodVisitor.visitLocalVariable("instance", "Lnet/minecraft/class_1937;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Lnet/minecraft/class_2586;>;", label0, label5, 2);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label1, label5, 3);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "testSmallCogFrom1", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("fromBE", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(3));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$checkCogStateSmall", "(ZLcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("fromBE", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "testSmallCogTo", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("toBE", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isSmallCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(2));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$checkCogStateSmall", "(ZLcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("toBE", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "testLargeCogFrom", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("fromBE", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isLargeCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$checkCogStateLarge", "(ZLcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("fromBE", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "testLargeCogTo", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", "(Lnet/minecraft/class_2680;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("toBE", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isLargeCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;isLargeCog(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(2));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$checkCogStateLarge", "(ZLcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Boolean;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("toBE", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "changeIRotateShaftFrom", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("levelReader", 0);
methodVisitor.visitParameter("blockPos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitParameter("fromBE", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyReceiver;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/base/IRotate;hasShaftTowards(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(126, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$getNewIRotate", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("instance", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("levelReader", "Lnet/minecraft/class_4538;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("blockPos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("fromBE", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 5);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "changeIRotateShaftTo", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("levelReader", 0);
methodVisitor.visitParameter("blockPos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitParameter("toBe", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyReceiver;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/base/IRotate;hasShaftTowards(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(145, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$getNewIRotate", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("instance", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("levelReader", "Lnet/minecraft/class_4538;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("blockPos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("toBe", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 5);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "changeIRotateAxisFrom", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lnet/minecraft/class_2680;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("fromBE", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyReceiver;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/base/IRotate;getRotationAxis(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/base/IRotate;getRotationAxis(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(164, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$getNewIRotate", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("instance", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("fromBE", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "changeIRotateAxisTo", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lnet/minecraft/class_2680;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("toBe", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyReceiver;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getRotationSpeedModifier(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/kinetics/base/IRotate;getRotationAxis(Lnet/minecraft/class_2680;)Lnet/minecraft/class_2350$class_2351;");
annotationVisitor2.visit("ordinal", Integer.valueOf(2));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(176, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/extra_kinetics/RotationPropagatorMixin", "simulated$getNewIRotate", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("instance", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("toBe", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$addExtraKineticsBlockEntities", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/util/List<Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;>;>;)V", null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("cir", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getConnectedNeighbours(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Ljava/util/List;");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "TAIL");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "getReturnValue", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/List");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(182, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(183, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "getParentBlockEntity", "()Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(184, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "shouldConnectExtraKinetics", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(185, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(187, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"java/util/List", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity"}, 0, null);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
methodVisitor.visitJumpInsn(IFEQ, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "shouldConnectExtraKinetics", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label7);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(188, label9);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "getExtraKinetics", "()Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(189, label10);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNULL, label7);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(190, label11);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(193, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("parent", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label4, label5, 5);
methodVisitor.visitLocalVariable("ekbe", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity;", null, label3, label2, 3);
methodVisitor.visitLocalVariable("extraKinetics", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label10, label7, 5);
methodVisitor.visitLocalVariable("ek", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics;", null, label8, label7, 4);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label12, 0);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/util/List<Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;>;>;", label0, label12, 1);
methodVisitor.visitLocalVariable("list", "Ljava/util/List;", "Ljava/util/List<Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;>;", label1, label12, 2);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$getExtraKineticsBlockPositions", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/util/List<Lnet/minecraft/class_2338;>;>;)V", null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("cir", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getPotentialNeighbourLocations(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Ljava/util/List;");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "TAIL");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(197, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "getReturnValue", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/List");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(198, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_10997", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(199, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "listIterator", "()Ljava/util/ListIterator;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(201, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"java/util/List", "net/minecraft/class_1937", "java/util/ListIterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/ListIterator", "hasNext", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(202, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/ListIterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2338");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(203, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8320", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(204, label8);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos", "<init>", "(Lnet/minecraft/class_2382;)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/ListIterator", "add", "(Ljava/lang/Object;)V", true);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(206, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(207, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("current", "Lnet/minecraft/class_2338;", null, label6, label7, 5);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/util/List<Lnet/minecraft/class_2338;>;>;", label0, label9, 1);
methodVisitor.visitLocalVariable("list", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2338;>;", label1, label9, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label2, label9, 3);
methodVisitor.visitLocalVariable("lIter", "Ljava/util/ListIterator;", "Ljava/util/ListIterator<Lnet/minecraft/class_2338;>;", label3, label9, 4);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$checkCogStateSmall", "(ZLcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", null, null);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("be", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(211, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(212, label2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(214, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(215, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock", "getExtraKineticsRotationConfiguration", "()Lcom/simibubi/create/content/kinetics/base/IRotate;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/simibubi/create/content/kinetics/simpleRelays/ICogWheel");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/content/kinetics/simpleRelays/ICogWheel");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/simibubi/create/content/kinetics/simpleRelays/ICogWheel", "isSmallCog", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitInsn(ICONST_1);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.TOP, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(216, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(214, label7);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("ic", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;", null, label6, label5, 2);
methodVisitor.visitLocalVariable("ekb", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock;", null, label4, label3, 3);
methodVisitor.visitLocalVariable("original", "Z", null, label0, label8, 0);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label8, 1);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$checkCogStateLarge", "(ZLcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Z", null, null);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("be", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(222, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(223, label2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(225, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(226, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock", "getExtraKineticsRotationConfiguration", "()Lcom/simibubi/create/content/kinetics/base/IRotate;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/simibubi/create/content/kinetics/simpleRelays/ICogWheel");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/content/kinetics/simpleRelays/ICogWheel");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/simibubi/create/content/kinetics/simpleRelays/ICogWheel", "isLargeCog", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitInsn(ICONST_1);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.TOP, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(227, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(225, label7);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("ic", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;", null, label6, label5, 2);
methodVisitor.visitLocalVariable("ekb", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock;", null, label4, label3, 3);
methodVisitor.visitLocalVariable("original", "Z", null, label0, label8, 0);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label8, 1);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$getNewIRotate", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)Lcom/simibubi/create/content/kinetics/base/IRotate;", null, null);
methodVisitor.visitParameter("currentRotate", 0);
methodVisitor.visitParameter("be", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(233, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(234, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock", "getExtraKineticsRotationConfiguration", "()Lcom/simibubi/create/content/kinetics/base/IRotate;", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(235, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(233, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/simibubi/create/content/kinetics/base/IRotate"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("ekb", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlock;", null, label2, label1, 2);
methodVisitor.visitLocalVariable("currentRotate", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label4, 1);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
}
}
