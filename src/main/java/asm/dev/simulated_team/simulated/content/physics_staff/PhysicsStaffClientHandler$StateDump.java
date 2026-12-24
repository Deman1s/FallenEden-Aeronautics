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
public class PhysicsStaffClientHandler$StateDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "Ljava/lang/Enum<Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;>;", "java/lang/Enum", null);

classWriter.visitSource("PhysicsStaffClientHandler.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler", "State", ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "PASSIVE", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LOCKING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DRAGGING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "OPENING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(622, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "$VALUES", "[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(622, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(622, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(622, label0);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "PASSIVE", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "LOCKING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "DRAGGING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "OPENING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(623, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("PASSIVE");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "PASSIVE", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(624, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LOCKING");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "LOCKING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(625, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DRAGGING");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "DRAGGING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(626, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("OPENING");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "OPENING", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(622, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "$values", "()[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State", "$VALUES", "[Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$State;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
