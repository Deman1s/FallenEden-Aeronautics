package asm.dev.simulated_team.simulated.mixin.ponder;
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
public class WorldSectionElementImplMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/ponder/WorldSectionElementImplMixin", null, "java/lang/Object", null);

classWriter.visitSource("WorldSectionElementImplMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/createmod/ponder/foundation/element/WorldSectionElementImpl;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/ponder/WorldSectionElementImplMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fixRotateY", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation;D)Ldev/engine_room/flywheel/lib/transform/Rotate;", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;D)Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("rotZ", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "transformMS(Lnet/minecraft/class_4587;F)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;rotateYDegrees(F)Ldev/engine_room/flywheel/lib/transform/Rotate;");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateZDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/ponder/WorldSectionElementImplMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("instance", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("v", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;", label0, label1, 3);
methodVisitor.visitLocalVariable("rotZ", "D", null, label0, label1, 4);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fixRotateZ", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation;D)Ldev/engine_room/flywheel/lib/transform/Rotate;", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;D)Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("rotY", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "transformMS(Lnet/minecraft/class_4587;F)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;rotateZDegrees(F)Ldev/engine_room/flywheel/lib/transform/Rotate;");
annotationVisitor2.visit("ordinal", Integer.valueOf(0));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(2));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateYDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/ponder/WorldSectionElementImplMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("instance", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("v", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;", label0, label1, 3);
methodVisitor.visitLocalVariable("rotY", "D", null, label0, label1, 4);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fixUnRotateY", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation;D)Ldev/engine_room/flywheel/lib/transform/Rotate;", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;D)Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("rotZ", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "transformMS(Lnet/minecraft/class_4587;F)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;rotateYDegrees(F)Ldev/engine_room/flywheel/lib/transform/Rotate;");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(DNEG);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateZDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/ponder/WorldSectionElementImplMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("instance", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("v", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;", label0, label1, 3);
methodVisitor.visitLocalVariable("rotZ", "D", null, label0, label1, 4);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "fixUnRotateZ", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation;D)Ldev/engine_room/flywheel/lib/transform/Rotate;", "(Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;D)Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("rotY", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "transformMS(Lnet/minecraft/class_4587;F)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;rotateZDegrees(F)Ldev/engine_room/flywheel/lib/transform/Rotate;");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(2));
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(DNEG);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateYDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/ponder/WorldSectionElementImplMixin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("instance", "Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("v", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ldev/engine_room/flywheel/lib/transform/Rotate<Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;>;>;", label0, label1, 3);
methodVisitor.visitLocalVariable("rotY", "D", null, label0, label1, 4);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
