package asm.dev.simulated_team.simulated.content.blocks.void_anchor;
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
public class VoidAnchorRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer", "Ljava/lang/Object;Lnet/minecraft/class_827<Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;>;", "java/lang/Object", new String[] { "net/minecraft/class_827" });

classWriter.visitSource("VoidAnchorRenderer.java", null);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_5614$class_5615;", null, label0, label2, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "shouldRender", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;Lnet/minecraft/class_243;)Z", null, null);
methodVisitor.visitParameter("blockEntity", 0);
methodVisitor.visitParameter("vec3", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("blockEntity", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("vec3", "Lnet/minecraft/class_243;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_33893", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "shouldRenderOffScreen", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;)Z", null, null);
methodVisitor.visitParameter("blockEntity", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("blockEntity", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter("blockEntity", 0);
methodVisitor.visitParameter("f", 0);
methodVisitor.visitParameter("poseStack", 0);
methodVisitor.visitParameter("multiBufferSource", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("j", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/end_sea/EndSeaShadowRenderer", "renderingShadowMap", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/end_sea/EndSeaShadowRenderer", "addVoidAnchor", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("blockEntity", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("f", "F", null, label0, label3, 2);
methodVisitor.visitLocalVariable("poseStack", "Lnet/minecraft/class_4587;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("multiBufferSource", "Lnet/minecraft/class_4597;", null, label0, label3, 4);
methodVisitor.visitLocalVariable("i", "I", null, label0, label3, 5);
methodVisitor.visitLocalVariable("j", "I", null, label0, label3, 6);
methodVisitor.visitMaxs(1, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "method_33892", "(Lnet/minecraft/class_2586;Lnet/minecraft/class_243;)Z", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer", "shouldRender", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;Lnet/minecraft/class_243;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "method_3563", "(Lnet/minecraft/class_2586;)Z", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer", "shouldRenderOffScreen", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "method_3569", "(Lnet/minecraft/class_2586;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity");
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer", "render", "(Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorBlockEntity;FLnet/minecraft/class_4587;Lnet/minecraft/class_4597;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/void_anchor/VoidAnchorRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
