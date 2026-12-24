package asm.dev.simulated_team.simulated.content.physics_staff;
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
public class PhysicsStaffSubLevelObserverDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver", null, "java/lang/Object", new String[] { "dev/ryanhcode/sable/api/sublevel/SubLevelObserver" });

classWriter.visitSource("PhysicsStaffSubLevelObserver.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "level", "Lnet/minecraft/class_3218;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_3218;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver", "level", "Lnet/minecraft/class_3218;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(14, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "(Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;)V", null, null);
methodVisitor.visitParameter("subLevels", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver", "getPhysicsHandler", "()Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "tick", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("subLevels", "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;", null, label0, label2, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onSubLevelAdded", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)V", null, null);
methodVisitor.visitParameter("subLevel", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver", "getPhysicsHandler", "()Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "applyLockIfNeeded", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(22, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onSubLevelRemoved", "(Ldev/ryanhcode/sable/sublevel/SubLevel;Ldev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;)V", null, null);
methodVisitor.visitParameter("subLevel", 0);
methodVisitor.visitParameter("reason", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason", "REMOVED", "Ldev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(26, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver", "getPhysicsHandler", "()Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "removeLock", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("reason", "Ldev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPhysicsHandler", "()Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "get", "(Lnet/minecraft/class_3218;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffSubLevelObserver;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
