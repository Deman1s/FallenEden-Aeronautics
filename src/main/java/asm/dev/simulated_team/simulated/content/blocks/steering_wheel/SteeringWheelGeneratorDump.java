package asm.dev.simulated_team.simulated.content.blocks.steering_wheel;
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
public class SteeringWheelGeneratorDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator", null, "com/simibubi/create/foundation/data/SpecialBlockStateGen", null);

classWriter.visitSource("SteeringWheelGenerator.java", null);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile", "com/simibubi/create/foundation/data/modelgen/ModelFile", "ExistingModelFile", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/data/SpecialBlockStateGen", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getXRotation", "(Lnet/minecraft/class_2680;)I", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getYRotation", "(Lnet/minecraft/class_2680;)I", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/redstone/thresholdSwitch/ThresholdSwitchBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator", "horizontalAngle", "(Lnet/minecraft/class_2350;)I", false);
methodVisitor.visitIntInsn(SIPUSH, 180);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getModel", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelBlock", "ON_FLOOR", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitLdcInsn("block/steering_wheel/block");
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider"});
methodVisitor.visitLdcInsn("block/steering_wheel/block_up");
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator", "com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "net/minecraft/class_2680"}, 2, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "java/lang/String"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelGenerator;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label5, 1);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label5, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
