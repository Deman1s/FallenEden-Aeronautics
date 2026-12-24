package asm.dev.simulated_team.simulated.mixin.lodestone_compat;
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
public class CompassItemPropertyFunctionMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/mixin/lodestone_compat/CompassItemPropertyFunctionMixin", null, "java/lang/Object", null);

classWriter.visitSource("CompassItemPropertyFunctionMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_7391;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/lodestone_compat/CompassItemPropertyFunctionMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "method_43214", "(Lnet/minecraft/class_1297;JLnet/minecraft/class_2338;)F", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "method_43212", "(IJ)F", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$prioritizeID", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_638;ILnet/minecraft/class_1297;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;)F", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_638;ILnet/minecraft/class_1297;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Float;>;)F", null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("seed", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapmethod/WrapMethod;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_43218(Lnet/minecraft/class_1799;Lnet/minecraft/class_638;ILnet/minecraft/class_1297;)F");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "LODESTONE_COMPASS_SUBLEVEL_TRACKER", "Lnet/minecraft/class_9331;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57826", "(Lnet/minecraft/class_9331;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "LODESTONE_COMPASS_SUBLEVEL_TRACKER", "Lnet/minecraft/class_9331;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57824", "(Lnet/minecraft/class_9331;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/UUID");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "clientPositions", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions");
methodVisitor.visitVarInsn(ASTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(30, label4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "CLIENT_LODESTONE_MAP", "Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/joml/Vector3d");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(31, label5);
methodVisitor.visitVarInsn(ALOAD, 8);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(32, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8510", "()J", false);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3d", "x", "D");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3d", "y", "D");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "org/joml/Vector3d", "z", "D");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2338", "method_49637", "(DDD)Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/mixin/lodestone_compat/CompassItemPropertyFunctionMixin", "method_43214", "(Lnet/minecraft/class_1297;JLnet/minecraft/class_2338;)F", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(33, label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"java/util/UUID", "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "org/joml/Vector3d"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8510", "()J", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/mixin/lodestone_compat/CompassItemPropertyFunctionMixin", "method_43212", "(IJ)F", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(31, label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.FLOAT});
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Float");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Float", "floatValue", "()F", false);
methodVisitor.visitInsn(FRETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("trackerID", "Ljava/util/UUID;", null, label3, label1, 6);
methodVisitor.visitLocalVariable("positions", "Ldev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions;", null, label4, label1, 7);
methodVisitor.visitLocalVariable("pos", "Lorg/joml/Vector3d;", null, label5, label1, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/lodestone_compat/CompassItemPropertyFunctionMixin;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("seed", "I", null, label0, label9, 3);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label9, 4);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Ljava/lang/Float;>;", label0, label9, 5);
methodVisitor.visitMaxs(10, 9);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
