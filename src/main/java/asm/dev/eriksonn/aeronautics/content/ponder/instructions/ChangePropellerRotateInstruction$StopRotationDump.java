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
public class ChangePropellerRotateInstruction$StopRotationDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopRotation", null, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", null);

classWriter.visitSource("ChangePropellerRotateInstruction.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction");

classWriter.visitInnerClass("dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "dev/simulated_team/simulated/api/BearingSlowdownController", "ContraptionSymmetry", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopRotation", "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "StopRotation", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;F)V", null, null);
methodVisitor.visitParameter("instruction", 0);
methodVisitor.visitParameter("duration", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(F)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopRotation", "lambda$new$0", "(FLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Ljava/util/function/BiConsumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(96, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$StopRotation;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("instruction", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("duration", "F", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$new$0", "(FLdev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("duration", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("s", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "getWorld", "()Lnet/createmod/ponder/api/level/PonderLevel;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/api/level/PonderLevel", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(91, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity", "getInterpolatedAngle", "(F)F", false);
methodVisitor.visitVarInsn(FSTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(92, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/BearingSlowdownController");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/BearingSlowdownController", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "slowdownController", "Ldev/simulated_team/simulated/api/BearingSlowdownController;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(93, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "slowdownController", "Ldev/simulated_team/simulated/api/BearingSlowdownController;");
methodVisitor.visitVarInsn(FLOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction", "currentSpeed", "F");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry", "QUARTER", "Ldev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/BearingSlowdownController", "generate", "(FFFLdev/simulated_team/simulated/api/BearingSlowdownController$ContraptionSymmetry;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(95, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("patt0$temp", "Lnet/minecraft/class_2586;", null, label1, label3, 4);
methodVisitor.visitLocalVariable("angle", "F", null, label4, label2, 4);
methodVisitor.visitLocalVariable("bearing", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/PropellerBearingBlockEntity;", null, label3, label2, 3);
methodVisitor.visitLocalVariable("duration", "F", null, label0, label6, 0);
methodVisitor.visitLocalVariable("i", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("s", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label6, 2);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
