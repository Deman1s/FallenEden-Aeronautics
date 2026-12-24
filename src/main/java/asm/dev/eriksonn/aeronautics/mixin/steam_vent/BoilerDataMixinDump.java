package asm.dev.eriksonn.aeronautics.mixin.steam_vent;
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
public class BoilerDataMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", null, "java/lang/Object", null);

classWriter.visitSource("BoilerDataMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/fluids/tank/BoilerData;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/spongepowered/asm/mixin/injection/At$Shift", "org/spongepowered/asm/mixin/injection/At", "Shift", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "attachedEngines", "I", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "passiveEngineEfficiency", "F", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "aeronautics$attachedVents", "I", null, null);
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
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getEngineEfficiency", "(I)F", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "isPassive", "(I)Z", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$countVents1", "(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;Lcom/llamalad7/mixinextras/sugar/ref/LocalIntRef;)V", "(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;Lcom/llamalad7/mixinextras/sugar/ref/LocalIntRef;)V", null);
methodVisitor.visitParameter("controller", 0);
methodVisitor.visitParameter("cir", 0);
methodVisitor.visitParameter("prevVents", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "evaluate(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "HEAD");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Share;", false);
annotationVisitor0.visit("value", "prevVents");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalIntRef", "set", "(I)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("controller", "Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;", label0, label3, 2);
methodVisitor.visitLocalVariable("prevVents", "Lcom/llamalad7/mixinextras/sugar/ref/LocalIntRef;", null, label0, label3, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$countVents2", "(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;Lnet/minecraft/class_2680;)V", "(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;Lnet/minecraft/class_2680;)V", null);
methodVisitor.visitParameter("controller", 0);
methodVisitor.visitParameter("cir", 0);
methodVisitor.visitParameter("attachedState", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "evaluate(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/tterrag/registrate/util/entry/BlockEntry;has(Lnet/minecraft/class_2680;)Z");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visit("remap", Boolean.TRUE);
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "has", "(Lnet/minecraft/class_2680;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(67, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(69, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("controller", "Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;", label0, label3, 2);
methodVisitor.visitLocalVariable("attachedState", "Lnet/minecraft/class_2680;", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$countVents3", "(ZLcom/llamalad7/mixinextras/sugar/ref/LocalIntRef;)Z", null, null);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("prevVents", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyReturnValue;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "evaluate(Lcom/simibubi/create/content/fluids/tank/FluidTankBlockEntity;)Z");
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
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lcom/llamalad7/mixinextras/sugar/Share;", false);
annotationVisitor0.visit("value", "prevVents");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalIntRef", "get", "()I", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPEQ, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("original", "Z", null, label0, label4, 1);
methodVisitor.visitLocalVariable("prevVents", "Lcom/llamalad7/mixinextras/sugar/ref/LocalIntRef;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$activeWithVents", "(Z)Z", null, null);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyReturnValue;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "isActive()Z");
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
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFLE, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("original", "Z", null, label0, label4, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$ventEfficiency", "(I)I", null, null);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyExpressionValue;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "getEngineEfficiency(I)F");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "FIELD");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/fluids/tank/BoilerData;attachedEngines:I");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("original", "I", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$countSteamConsumer1", "(I)I", null, null);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/ModifyExpressionValue;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "addToGoggleTooltip(Ljava/util/List;ZI)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "FIELD");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/fluids/tank/BoilerData;attachedEngines:I");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "FIELD");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/fluids/tank/BoilerData;attachedEngines:I");
annotationVisitor2.visit("ordinal", Integer.valueOf(2));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(97, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("original", "I", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$trueMaxSU1", "(Lcom/simibubi/create/content/fluids/tank/BoilerData;I)F", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("boilerSize", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Redirect;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "addToGoggleTooltip(Ljava/util/List;ZI)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/fluids/tank/BoilerData;getEngineEfficiency(I)F");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "isPassive", "(I)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "passiveEngineEfficiency", "F");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.FLOAT});
methodVisitor.visitInsn(FRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("instance", "Lcom/simibubi/create/content/fluids/tank/BoilerData;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("boilerSize", "I", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$trueMaxSU2", "(II)I", null, null);
methodVisitor.visitParameter("boilerLevel", 0);
methodVisitor.visitParameter("attachedEngines", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Redirect;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "addToGoggleTooltip(Ljava/util/List;ZI)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ljava/lang/Math;max(II)I");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("boilerLevel", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("attachedEngines", "I", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$reformatBoilerTooltip", "(Ljava/util/List;ZILorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;DI)V", "(Ljava/util/List<Lnet/minecraft/class_2561;>;ZILorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;DI)V", null);
methodVisitor.visitParameter("tooltip", 0);
methodVisitor.visitParameter("isPlayerSneaking", 0);
methodVisitor.visitParameter("boilerSize", 0);
methodVisitor.visitParameter("cir", 0);
methodVisitor.visitParameter("totalSU", 0);
methodVisitor.visitParameter("boilerLevel", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "addToGoggleTooltip(Ljava/util/List;ZI)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/createmod/catnip/lang/LangBuilder;forGoggles(Ljava/util/List;)V");
annotationVisitor2.visitEnum("shift", "Lorg/spongepowered/asm/mixin/injection/At$Shift;", "AFTER");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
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
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(123, label0);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/CreateLang", "number", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitLdcInsn("generic.unit.stress");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(124, label1);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitVarInsn(ISTORE, 7);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(125, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "isPassive", "(I)Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "getEngineEfficiency", "(I)F", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "passiveEngineEfficiency", "F");
methodVisitor.visitInsn(FDIV);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "getEngineEfficiency", "(I)F", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.FLOAT});
methodVisitor.visitVarInsn(FSTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(126, label5);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "attachedEngines", "I");
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(DSTORE, 9);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(127, label6);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(DSTORE, 11);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(128, label7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFGT, label8);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFLE, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(129, label8);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {Opcodes.FLOAT, Opcodes.DOUBLE, Opcodes.DOUBLE}, 0, null);
methodVisitor.visitLdcInsn("tooltip.capacity_used");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;)V", false);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(132, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFLE, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(133, label11);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/CreateLang", "number", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitLdcInsn("generic.unit.stress");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(134, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(135, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(136, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "space", "()Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(138, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "attachedEngines", "I");
methodVisitor.visitInsn(ICONST_1);
Label label16 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(139, label17);
methodVisitor.visitLdcInsn("boiler.via_one_engine");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/CreateLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label18 = new Label();
methodVisitor.visitJumpInsn(GOTO, label18);
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(140, label16);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/createmod/catnip/lang/LangBuilder"});
methodVisitor.visitLdcInsn("boiler.via_engines");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "attachedEngines", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/CreateLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitLabel(label18);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", Opcodes.DOUBLE, Opcodes.INTEGER, Opcodes.FLOAT, Opcodes.DOUBLE, Opcodes.DOUBLE}, 2, new Object[] {"net/createmod/catnip/lang/LangBuilder", "net/createmod/catnip/lang/LangBuilder"});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(141, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(137, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "add", "(Lnet/createmod/catnip/lang/LangBuilder;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(143, label21);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(146, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label22 = new Label();
methodVisitor.visitJumpInsn(IFLE, label22);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(147, label23);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/CreateLang", "number", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitLdcInsn("generic.unit.stress");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(148, label24);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(149, label25);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(150, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "space", "()Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(152, label27);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitInsn(ICONST_1);
Label label28 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label28);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(153, label29);
methodVisitor.visitLdcInsn("boiler.via_one_vent");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label30 = new Label();
methodVisitor.visitJumpInsn(GOTO, label30);
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(154, label28);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/createmod/catnip/lang/LangBuilder"});
methodVisitor.visitLdcInsn("boiler.via_vents");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitLabel(label30);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "java/util/List", Opcodes.INTEGER, Opcodes.INTEGER, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", Opcodes.DOUBLE, Opcodes.INTEGER, Opcodes.FLOAT, Opcodes.DOUBLE, Opcodes.DOUBLE}, 2, new Object[] {"net/createmod/catnip/lang/LangBuilder", "net/createmod/catnip/lang/LangBuilder"});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(155, label31);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(151, label32);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "add", "(Lnet/createmod/catnip/lang/LangBuilder;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(157, label33);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(160, label22);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable", "setReturnValue", "(Ljava/lang/Object;)V", false);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(161, label34);
methodVisitor.visitInsn(RETURN);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label35, 0);
methodVisitor.visitLocalVariable("tooltip", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label35, 1);
methodVisitor.visitLocalVariable("isPlayerSneaking", "Z", null, label0, label35, 2);
methodVisitor.visitLocalVariable("boilerSize", "I", null, label0, label35, 3);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;", label0, label35, 4);
methodVisitor.visitLocalVariable("totalSU", "D", null, label0, label35, 5);
methodVisitor.visitLocalVariable("boilerLevel", "I", null, label0, label35, 7);
methodVisitor.visitLocalVariable("efficiency", "F", null, label5, label35, 8);
methodVisitor.visitLocalVariable("engineSU", "D", null, label6, label35, 9);
methodVisitor.visitLocalVariable("ventSU", "D", null, label7, label35, 11);
methodVisitor.visitMaxs(6, 13);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$clearVents", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "clear()V");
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
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(166, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$writeVentData", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;Lnet/minecraft/class_2487;)V", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Lnet/minecraft/class_2487;>;Lnet/minecraft/class_2487;)V", null);
methodVisitor.visitParameter("cir", 0);
methodVisitor.visitParameter("nbt", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "write()Lnet/minecraft/class_2487;");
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
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(170, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("SimVents");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10569", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(171, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Lnet/minecraft/class_2487;>;", label0, label2, 1);
methodVisitor.visitLocalVariable("nbt", "Lnet/minecraft/class_2487;", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$readVentData", "(Lnet/minecraft/class_2487;ILorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("nbt", 0);
methodVisitor.visitParameter("boilerSize", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "read(Lnet/minecraft/class_2487;I)V");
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
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(175, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("SimVents");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10550", "(Ljava/lang/String;)I", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin", "aeronautics$attachedVents", "I");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(176, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/steam_vent/BoilerDataMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("nbt", "Lnet/minecraft/class_2487;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("boilerSize", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label2, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
