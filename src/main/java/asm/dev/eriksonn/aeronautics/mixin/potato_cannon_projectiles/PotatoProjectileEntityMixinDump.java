package asm.dev.eriksonn.aeronautics.mixin.potato_cannon_projectiles;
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
public class PotatoProjectileEntityMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin", null, "java/lang/Object", new String[] { "dev/eriksonn/aeronautics/mixinterface/PotatoProjectileEntityExtension" });

classWriter.visitSource("PotatoProjectileEntityMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/equipment/potatoCannon/PotatoProjectileEntity;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/spongepowered/asm/mixin/injection/At$Shift", "org/spongepowered/asm/mixin/injection/At", "Shift", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "additionalDamageMult", "F", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "aeronautics$isFromMountedPotatoCannon", "Z", null, null);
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
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin", "aeronautics$isFromMountedPotatoCannon", "Z");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "aeronautics$setIsFromMountedPotatoCannon", "(Z)V", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin", "aeronautics$isFromMountedPotatoCannon", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("value", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "aeronautics$setDamageMultiplier", "(F)V", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin", "additionalDamageMult", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("value", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "onHitEntity", "(Lnet/minecraft/class_3966;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("ray", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_7454(Lnet/minecraft/class_3966;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_1297;method_5643(Lnet/minecraft/class_1282;F)Z");
annotationVisitor2.visitEnum("shift", "Lorg/spongepowered/asm/mixin/injection/At$Shift;", "AFTER");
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
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin", "aeronautics$isFromMountedPotatoCannon", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3966", "method_17782", "()Lnet/minecraft/class_1297;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_5805", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3966", "method_17782", "()Lnet/minecraft/class_1297;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_1593");
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1593");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "GHOSTBUSTER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1593", "method_19538", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2338", "method_49638", "(Lnet/minecraft/class_2374;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1593", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitLdcInsn(Double.valueOf("30.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "awardToNearby", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_1937;D)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("phantom", "Lnet/minecraft/class_1593;", null, label2, label1, 3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/potato_cannon_projectiles/PotatoProjectileEntityMixin;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("ray", "Lnet/minecraft/class_3966;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label3, 2);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
