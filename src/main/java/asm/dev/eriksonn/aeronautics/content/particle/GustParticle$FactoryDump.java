package asm.dev.eriksonn.aeronautics.content.particle;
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
public class GustParticle$FactoryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/particle/GustParticle$Factory", "Ljava/lang/Object;Lnet/minecraft/class_707<Ldev/eriksonn/aeronautics/content/particle/GustParticleData;>;", "java/lang/Object", new String[] { "net/minecraft/class_707" });

classWriter.visitSource("GustParticle.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/particle/GustParticle");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/particle/GustParticle$Factory", "dev/eriksonn/aeronautics/content/particle/GustParticle", "Factory", ACC_PUBLIC | ACC_STATIC);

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
methodVisitor.visitLineNumber(112, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(113, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/particle/GustParticle$Factory", "spriteSet", "Lnet/minecraft/class_4002;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(114, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/GustParticle$Factory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("animatedSprite", "Lnet/minecraft/class_4002;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createParticle", "(Ldev/eriksonn/aeronautics/content/particle/GustParticleData;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", null, null);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("worldIn", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("xSpeed", 0);
methodVisitor.visitParameter("ySpeed", 0);
methodVisitor.visitParameter("zSpeed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(117, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/particle/GustParticle");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/particle/GustParticleData", "orientation", "()Lorg/joml/Quaternionf;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/GustParticle", "<init>", "(Lnet/minecraft/class_638;DDDLorg/joml/Quaternionf;)V", false);
methodVisitor.visitVarInsn(ASTORE, 15);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(118, label1);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/GustParticle$Factory", "spriteSet", "Lnet/minecraft/class_4002;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_638", "field_9229", "Lnet/minecraft/class_5819;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_4002", "method_18139", "(Lnet/minecraft/class_5819;)Lnet/minecraft/class_1058;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/particle/GustParticle", "method_18141", "(Lnet/minecraft/class_1058;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(119, label2);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/GustParticle$Factory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("data", "Ldev/eriksonn/aeronautics/content/particle/GustParticleData;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("worldIn", "Lnet/minecraft/class_638;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label3, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label3, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label3, 7);
methodVisitor.visitLocalVariable("xSpeed", "D", null, label0, label3, 9);
methodVisitor.visitLocalVariable("ySpeed", "D", null, label0, label3, 11);
methodVisitor.visitLocalVariable("zSpeed", "D", null, label0, label3, 13);
methodVisitor.visitLocalVariable("particle", "Ldev/eriksonn/aeronautics/content/particle/GustParticle;", null, label1, label3, 15);
methodVisitor.visitMaxs(10, 16);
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
methodVisitor.visitLineNumber(109, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/particle/GustParticleData");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitVarInsn(DLOAD, 13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/particle/GustParticle$Factory", "createParticle", "(Ldev/eriksonn/aeronautics/content/particle/GustParticleData;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/GustParticle$Factory;", null, label0, label1, 0);
methodVisitor.visitMaxs(15, 15);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
