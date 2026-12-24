package asm.dev.eriksonn.aeronautics.content.ponder.instructions;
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
public class ChangePropellerRotateInstruction$SetParticlesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetParticles", null, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", null);

classWriter.visitSource("ChangePropellerRotateInstruction.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "ParticleSpawner", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetParticles", "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "SetParticles", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/api/element/ElementLink;FFFZ)V", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;FFFZ)V", null);
methodVisitor.visitParameter("instruction", 0);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("particleAmount", 0);
methodVisitor.visitParameter("particleSpeed", 0);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("hasCollision", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInvokeDynamicInsn("accept", "(FFLnet/createmod/ponder/api/element/ElementLink;FZ)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetParticles", "lambda$new$0", "(FFLnet/createmod/ponder/api/element/ElementLink;FZLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Ljava/util/function/BiConsumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(56, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetParticles;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("instruction", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label2, 2);
methodVisitor.visitLocalVariable("particleAmount", "F", null, label0, label2, 3);
methodVisitor.visitLocalVariable("particleSpeed", "F", null, label0, label2, 4);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 5);
methodVisitor.visitLocalVariable("hasCollision", "Z", null, label0, label2, 6);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/element/ElementLink;FFFZ)V", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/minecraft/class_2338;Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;FFFZ)V", null);
methodVisitor.visitParameter("instruction", 0);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("particleAmount", 0);
methodVisitor.visitParameter("particleSpeed", 0);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("hasCollision", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(7, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInvokeDynamicInsn("accept", "(FFLnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;FZ)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetParticles", "lambda$new$1", "(FFLnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;FZLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Ljava/util/function/BiConsumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetParticles;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("instruction", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label2, 3);
methodVisitor.visitLocalVariable("particleAmount", "F", null, label0, label2, 4);
methodVisitor.visitLocalVariable("particleSpeed", "F", null, label0, label2, 5);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 6);
methodVisitor.visitLocalVariable("hasCollision", "Z", null, label0, label2, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$1", "(FFLnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;FZLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("particleSpeed", 0);
methodVisitor.visitParameter("particleAmount", 0);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("hasCollision", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("s", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "particleSpeedScale", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(69, label1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "particleAmountScale", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(70, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "direction", "Lnet/minecraft/class_2350;");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;FFFZ)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "spawner", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(71, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("particleSpeed", "F", null, label0, label4, 0);
methodVisitor.visitLocalVariable("particleAmount", "F", null, label0, label4, 1);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label4, 4);
methodVisitor.visitLocalVariable("hasCollision", "Z", null, label0, label4, 5);
methodVisitor.visitLocalVariable("i", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label4, 6);
methodVisitor.visitLocalVariable("s", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label4, 7);
methodVisitor.visitMaxs(10, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "(FFLnet/createmod/ponder/api/element/ElementLink;FZLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("particleSpeed", 0);
methodVisitor.visitParameter("particleAmount", 0);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("hasCollision", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("s", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "particleSpeedScale", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "particleAmountScale", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(51, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "direction", "Lnet/minecraft/class_2350;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(52, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10081", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "direction", "Lnet/minecraft/class_2350;");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;FFFZ)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "spawner", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(54, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("particleSpeed", "F", null, label0, label5, 0);
methodVisitor.visitLocalVariable("particleAmount", "F", null, label0, label5, 1);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label5, 3);
methodVisitor.visitLocalVariable("hasCollision", "Z", null, label0, label5, 4);
methodVisitor.visitLocalVariable("i", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label5, 5);
methodVisitor.visitLocalVariable("s", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label5, 6);
methodVisitor.visitMaxs(10, 7);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
