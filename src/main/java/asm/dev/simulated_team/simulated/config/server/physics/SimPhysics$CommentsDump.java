package asm.dev.simulated_team.simulated.config.server.physics;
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
public class SimPhysics$CommentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/config/server/physics/SimPhysics$Comments", null, "java/lang/Object", null);

classWriter.visitSource("SimPhysics.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/config/server/physics/SimPhysics");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/server/physics/SimPhysics$Comments", "dev/simulated_team/simulated/config/server/physics/SimPhysics", "Comments", ACC_PRIVATE | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "redstoneMagnetStrength", "Ljava/lang/String;", null, "The maximum force two magnets will apply towards each other");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "dockingConnectorStrength", "Ljava/lang/String;", null, "The maximum force two docking connectors will apply towards each other");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "redstoneMagnetLinearAccelerationClamping", "Ljava/lang/String;", null, "Limit for linear acceleration for a magnet pair");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "redstoneMagnetAngularAccelerationClamping", "Ljava/lang/String;", null, "Limit for angular acceleration for a magnet pair");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "dockingConnectorLinearAccelerationClamping", "Ljava/lang/String;", null, "Limit for linear acceleration for a docking connector pair");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "dockingConnectorAngularAccelerationClamping", "Ljava/lang/String;", null, "Limit for angular acceleration for a docking connector pair");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "swivelBearingStiffness", "Ljava/lang/String;", null, "The stiffness of locked swivel bearing joints");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "swivelBearingDamping", "Ljava/lang/String;", null, "The damping of locked swivel bearing joints");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "swivelBearingFriction", "Ljava/lang/String;", null, "The friction / damping of unlocked swivel bearing joints");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "dockingConnectorAngleTolerance", "Ljava/lang/String;", null, "The angle tolerance in degrees for docking connectors to link");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "dockingConnectorDistanceTolerance", "Ljava/lang/String;", null, "The distance tolerance in blocks for docking connectors to link");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "handleMaxForce", "Ljava/lang/String;", null, "The maximum force handles are allowed to apply to the contraption they are attached to");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "physicsStaffLinearStiffness", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "physicsStaffLinearDamping", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "physicsStaffAngularStiffness", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "physicsStaffAngularDamping", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/physics/SimPhysics$Comments;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitLdcInsn("The linear stiffness of the joint motors used to hold sub-levels by the Creative Physics Staff");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/physics/SimPhysics$Comments", "physicsStaffLinearStiffness", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(74, label1);
methodVisitor.visitLdcInsn("The linear damping of the joint motors used to hold sub-levels by the Creative Physics Staff");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/physics/SimPhysics$Comments", "physicsStaffLinearDamping", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(75, label2);
methodVisitor.visitLdcInsn("The angular stiffness of the joint motors used to hold sub-levels by the Creative Physics Staff");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/physics/SimPhysics$Comments", "physicsStaffAngularStiffness", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(76, label3);
methodVisitor.visitLdcInsn("The angular damping of the joint motors used to hold sub-levels by the Creative Physics Staff");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/physics/SimPhysics$Comments", "physicsStaffAngularDamping", "Ljava/lang/String;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
