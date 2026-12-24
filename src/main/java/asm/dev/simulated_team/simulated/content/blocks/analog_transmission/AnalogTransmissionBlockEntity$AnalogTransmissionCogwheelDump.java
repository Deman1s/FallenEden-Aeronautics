package asm.dev.simulated_team.simulated.content.blocks.analog_transmission;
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
public class AnalogTransmissionBlockEntity$AnalogTransmissionCogwheelDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", null, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", new String[] { "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity" });

classWriter.visitSource("AnalogTransmissionBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity", "AnalogTransmissionCogwheel", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel$1", null, null, 0);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "ExtraKineticsBlockEntity", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "EXTRA_COGWHEEL_CONFIG", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parentBlockEntity", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2591;Ldev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos;Lnet/minecraft/class_2680;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)V", "(Lnet/minecraft/class_2591<*>;Ldev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos;Lnet/minecraft/class_2680;Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;)V", null);
methodVisitor.visitParameter("typeIn", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("parentBlockEntity", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(164, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(165, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "parentBlockEntity", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(166, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("typeIn", "Lnet/minecraft/class_2591;", "Lnet/minecraft/class_2591<*>;", label0, label3, 1);
methodVisitor.visitLocalVariable("pos", "Ldev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("parentBlockEntity", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label3, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "propagateRotationTo", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;ZZ)F", null, null);
methodVisitor.visitParameter("target", 0);
methodVisitor.visitParameter("stateFrom", 0);
methodVisitor.visitParameter("stateTo", 0);
methodVisitor.visitParameter("diff", 0);
methodVisitor.visitParameter("connectedViaAxes", 0);
methodVisitor.visitParameter("connectedViaCogs", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(171, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "parentBlockEntity", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "propagateRotationTo", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;ZZ)F", false);
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("target", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("stateFrom", "Lnet/minecraft/class_2680;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("stateTo", "Lnet/minecraft/class_2680;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("diff", "Lnet/minecraft/class_2338;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("connectedViaAxes", "Z", null, label0, label1, 5);
methodVisitor.visitLocalVariable("connectedViaCogs", "Z", null, label0, label1, 6);
methodVisitor.visitMaxs(7, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "canPropagateDiagonally", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lnet/minecraft/class_2680;)Z", null, null);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(175, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("block", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getParentBlockEntity", "()Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(180, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "parentBlockEntity", "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(152, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel$1", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/analog_transmission/AnalogTransmissionBlockEntity$AnalogTransmissionCogwheel", "EXTRA_COGWHEEL_CONFIG", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
