package asm.dev.ryanhcode.offroad.handlers;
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
public class ClientMultiMiningBridgeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", null, "java/lang/Object", null);

classWriter.visitSource("ClientMultiMiningBridge.java", null);

classWriter.visitNestMember("dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler");

classWriter.visitInnerClass("dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler", "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "InboundHandler", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "InboundProgress", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC | ACC_VOLATILE, "inboundHandler", "Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC | ACC_VOLATILE, "ticker", "Ljava/util/function/Consumer;", "Ljava/util/function/Consumer<Lnet/minecraft/class_1937;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setInboundHandler", "(Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;)V", null, null);
methodVisitor.visitParameter("handler", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "inboundHandler", "Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("handler", "Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setTicker", "(Ljava/util/function/Consumer;)V", "(Ljava/util/function/Consumer<Lnet/minecraft/class_1937;>;)V", null);
methodVisitor.visitParameter("handler", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "ticker", "Ljava/util/function/Consumer;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(36, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("handler", "Ljava/util/function/Consumer;", "Ljava/util/function/Consumer<Lnet/minecraft/class_1937;>;", label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "handleInbound", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", "(Lnet/minecraft/class_1937;Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;>;I)V", null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("breakingID", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "inboundHandler", "Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler", "accept", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", true);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("data", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;>;", label0, label4, 1);
methodVisitor.visitLocalVariable("breakingID", "I", null, label0, label4, 2);
methodVisitor.visitLocalVariable("handler", "Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;", null, label1, label4, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "tick", "(Lnet/minecraft/class_1937;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "ticker", "Ljava/util/function/Consumer;");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Consumer", "accept", "(Ljava/lang/Object;)V", true);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(50, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/function/Consumer"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("handler", "Ljava/util/function/Consumer;", "Ljava/util/function/Consumer<Lnet/minecraft/class_1937;>;", label1, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
