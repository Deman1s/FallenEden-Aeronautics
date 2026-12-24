package asm.falleneden.aero;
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
public class CommitBridgeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "falleneden/aero/CommitBridge", null, "java/lang/Object", null);

classWriter.visitSource("CommitBridge.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$CloseCallback", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "CloseCallback", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "OuterCloseCallback", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "Result", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "onSuccess", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;Ljava/lang/Runnable;)Ljava/lang/Runnable;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(5, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitIntInsn(NEWARRAY, T_BOOLEAN);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(6, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("onClose", "([Z)Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$CloseCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/CommitBridge", "lambda$0", "([ZLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", false), Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V")});
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(7, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "addCloseCallback", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$CloseCallback;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(8, label3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Z", "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$CloseCallback", Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "getOpenTransaction", "(I)Lnet/fabricmc/fabric/api/transfer/v1/transaction/Transaction;", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/Transaction", "addCloseCallback", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$CloseCallback;)V", true);
methodVisitor.visitIincInsn(4, 1);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "nestingDepth", "()I", true);
methodVisitor.visitJumpInsn(IF_ICMPLT, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(9, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("afterOuterClose", "([ZLjava/lang/Runnable;)Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/CommitBridge", "lambda$1", "([ZLjava/lang/Runnable;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", false), Type.getType("(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext", "addOuterCloseCallback", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$OuterCloseCallback;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(10, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$0", "([ZLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "wasAborted", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(BASTORE);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$1", "([ZLjava/lang/Runnable;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext$Result", "wasCommitted", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(BALOAD);
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Runnable", "run", "()V", true);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
