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
public class LevititeSparkleParticle$FactoryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory", "Ljava/lang/Object;Lnet/minecraft/class_707<Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData;>;", "java/lang/Object", new String[] { "net/minecraft/class_707" });

classWriter.visitSource("LevititeSparkleParticle.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory", "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle", "Factory", ACC_PUBLIC | ACC_STATIC);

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
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory", "spriteSet", "Lnet/minecraft/class_4002;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(47, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("animatedSprite", "Lnet/minecraft/class_4002;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createParticle", "(Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", null, null);
methodVisitor.visitParameter("levititeSparkleParticleData", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("dx", 0);
methodVisitor.visitParameter("dy", 0);
methodVisitor.visitParameter("dz", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitVarInsn(DLOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory", "spriteSet", "Lnet/minecraft/class_4002;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData", "color", "I");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle", "<init>", "(Lnet/minecraft/class_638;DDDDDDLnet/minecraft/class_4002;I)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("levititeSparkleParticleData", "Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label1, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label1, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label1, 7);
methodVisitor.visitLocalVariable("dx", "D", null, label0, label1, 9);
methodVisitor.visitLocalVariable("dy", "D", null, label0, label1, 11);
methodVisitor.visitLocalVariable("dz", "D", null, label0, label1, 13);
methodVisitor.visitMaxs(17, 15);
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
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitVarInsn(DLOAD, 13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory", "createParticle", "(Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData;Lnet/minecraft/class_638;DDDDDD)Lnet/minecraft/class_703;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/LevititeSparkleParticle$Factory;", null, label0, label1, 0);
methodVisitor.visitMaxs(15, 15);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
