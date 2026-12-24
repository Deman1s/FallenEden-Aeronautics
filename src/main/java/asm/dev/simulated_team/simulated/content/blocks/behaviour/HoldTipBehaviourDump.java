package asm.dev.simulated_team.simulated.content.blocks.behaviour;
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
public class HoldTipBehaviourDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", null, "com/simibubi/create/foundation/blockEntity/behaviour/BlockEntityBehaviour", null);

classWriter.visitSource("HoldTipBehaviour.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter", "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "HoldTipGetter", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TYPE", "Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;", "Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType<Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "hoverTip", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Lnet/minecraft/class_5250;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("hoverTip", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/BlockEntityBehaviour", "<init>", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "setHoverTip", "(Lnet/minecraft/class_5250;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(19, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("hoverTip", "Lnet/minecraft/class_5250;", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;)V", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("hoverTip", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/BlockEntityBehaviour", "<init>", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "setHoverTip", "(Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("hoverTip", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setHoverTip", "(Lnet/minecraft/class_5250;)V", null, null);
methodVisitor.visitParameter("hoverTip", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("getTip", "(Lnet/minecraft/class_5250;)Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_5250;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "lambda$setHoverTip$0", "(Lnet/minecraft/class_5250;Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_5250;", false), Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_5250;")});
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "hoverTip", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("hoverTip", "Lnet/minecraft/class_5250;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setHoverTip", "(Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;)V", null, null);
methodVisitor.visitParameter("hoverTip", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "hoverTip", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("hoverTip", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getHoverTip", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "hoverTip", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour$HoldTipGetter", "getTip", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getType", "()Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;", "()Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType<*>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "TYPE", "Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$setHoverTip$0", "(Lnet/minecraft/class_5250;Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("hoverTip", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("hoverTip", "Lnet/minecraft/class_5250;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/blockEntity/behaviour/BehaviourType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/BehaviourType", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/behaviour/HoldTipBehaviour", "TYPE", "Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
