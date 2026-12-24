package asm.dev.simulated_team.simulated.ponder.instructions;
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
public class RemoveRopeStrandInstructionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/instructions/RemoveRopeStrandInstruction", "Lnet/createmod/ponder/foundation/instruction/FadeOutOfSceneInstruction<Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;>;", "net/createmod/ponder/foundation/instruction/FadeOutOfSceneInstruction", null);

classWriter.visitSource("RemoveRopeStrandInstruction.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(ILnet/minecraft/class_2350;Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;)V", null, null);
methodVisitor.visitParameter("fadeInTicks", 0);
methodVisitor.visitParameter("fadeInFrom", 0);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/RemoveRopeStrandInstruction", "createLink", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;)Lnet/createmod/ponder/api/element/ElementLink;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/FadeOutOfSceneInstruction", "<init>", "(ILnet/minecraft/class_2350;Lnet/createmod/ponder/api/element/ElementLink;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/RemoveRopeStrandInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("fadeInTicks", "I", null, label0, label2, 1);
methodVisitor.visitLocalVariable("fadeInFrom", "Lnet/minecraft/class_2350;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("element", "Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label2, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;)V", null, null);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/RemoveRopeStrandInstruction", "createLink", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;)Lnet/createmod/ponder/api/element/ElementLink;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/FadeOutOfSceneInstruction", "<init>", "(ILnet/minecraft/class_2350;Lnet/createmod/ponder/api/element/ElementLink;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/instructions/RemoveRopeStrandInstruction;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("element", "Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label2, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "createLink", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;)Lnet/createmod/ponder/api/element/ElementLink;", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;)Lnet/createmod/ponder/api/element/ElementLink<Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;>;", null);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitTypeInsn(NEW, "net/createmod/ponder/foundation/element/ElementLinkImpl");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/element/ElementLinkImpl", "<init>", "(Ljava/lang/Class;)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lnet/createmod/ponder/api/element/ElementLink;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/ponder/instructions/RemoveRopeStrandInstruction", "lambda$createLink$0", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lnet/createmod/ponder/api/element/ElementLink;Lnet/createmod/ponder/foundation/PonderScene;)V", false), Type.getType("(Lnet/createmod/ponder/foundation/PonderScene;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Ljava/util/function/Consumer;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("element", "Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;>;", label1, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$createLink$0", "(Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;Lnet/createmod/ponder/api/element/ElementLink;Lnet/createmod/ponder/foundation/PonderScene;)V", null, null);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitParameter("link", 0);
methodVisitor.visitParameter("ponderScene", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/ponder/foundation/PonderScene", "linkElement", "(Lnet/createmod/ponder/api/element/PonderElement;Lnet/createmod/ponder/api/element/ElementLink;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("element", "Ldev/simulated_team/simulated/ponder/elements/rope/RopeStrandElement;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("link", "Lnet/createmod/ponder/api/element/ElementLink;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("ponderScene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
