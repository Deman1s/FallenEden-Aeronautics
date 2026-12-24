package asm.dev.simulated_team.simulated.content.blocks.swivel_bearing;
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
public class SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntityDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", null, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", new String[] { "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity" });

classWriter.visitSource("SwivelBearingBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "SwivelBearingCogwheelBlockEntity", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity$SequenceContext", "com/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity", "SequenceContext", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity$1", null, null, 0);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics$ExtraKineticsBlockEntity", "dev/simulated_team/simulated/util/extra_kinetics/ExtraKinetics", "ExtraKineticsBlockEntity", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "EXTRA_COGWHEEL_CONFIG", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;)V", "(Lnet/minecraft/class_2591<*>;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;)V", null);
methodVisitor.visitParameter("typeIn", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("parent", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(768, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/extra_kinetics/ExtraBlockPos", "<init>", "(Lnet/minecraft/class_2382;)V", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(769, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(770, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("typeIn", "Lnet/minecraft/class_2591;", "Lnet/minecraft/class_2591<*>;", label0, label3, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;", null, label0, label3, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onSpeedChanged", "(F)V", null, null);
methodVisitor.visitParameter("previousSpeed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(773, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "onSpeedChanged", "(F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(774, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "speed", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "isAssembled", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(775, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "assembleNextTick", "Z");
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(778, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;");
methodVisitor.visitLdcInsn(Double.valueOf("-1.0"));
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "sequencedAngleLimit", "D");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(779, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "sequenceContext", "Lcom/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity$SequenceContext;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "sequenceContext", "Lcom/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity$SequenceContext;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity$SequenceContext", "instruction", "()Lcom/simibubi/create/content/kinetics/transmission/sequencer/SequencerInstructions;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/kinetics/transmission/sequencer/SequencerInstructions", "TURN_ANGLE", "Lcom/simibubi/create/content/kinetics/transmission/sequencer/SequencerInstructions;");
methodVisitor.visitJumpInsn(IF_ACMPNE, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(780, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "sequenceContext", "Lcom/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity$SequenceContext;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "getTheoreticalSpeed", "()F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/kinetics/transmission/sequencer/SequencedGearshiftBlockEntity$SequenceContext", "getEffectiveValue", "(D)D", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "sequencedAngleLimit", "D");
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(782, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("previousSpeed", "F", null, label0, label7, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getParentBlockEntity", "()Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(786, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "parent", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "addStressImpactStats", "(Ljava/util/List;F)V", "(Ljava/util/List<Lnet/minecraft/class_2561;>;F)V", null);
methodVisitor.visitParameter("tooltip", 0);
methodVisitor.visitParameter("stressAtBase", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(790, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/kinetics/base/KineticBlockEntity", "addStressImpactStats", "(Ljava/util/List;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(791, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("tooltip", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label2, 1);
methodVisitor.visitLocalVariable("stressAtBase", "F", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "canPropagateDiagonally", "(Lcom/simibubi/create/content/kinetics/base/IRotate;Lnet/minecraft/class_2680;)Z", null, null);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(794, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("block", "Lcom/simibubi/create/content/kinetics/base/IRotate;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getKey", "()Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(799, label0);
methodVisitor.visitLdcInsn("extra_kinetics.extra_cogwheel");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(756, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity$1", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SwivelBearingCogwheelBlockEntity", "EXTRA_COGWHEEL_CONFIG", "Lcom/simibubi/create/content/kinetics/simpleRelays/ICogWheel;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
