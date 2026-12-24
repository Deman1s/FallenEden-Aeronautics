package asm.dev.simulated_team.simulated.content.blocks.redstone.directional_receiver;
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
public class DirectionalLinkedReceiverRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer", "Lcom/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer<Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity;>;", "com/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer", null);

classWriter.visitSource("DirectionalLinkedReceiverRenderer.java", null);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_5614$class_5615;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("ms", 0);
methodVisitor.visitParameter("bufferSource", 0);
methodVisitor.visitParameter("light", 0);
methodVisitor.visitParameter("overlay", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/renderer/SmartBlockEntityRenderer", "renderSafe", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label2, 2);
methodVisitor.visitLocalVariable("ms", "Lnet/minecraft/class_4587;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("bufferSource", "Lnet/minecraft/class_4597;", null, label0, label2, 4);
methodVisitor.visitLocalVariable("light", "I", null, label0, label2, 5);
methodVisitor.visitLocalVariable("overlay", "I", null, label0, label2, 6);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "renderSafe", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer", "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "renderSafe", "(Lnet/minecraft/class_2586;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer", "renderSafe", "(Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/directional_receiver/DirectionalLinkedReceiverRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
