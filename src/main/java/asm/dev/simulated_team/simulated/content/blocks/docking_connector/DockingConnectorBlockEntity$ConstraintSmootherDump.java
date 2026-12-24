package asm.dev.simulated_team.simulated.content.blocks.docking_connector;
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
public class DockingConnectorBlockEntity$ConstraintSmootherDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", null, "java/lang/Record", null);

classWriter.visitSource("DockingConnectorBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "ConstraintSmoother", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("otherConnectorPos", "Lnet/minecraft/class_2338;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("targetRelativeOrientation", "Lorg/joml/Quaterniond;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("initialRelativePosition", "Lorg/joml/Vector3d;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("initialRelativeOrientation", "Lorg/joml/Quaterniond;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "otherConnectorPos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "targetRelativeOrientation", "Lorg/joml/Quaterniond;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "initialRelativePosition", "Lorg/joml/Vector3d;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "initialRelativeOrientation", "Lorg/joml/Quaterniond;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$assertionsDisabled", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;Lorg/joml/Quaterniondc;Lorg/joml/Vector3dc;Lorg/joml/Quaterniondc;)V", null, null);
methodVisitor.visitParameter("otherConnectorPos", 0);
methodVisitor.visitParameter("targetRelativeOrientation", 0);
methodVisitor.visitParameter("initialRelativePosition", 0);
methodVisitor.visitParameter("initialRelativeOrientation", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(560, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(561, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitTypeInsn(NEW, "org/joml/Quaterniond");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Quaterniond", "<init>", "(Lorg/joml/Quaterniondc;)V", false);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3d");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3d", "<init>", "(Lorg/joml/Vector3dc;)V", false);
methodVisitor.visitTypeInsn(NEW, "org/joml/Quaterniond");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Quaterniond", "<init>", "(Lorg/joml/Quaterniondc;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(560, label2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "<init>", "(Lnet/minecraft/class_2338;Lorg/joml/Quaterniond;Lorg/joml/Vector3d;Lorg/joml/Quaterniond;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(566, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("otherConnectorPos", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("targetRelativeOrientation", "Lorg/joml/Quaterniondc;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("initialRelativePosition", "Lorg/joml/Vector3dc;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("initialRelativeOrientation", "Lorg/joml/Quaterniondc;", null, label0, label4, 4);
methodVisitor.visitMaxs(7, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Lnet/minecraft/class_2338;Lorg/joml/Quaterniond;Lorg/joml/Vector3d;Lorg/joml/Quaterniond;)V", null, null);
methodVisitor.visitParameter("otherConnectorPos", 0);
methodVisitor.visitParameter("targetRelativeOrientation", 0);
methodVisitor.visitParameter("initialRelativePosition", 0);
methodVisitor.visitParameter("initialRelativeOrientation", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "targetRelativeOrientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativePosition", "Lorg/joml/Vector3d;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativeOrientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("otherConnectorPos", "Lnet/minecraft/class_2338;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("targetRelativeOrientation", "Lorg/joml/Quaterniond;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("initialRelativePosition", "Lorg/joml/Vector3d;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("initialRelativeOrientation", "Lorg/joml/Quaterniond;", null, label0, label1, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "partialStep", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)V", null, null);
methodVisitor.visitParameter("connector", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(569, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "access$000", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)Lnet/minecraft/class_1937;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3218");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/api/sublevel/SubLevelContainer", "getContainer", "(Lnet/minecraft/class_3218;)Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(570, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "physicsSystem", "()Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(571, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem", "getPartialPhysicsTick", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(572, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "feet", "Lnet/createmod/catnip/animation/LerpedFloat;");
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/animation/LerpedFloat", "getValue", "(F)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(DSTORE, 6);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(573, label4);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15350", "(DDD)D", false);
methodVisitor.visitVarInsn(DSTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(574, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "step", "(Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;D)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(575, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("connector", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("container", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label1, label7, 2);
methodVisitor.visitLocalVariable("physicsSystem", "Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", null, label2, label7, 3);
methodVisitor.visitLocalVariable("partialPhysicsTick", "D", null, label3, label7, 4);
methodVisitor.visitLocalVariable("physicsTime", "D", null, label4, label7, 6);
methodVisitor.visitLocalVariable("lerpFactor", "D", null, label5, label7, 8);
methodVisitor.visitMaxs(6, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "step", "(Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;D)V", null, null);
methodVisitor.visitParameter("container", 0);
methodVisitor.visitParameter("connector", 0);
methodVisitor.visitParameter("lerpFactor", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(578, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(579, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "access$100", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(580, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "access$200", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "getContaining", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2382;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/sublevel/ServerSubLevel");
methodVisitor.visitVarInsn(ASTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(581, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "access$300", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "getContaining", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2382;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/sublevel/ServerSubLevel");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(582, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "$assertionsDisabled", "Z");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNE, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitJumpInsn(IFNONNULL, label6);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(583, label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", Opcodes.DOUBLE, "net/minecraft/class_2338", "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "dev/ryanhcode/sable/sublevel/ServerSubLevel", "dev/ryanhcode/sable/sublevel/ServerSubLevel"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "getTipPosition", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/companion/math/JOMLConversion", "toJOML", "(Lnet/minecraft/class_2374;)Lorg/joml/Vector3d;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(584, label7);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "getTipPosition", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/companion/math/JOMLConversion", "toJOML", "(Lnet/minecraft/class_2374;)Lorg/joml/Vector3d;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(585, label8);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("2.0"));
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15350", "(DDD)D", false);
methodVisitor.visitVarInsn(DSTORE, 11);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(586, label9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "constraintHandle", "Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;");
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(587, label11);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "constraintHandle", "Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle", "remove", "()V", true);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(590, label10);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"org/joml/Vector3d", "org/joml/Vector3d", Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativePosition", "Lorg/joml/Vector3d;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3d", "fma", "(DLorg/joml/Vector3dc;)Lorg/joml/Vector3d;", false);
methodVisitor.visitInsn(POP);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(591, label12);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintConfiguration");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativeOrientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "targetRelativeOrientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitTypeInsn(NEW, "org/joml/Quaterniond");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Quaterniond", "<init>", "()V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(592, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Quaterniond", "slerp", "(Lorg/joml/Quaterniondc;DLorg/joml/Quaterniond;)Lorg/joml/Quaterniond;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintConfiguration", "<init>", "(Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;Lorg/joml/Quaterniondc;)V", false);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(594, label14);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "physicsSystem", "()Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem", "getPipeline", "()Ldev/ryanhcode/sable/api/physics/PhysicsPipeline;", false);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/api/physics/PhysicsPipeline", "addConstraint", "(Ldev/ryanhcode/sable/api/physics/PhysicsPipelineBody;Ldev/ryanhcode/sable/api/physics/PhysicsPipelineBody;Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintConfiguration;)Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "constraintHandle", "Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;");
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(596, label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", Opcodes.DOUBLE, "net/minecraft/class_2338"}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("thisSubLevel", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, label4, label2, 7);
methodVisitor.visitLocalVariable("otherSubLevel", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, label5, label2, 8);
methodVisitor.visitLocalVariable("anchorPos", "Lorg/joml/Vector3d;", null, label7, label2, 9);
methodVisitor.visitLocalVariable("otherAnchorPos", "Lorg/joml/Vector3d;", null, label8, label2, 10);
methodVisitor.visitLocalVariable("rotationLerpFactor", "D", null, label9, label2, 11);
methodVisitor.visitLocalVariable("constraint", "Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintConfiguration;", null, label14, label2, 13);
methodVisitor.visitLocalVariable("other", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label3, label2, 6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("container", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label0, label15, 1);
methodVisitor.visitLocalVariable("connector", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label0, label15, 2);
methodVisitor.visitLocalVariable("lerpFactor", "D", null, label0, label15, 3);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label1, label15, 5);
methodVisitor.visitMaxs(10, 14);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;"), "otherConnectorPos;targetRelativeOrientation;initialRelativePosition;initialRelativeOrientation", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "targetRelativeOrientation", "Lorg/joml/Quaterniond;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativePosition", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativeOrientation", "Lorg/joml/Quaterniond;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;"), "otherConnectorPos;targetRelativeOrientation;initialRelativePosition;initialRelativeOrientation", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "targetRelativeOrientation", "Lorg/joml/Quaterniond;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativePosition", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativeOrientation", "Lorg/joml/Quaterniond;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;"), "otherConnectorPos;targetRelativeOrientation;initialRelativePosition;initialRelativeOrientation", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "targetRelativeOrientation", "Lorg/joml/Quaterniond;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativePosition", "Lorg/joml/Vector3d;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativeOrientation", "Lorg/joml/Quaterniond;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "otherConnectorPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "otherConnectorPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "targetRelativeOrientation", "()Lorg/joml/Quaterniond;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "targetRelativeOrientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "initialRelativePosition", "()Lorg/joml/Vector3d;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativePosition", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "initialRelativeOrientation", "()Lorg/joml/Quaterniond;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "initialRelativeOrientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(551, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "desiredAssertionStatus", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity$ConstraintSmoother", "$assertionsDisabled", "Z");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
