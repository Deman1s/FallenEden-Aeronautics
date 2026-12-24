package asm.dev.simulated_team.simulated.index;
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
public class SimArmInteractions$PortableEngineTypeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType", null, "com/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType", null);

classWriter.visitSource("SimArmInteractions.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimArmInteractions");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineInteractionPoint", "dev/simulated_team/simulated/index/SimArmInteractions", "PortableEngineInteractionPoint", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType", "dev/simulated_team/simulated/index/SimArmInteractions", "PortableEngineType", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2960;)V", null, null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(63, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(POP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(64, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canCreatePoint", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "PORTABLE_ENGINES", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/block/DyedBlockList", "contains", "(Lnet/minecraft/class_2248;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createPoint", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPoint;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineInteractionPoint");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineInteractionPoint", "<init>", "(Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
