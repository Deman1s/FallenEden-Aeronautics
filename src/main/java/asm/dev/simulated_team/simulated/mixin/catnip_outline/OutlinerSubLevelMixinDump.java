package asm.dev.simulated_team.simulated.mixin.catnip_outline;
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
public class OutlinerSubLevelMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/catnip_outline/OutlinerSubLevelMixin", null, "java/lang/Object", null);

classWriter.visitSource("OutlinerSubLevelMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/createmod/catnip/outliner/Outliner;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "simulated$orientation", "Lorg/joml/Quaternionf;", null, null);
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
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/catnip_outline/OutlinerSubLevelMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$renderInSubLevel", "(Lnet/createmod/catnip/outliner/Outline;Lnet/minecraft/class_4587;Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_243;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation;)V", "(Lnet/createmod/catnip/outliner/Outline;Lnet/minecraft/class_4587;Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_243;FLcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Void;>;)V", null);
methodVisitor.visitParameter("outline", 0);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("buffer", 0);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("pt", 0);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "lambda$renderOutlines$0(FLnet/minecraft/class_4587;Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_243;Ljava/lang/Object;Lnet/createmod/catnip/outliner/Outliner$OutlineEntry;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/createmod/catnip/outliner/Outline;render(Lnet/minecraft/class_4587;Lnet/createmod/catnip/render/SuperRenderTypeBuffer;Lnet/minecraft/class_243;F)V");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/createmod/catnip/outliner/AABBOutline");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1687", "Lnet/minecraft/class_638;");
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/mixin/catnip_outline/AABBOutlineAccessor");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/mixin/catnip_outline/AABBOutlineAccessor", "simulated$getBb", "()Lnet/minecraft/class_238;", true);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(44, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_1005", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2338", "method_49638", "(Lnet/minecraft/class_2374;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "getContainingClient", "(Lnet/minecraft/class_2382;)Ldev/ryanhcode/sable/sublevel/ClientSubLevel;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(47, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"dev/ryanhcode/sable/sublevel/ClientSubLevel", "net/minecraft/class_310"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(48, label8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(49, label9);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(51, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/ClientSubLevel", "renderPose", "()Ldev/ryanhcode/sable/companion/math/Pose3dc;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(52, label10);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/companion/math/Pose3dc", "position", "()Lorg/joml/Vector3dc;", true);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(53, label11);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/companion/math/Pose3dc", "rotationPoint", "()Lorg/joml/Vector3dc;", true);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(54, label12);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/companion/math/Pose3dc", "scale", "()Lorg/joml/Vector3dc;", true);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(55, label13);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_22903", "()V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(56, label14);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "x", "()D", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "y", "()D", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "z", "()D", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_46416", "(FFF)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(57, label15);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/mixin/catnip_outline/OutlinerSubLevelMixin", "simulated$orientation", "Lorg/joml/Quaternionf;");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/companion/math/Pose3dc", "orientation", "()Lorg/joml/Quaterniondc;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Quaternionf", "set", "(Lorg/joml/Quaterniondc;)Lorg/joml/Quaternionf;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_22907", "(Lorg/joml/Quaternionf;)V", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(58, label16);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "x", "()D", true);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "y", "()D", true);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "z", "()D", true);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_22905", "(FFF)V", false);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(59, label17);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "x", "()D", true);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "y", "()D", true);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "z", "()D", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(60, label18);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4587", "method_22909", "()V", false);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(61, label19);
methodVisitor.visitInsn(RETURN);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label5, label3, 8);
methodVisitor.visitLocalVariable("outline", "Lnet/createmod/catnip/outliner/Outline;", null, label0, label20, 0);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_4587;", null, label0, label20, 1);
methodVisitor.visitLocalVariable("buffer", "Lnet/createmod/catnip/render/SuperRenderTypeBuffer;", null, label0, label20, 2);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_243;", null, label0, label20, 3);
methodVisitor.visitLocalVariable("pt", "F", null, label0, label20, 4);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Void;>;", label0, label20, 5);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/ClientSubLevel;", null, label1, label20, 6);
methodVisitor.visitLocalVariable("mc", "Lnet/minecraft/class_310;", null, label2, label20, 7);
methodVisitor.visitLocalVariable("pose", "Ldev/ryanhcode/sable/companion/math/Pose3dc;", null, label10, label20, 8);
methodVisitor.visitLocalVariable("position", "Lorg/joml/Vector3dc;", null, label11, label20, 9);
methodVisitor.visitLocalVariable("rotationPoint", "Lorg/joml/Vector3dc;", null, label12, label20, 10);
methodVisitor.visitLocalVariable("scale", "Lorg/joml/Vector3dc;", null, label13, label20, 11);
methodVisitor.visitMaxs(12, 12);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitTypeInsn(NEW, "org/joml/Quaternionf");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Quaternionf", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/mixin/catnip_outline/OutlinerSubLevelMixin", "simulated$orientation", "Lorg/joml/Quaternionf;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
