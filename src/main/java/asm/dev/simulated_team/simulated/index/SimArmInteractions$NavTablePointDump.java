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
public class SimArmInteractions$NavTablePointDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimArmInteractions$NavTablePoint", null, "com/simibubi/create/content/kinetics/mechanicalArm/AllArmInteractionPointTypes$DepotPoint", null);

classWriter.visitSource("SimArmInteractions.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimArmInteractions");

classWriter.visitInnerClass("com/simibubi/create/content/kinetics/mechanicalArm/AllArmInteractionPointTypes$DepotPoint", "com/simibubi/create/content/kinetics/mechanicalArm/AllArmInteractionPointTypes", "DepotPoint", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$NavTablePoint", "dev/simulated_team/simulated/index/SimArmInteractions", "NavTablePoint", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", null, null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/mechanicalArm/AllArmInteractionPointTypes$DepotPoint", "<init>", "(Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimArmInteractions$NavTablePoint;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label2, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
