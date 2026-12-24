package asm.dev.simulated_team.simulated.mixin.extra_kinetics.goggle_tooltips;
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
public class KineticBlockEntityMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/extra_kinetics/goggle_tooltips/KineticBlockEntityMixin", null, "java/lang/Object", null);

classWriter.visitSource("KineticBlockEntityMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "ExtraKineticsBlockEntity", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/extra_kinetics/goggle_tooltips/KineticBlockEntityMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "simulated$addExtraKineticsInfo", "(Ljava/util/List;ZLorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V", "(Ljava/util/List<Lnet/minecraft/class_2561;>;ZLorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;)V", null);
methodVisitor.visitParameter("tooltip", 0);
methodVisitor.visitParameter("isPlayerSneaking", 0);
methodVisitor.visitParameter("cir", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
annotationVisitor0.visit("remap", Boolean.FALSE);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "addToGoggleTooltip(Ljava/util/List;Z)Z");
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
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(20, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "getExtraKinetics", "()Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(21, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity");
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(22, label4);
methodVisitor.visitTypeInsn(NEW, "java/util/ArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(23, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "addToGoggleTooltip", "(Ljava/util/List;Z)Z", false);
methodVisitor.visitVarInsn(ISTORE, 8);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(24, label6);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(25, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "getReturnValue", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(26, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43473", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(29, label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"dev/simulated_team/simulated/mixin/extra_kinetics/goggle_tooltips/KineticBlockEntityMixin", "java/util/List", Opcodes.INTEGER, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "java/util/ArrayList", Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitLdcInsn("extra_kinetics.information");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "builder", "()Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "getKey", "()Lnet/minecraft/class_2561;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "add", "(Lnet/minecraft/class_2561;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1068", "Lnet/minecraft/class_124;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(30, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(31, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(32, label12);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "addAll", "(Ljava/util/Collection;)Z", true);
methodVisitor.visitInsn(POP);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(33, label13);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "setReturnValue", "(Ljava/lang/Object;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/simulated_team/simulated/mixin/extra_kinetics/goggle_tooltips/KineticBlockEntityMixin", "java/util/List", Opcodes.INTEGER, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable"}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("extraKineticsTooltips", "Ljava/util/ArrayList;", "Ljava/util/ArrayList<Lnet/minecraft/class_2561;>;", label5, label1, 7);
methodVisitor.visitLocalVariable("applied", "Z", null, label6, label1, 8);
methodVisitor.visitLocalVariable("ekb", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity;", null, label4, label1, 6);
methodVisitor.visitLocalVariable("extraKinetics", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label3, label1, 5);
methodVisitor.visitLocalVariable("ek", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics;", null, label2, label1, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/extra_kinetics/goggle_tooltips/KineticBlockEntityMixin;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("tooltip", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label14, 1);
methodVisitor.visitLocalVariable("isPlayerSneaking", "Z", null, label0, label14, 2);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;", label0, label14, 3);
methodVisitor.visitMaxs(6, 9);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
