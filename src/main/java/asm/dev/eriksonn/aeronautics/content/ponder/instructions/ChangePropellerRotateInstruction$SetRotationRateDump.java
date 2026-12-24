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
public class ChangePropellerRotateInstruction$SetRotationRateDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate", null, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", null);

classWriter.visitSource("ChangePropellerRotateInstruction.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate", "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "SetRotationRate", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;F)V", null, null);
methodVisitor.visitParameter("instruction", 0);
methodVisitor.visitParameter("targetSpeed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(F)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate", "lambda$new$0", "(FLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Ljava/util/function/BiConsumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(78, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("instruction", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("targetSpeed", "F", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "(FLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("targetSpeed", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("s", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "targetSpeed", "F");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("targetSpeed", "F", null, label0, label1, 0);
methodVisitor.visitLocalVariable("i", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("s", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
