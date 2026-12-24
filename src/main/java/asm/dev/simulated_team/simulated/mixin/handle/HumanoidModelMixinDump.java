package asm.dev.simulated_team.simulated.mixin.handle;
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
public class HumanoidModelMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/handle/HumanoidModelMixin", "<T:Lnet/minecraft/class_1309;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("HumanoidModelMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_572;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "field_3391", "Lnet/minecraft/class_630;", null, null);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/handle/HumanoidModelMixin;", "Ldev/simulated_team/simulated/mixin/handle/HumanoidModelMixin<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$afterSetupAnim", "(Lnet/minecraft/class_1309;FFFFFLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", "(TT;FFFFFLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null);
methodVisitor.visitParameter("pEntity", 0);
methodVisitor.visitParameter("pLimbSwing", 0);
methodVisitor.visitParameter("pLimbSwingAmount", 0);
methodVisitor.visitParameter("pAgeInTicks", 0);
methodVisitor.visitParameter("pNetHeadYaw", 0);
methodVisitor.visitParameter("pHeadPitch", 0);
methodVisitor.visitParameter("callbackInfo", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_17087*");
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
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_742");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_742");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(26, label2);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_572");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "afterSetupAnim", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_572;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_742;", null, label2, label1, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/handle/HumanoidModelMixin;", "Ldev/simulated_team/simulated/mixin/handle/HumanoidModelMixin<TT;>;", label0, label3, 0);
methodVisitor.visitLocalVariable("pEntity", "Lnet/minecraft/class_1309;", "TT;", label0, label3, 1);
methodVisitor.visitLocalVariable("pLimbSwing", "F", null, label0, label3, 2);
methodVisitor.visitLocalVariable("pLimbSwingAmount", "F", null, label0, label3, 3);
methodVisitor.visitLocalVariable("pAgeInTicks", "F", null, label0, label3, 4);
methodVisitor.visitLocalVariable("pNetHeadYaw", "F", null, label0, label3, 5);
methodVisitor.visitLocalVariable("pHeadPitch", "F", null, label0, label3, 6);
methodVisitor.visitLocalVariable("callbackInfo", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label3, 7);
methodVisitor.visitMaxs(2, 9);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
