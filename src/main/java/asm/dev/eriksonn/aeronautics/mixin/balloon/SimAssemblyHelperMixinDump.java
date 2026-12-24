package asm.dev.eriksonn.aeronautics.mixin.balloon;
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
public class SimAssemblyHelperMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/mixin/balloon/SimAssemblyHelperMixin", null, "java/lang/Object", null);

classWriter.visitSource("SimAssemblyHelperMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Ldev/simulated_team/simulated/util/SimAssemblyHelper;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/ryanhcode/sable/api/SubLevelAssemblyHelper$AssemblyTransform", "dev/ryanhcode/sable/api/SubLevelAssemblyHelper", "AssemblyTransform", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/balloon/SimAssemblyHelperMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "aeronautics$needsBitSet", "(Lnet/minecraft/class_1937;Ldev/ryanhcode/sable/sublevel/SubLevel;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2470;ZLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Ldev/ryanhcode/sable/api/SubLevelAssemblyHelper$AssemblyTransform;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("toDisassemble", 0);
methodVisitor.visitParameter("subLevelAnchor", 0);
methodVisitor.visitParameter("disassemblyGoal", 0);
methodVisitor.visitParameter("rotation", 0);
methodVisitor.visitParameter("playSound", 0);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("transform", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "disassembleSubLevel(Lnet/minecraft/class_1937;Ldev/ryanhcode/sable/sublevel/SubLevel;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2470;Z)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ldev/ryanhcode/sable/sublevel/SubLevel;getPlot()Ldev/ryanhcode/sable/sublevel/plot/LevelPlot;");
annotationVisitor2.visit("ordinal", Integer.valueOf(1));
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(8, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(7, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "getBalloons", "()Ljava/lang/Iterable;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Iterable", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon");
methodVisitor.visitVarInsn(ASTORE, 10);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(36, label4);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "getControllerPos", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(37, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/SubLevel", "getPlot", "()Ldev/ryanhcode/sable/sublevel/plot/LevelPlot;", false);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10263", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10260", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/plot/LevelPlot", "contains", "(DD)Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(38, label7);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "setAssembling", "(Ldev/ryanhcode/sable/api/SubLevelAssemblyHelper$AssemblyTransform;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(39, label8);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(41, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(42, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("controllerPos", "Lnet/minecraft/class_2338;", null, label5, label6, 11);
methodVisitor.visitLocalVariable("balloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", null, label4, label6, 10);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("toDisassemble", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("subLevelAnchor", "Lnet/minecraft/class_2338;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("disassemblyGoal", "Lnet/minecraft/class_2338;", null, label0, label9, 3);
methodVisitor.visitLocalVariable("rotation", "Lnet/minecraft/class_2470;", null, label0, label9, 4);
methodVisitor.visitLocalVariable("playSound", "Z", null, label0, label9, 5);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label9, 6);
methodVisitor.visitLocalVariable("transform", "Ldev/ryanhcode/sable/api/SubLevelAssemblyHelper$AssemblyTransform;", null, label0, label9, 7);
methodVisitor.visitLocalVariable("balloonMap", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;", null, label1, label9, 8);
methodVisitor.visitMaxs(5, 12);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
