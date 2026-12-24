package asm.dev.eriksonn.aeronautics.mixin.propeller_collision;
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
public class ContraptionColliderMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/eriksonn/aeronautics/mixin/propeller_collision/ContraptionColliderMixin", null, "java/lang/Object", null);

classWriter.visitSource("ContraptionColliderMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/contraptions/ContraptionCollider;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/propeller_collision/ContraptionColliderMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "collide", "(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;)Lnet/minecraft/class_243;", null, null);
methodVisitor.visitParameter("p_20273_", 0);
methodVisitor.visitParameter("e", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p_20273_", "Lnet/minecraft/class_243;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("e", "Lnet/minecraft/class_1297;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "sable$removeInitialDeltaMovement", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;Lnet/minecraft/class_1297;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;)V", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;Lnet/minecraft/class_1297;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;)V", null);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("contraptionEntity", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("previousDeltaMovement", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_1297;method_5805()Z");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Share;", false);
annotationVisitor0.visit("value", "previousDeltaMovement");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalRef", "set", "(Ljava/lang/Object;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("contraptionEntity", "Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("previousDeltaMovement", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;", label0, label2, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "sable$saveInitialDeltaMovement", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;Lnet/minecraft/class_1297;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;)V", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;Lnet/minecraft/class_1297;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;)V", null);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("contraptionEntity", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("previousDeltaMovement", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_1297;method_18798()Lnet/minecraft/class_243;");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(0));
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Share;", false);
annotationVisitor0.visit("value", "previousDeltaMovement");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/contraption/PropellerBearingContraptionEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/contraption/PropellerBearingContraptionEntity");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(47, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/contraption/PropellerBearingContraptionEntity", "getBearingEntity", "()Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity", "getDirectionIndependentSpeed", "()F", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "abs", "(F)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitLdcInsn(Double.valueOf("32.0"));
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLE, label1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(49, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalRef", "set", "(Ljava/lang/Object;)V", true);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("bearing", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity;", null, label3, label1, 5);
methodVisitor.visitLocalVariable("propeller", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/contraption/PropellerBearingContraptionEntity;", null, label2, label1, 4);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("contraptionEntity", "Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("previousDeltaMovement", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;", label0, label5, 3);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "sable$setDeltaMovement", "(Lnet/minecraft/class_1297;Lnet/minecraft/class_243;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;)V", "(Lnet/minecraft/class_1297;Lnet/minecraft/class_243;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;)V", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("deltaMovement", 0);
methodVisitor.visitParameter("previousDeltaMovement", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Redirect;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_1297;method_18799(Lnet/minecraft/class_243;)V");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Share;", false);
annotationVisitor0.visit("value", "previousDeltaMovement");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalRef", "get", "()Ljava/lang/Object;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(60, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalRef", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_243");
methodVisitor.visitLdcInsn(Double.valueOf("0.75"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_35590", "(Lnet/minecraft/class_243;D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_18799", "(Lnet/minecraft/class_243;)V", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(62, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_18799", "(Lnet/minecraft/class_243;)V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(64, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("instance", "Lnet/minecraft/class_1297;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("deltaMovement", "Lnet/minecraft/class_243;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("previousDeltaMovement", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;", label0, label4, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "sable$overrideCollisionStrength", "(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;)Lnet/minecraft/class_243;", "(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;)Lnet/minecraft/class_243;", null);
methodVisitor.visitParameter("vec", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("contraptionEntity", 0);
methodVisitor.visitParameter("previousDeltaMovement", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Redirect;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "collideEntities(Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/contraptions/ContraptionCollider;collide(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;)Lnet/minecraft/class_243;");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("argsOnly", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Share;", false);
annotationVisitor0.visit("value", "previousDeltaMovement");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/sugar/ref/LocalRef", "get", "()Ljava/lang/Object;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/mixin/propeller_collision/ContraptionColliderMixin", "collide", "(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;)Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.2"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/mixin/propeller_collision/ContraptionColliderMixin", "collide", "(Lnet/minecraft/class_243;Lnet/minecraft/class_1297;)Lnet/minecraft/class_243;", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_243"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("vec", "Lnet/minecraft/class_243;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("contraptionEntity", "Lcom/simibubi/create/content/contraptions/AbstractContraptionEntity;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("previousDeltaMovement", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef;", "Lcom/llamalad7/mixinextras/sugar/ref/LocalRef<Lnet/minecraft/class_243;>;", label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
