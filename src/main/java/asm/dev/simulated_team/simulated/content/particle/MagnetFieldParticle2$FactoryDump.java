package asm.dev.simulated_team.simulated.content.particle;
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
public class MagnetFieldParticle2$FactoryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory", "Ljava/lang/Object;Lnet/minecraft/class_707<Ldev/simulated_team/simulated/content/particle/MagnetFieldParticleData2;>;", "java/lang/Object", new String[] { "net/minecraft/class_707" });

classWriter.visitSource("MagnetFieldParticle2.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/particle/MagnetFieldParticle2");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory", "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2", "Factory", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "spriteSet", "Lnet/minecraft/class_4002;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4002;)V", null, null);
methodVisitor.visitParameter("animatedSprite", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(123, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(124, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory", "spriteSet", "Lnet/minecraft/class_4002;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(125, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("animatedSprite", "Lnet/minecraft/class_4002;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createParticle", "(Ldev/simulated_team/simulated/content/particle/MagnetFieldParticleData2;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", null, null);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("xSpeed", 0);
methodVisitor.visitParameter("ySpeed", 0);
methodVisitor.visitParameter("zSpeed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "previousOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "previousOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "previousOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "nextOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "nextOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "nextOffset", "Lnet/minecraft/class_243;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory", "spriteSet", "Lnet/minecraft/class_4002;");
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(142, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "isNegative", "()Z", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(143, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2", "getTimeUntilEnd", "()I", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2", "<init>", "(Lnet/minecraft/class_638;DDDDDDDDDLnet/minecraft/class_4002;ZI)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(130, label3);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("data", "Ldev/simulated_team/simulated/content/particle/MagnetFieldParticleData2;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label4, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label4, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label4, 7);
methodVisitor.visitLocalVariable("xSpeed", "D", null, label0, label4, 9);
methodVisitor.visitLocalVariable("ySpeed", "D", null, label0, label4, 11);
methodVisitor.visitLocalVariable("zSpeed", "D", null, label0, label4, 13);
methodVisitor.visitMaxs(24, 15);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "method_3090", "(Lnet/minecraft/class_2394;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/particle/MagnetFieldParticleData2");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitVarInsn(DLOAD, 13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory", "createParticle", "(Ldev/simulated_team/simulated/content/particle/MagnetFieldParticleData2;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/particle/MagnetFieldParticle2$Factory;", null, label0, label1, 0);
methodVisitor.visitMaxs(15, 15);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
