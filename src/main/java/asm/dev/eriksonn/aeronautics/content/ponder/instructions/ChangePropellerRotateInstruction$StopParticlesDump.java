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
public class ChangePropellerRotateInstruction$StopParticlesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopParticles", null, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", null);

classWriter.visitSource("ChangePropellerRotateInstruction.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner", "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "ParticleSpawner", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopParticles", "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "StopParticles", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;)V", null, null);
methodVisitor.visitParameter("instruction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopParticles", "lambda$new$0", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Ljava/util/function/BiConsumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(84, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopParticles;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("instruction", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("s", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "spawner", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction$ParticleSpawner;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("i", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("s", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
