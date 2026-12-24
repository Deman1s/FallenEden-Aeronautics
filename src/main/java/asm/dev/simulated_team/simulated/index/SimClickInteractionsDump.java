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
public class SimClickInteractionsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimClickInteractions", null, "java/lang/Object", null);

classWriter.visitSource("SimClickInteractions.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimClickInteractions$SpringHandler");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimClickInteractions$HandleHandler");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$HandleHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "HandleHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "PhysicsAssemblerHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "SteeringWheelHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "ThrottleLeverHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$SpringHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "SpringHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CLICK_INTERACTION_ENTRIES", "Ljava/util/Set;", "Ljava/util/Set<Ljava/lang/Object;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HANDLE_HANDLER", "Ldev/simulated_team/simulated/index/SimClickInteractions$HandleHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_ASSEMBLER_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEERING_WHEEL_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THROTTLE_LEVER_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPRING_INTERACTION", "Ldev/simulated_team/simulated/index/SimClickInteractions$SpringHandler;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimClickInteractions;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "(Ljava/lang/Object;)Ljava/lang/Object;", "<T:Ljava/lang/Object;>(TT;)TT;", null);
methodVisitor.visitParameter("interaction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "CLICK_INTERACTION_ENTRIES", "Ljava/util/Set;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("interaction", "Ljava/lang/Object;", "TT;", label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectOpenHashSet");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectOpenHashSet", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "CLICK_INTERACTION_ENTRIES", "Ljava/util/Set;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimClickInteractions$HandleHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimClickInteractions$HandleHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "HANDLE_HANDLER", "Ldev/simulated_team/simulated/index/SimClickInteractions$HandleHandler;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "PHYSICS_ASSEMBLER_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "STEERING_WHEEL_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(37, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "THROTTLE_LEVER_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(38, label5);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimClickInteractions$SpringHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimClickInteractions$SpringHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "SPRING_INTERACTION", "Ldev/simulated_team/simulated/index/SimClickInteractions$SpringHandler;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
