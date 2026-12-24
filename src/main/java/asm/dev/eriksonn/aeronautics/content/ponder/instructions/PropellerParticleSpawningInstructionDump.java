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
public class PropellerParticleSpawningInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", null, "net/createmod/ponder/foundation/instruction/TickingInstruction", null);

classWriter.visitSource("PropellerParticleSpawningInstruction.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "ParticleSpawner", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(0, "spawner", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFF)V", "(Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFF)V", null);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("particleAmount", 0);
methodVisitor.visitParameter("particleSpeed", 0);
methodVisitor.visitParameter("radius", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(7, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFFZ)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label2, 1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("particleAmount", "F", null, label0, label2, 5);
methodVisitor.visitLocalVariable("particleSpeed", "F", null, label0, label2, 6);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label2, 7);
methodVisitor.visitMaxs(9, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFFZ)V", "(Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFFZ)V", null);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitParameter("ticks", 0);
methodVisitor.visitParameter("particleAmount", 0);
methodVisitor.visitParameter("particleSpeed", 0);
methodVisitor.visitParameter("radius", 0);
methodVisitor.visitParameter("hasCollision", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(8, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "<init>", "(ZI)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;FFFZ)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "spawner", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(48, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label3, 1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2338;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("ticks", "I", null, label0, label3, 4);
methodVisitor.visitLocalVariable("particleAmount", "F", null, label0, label3, 5);
methodVisitor.visitLocalVariable("particleSpeed", "F", null, label0, label3, 6);
methodVisitor.visitLocalVariable("radius", "F", null, label0, label3, 7);
methodVisitor.visitLocalVariable("hasCollision", "Z", null, label0, label3, 8);
methodVisitor.visitMaxs(10, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/TickingInstruction", "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "spawner", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "tick", "(Lnet/createmod/ponder/foundation/PonderScene;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
