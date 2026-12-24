package asm.dev.eriksonn.aeronautics.content.blocks.hot_air;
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
public class GasEmitterRenderHandlerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", null, "java/lang/Object", null);

classWriter.visitSource("GasEmitterRenderHandler.java", null);

classWriter.visitInnerClass("net/createmod/catnip/animation/LerpedFloat$Chaser", "net/createmod/catnip/animation/LerpedFloat", "Chaser", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "position", "Lnet/createmod/catnip/animation/LerpedFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "fade", "Lnet/createmod/catnip/animation/LerpedFloat;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(7, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/animation/LerpedFloat", "linear", "()Lnet/createmod/catnip/animation/LerpedFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(8, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/animation/LerpedFloat", "linear", "()Lnet/createmod/catnip/animation/LerpedFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "fade", "Lnet/createmod/catnip/animation/LerpedFloat;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(11, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("0.2"));
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/animation/LerpedFloat$Chaser", "EXP", "Lnet/createmod/catnip/animation/LerpedFloat$Chaser;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "chase", "(DDLnet/createmod/catnip/animation/LerpedFloat$Chaser;)Lnet/createmod/catnip/animation/LerpedFloat;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(12, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "fade", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("0.2"));
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/animation/LerpedFloat$Chaser", "EXP", "Lnet/createmod/catnip/animation/LerpedFloat$Chaser;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "chase", "(DDLnet/createmod/catnip/animation/LerpedFloat$Chaser;)Lnet/createmod/catnip/animation/LerpedFloat;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(13, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler;", null, label0, label6, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "targetFromRedstoneSignal", "(I)V", null, null);
methodVisitor.visitParameter("signal", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitLdcInsn(Float.valueOf("15.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "targetFromValue", "(F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("signal", "I", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "targetFromValue", "(F)V", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "updateChaseTarget", "(F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("value", "F", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "tickChaser", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(25, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "fade", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getChaseTarget", "()F", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCMPL);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFGT, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "()F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFGT, label2);
methodVisitor.visitInsn(FCONST_0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/createmod/catnip/animation/LerpedFloat"});
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 1, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler"}, 2, new Object[] {"net/createmod/catnip/animation/LerpedFloat", Opcodes.FLOAT});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "updateChaseTarget", "(F)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(26, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "fade", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "tickChaser", "()V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(27, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler;", null, label0, label6, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAlpha", "(F)I", null, null);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "fade", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "(F)F", false);
methodVisitor.visitLdcInsn(Float.valueOf("255.0"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2I);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPosition", "(F)F", null, null);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler", "position", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "(F)F", false);
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/GasEmitterRenderHandler;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
