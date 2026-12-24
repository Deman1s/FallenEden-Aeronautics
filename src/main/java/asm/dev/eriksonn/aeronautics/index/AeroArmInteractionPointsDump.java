package asm.dev.eriksonn.aeronautics.index;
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
public class AeroArmInteractionPointsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints", null, "java/lang/Object", null);

classWriter.visitSource("AeroArmInteractionPoints.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/index/AeroArmInteractionPoints$MountedPotatoCannonType");

classWriter.visitNestMember("dev/eriksonn/aeronautics/index/AeroArmInteractionPoints$MountedPotatoCannonPoint");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroArmInteractionPoints$MountedPotatoCannonType", "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints", "MountedPotatoCannonType", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroArmInteractionPoints$MountedPotatoCannonPoint", "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints", "MountedPotatoCannonPoint", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroArmInteractionPoints;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "register", "(Ljava/lang/String;Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;)V", "<T:Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;>(Ljava/lang/String;TT;)V", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("aeronautics:");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/RegistryBridge", "arm", "(Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;Ljava/lang/String;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;", "TT;", label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitLdcInsn("mounted_potato_cannon_point");
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints$MountedPotatoCannonType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("mounted_potato_cannon_point");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints$MountedPotatoCannonType", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints", "register", "(Ljava/lang/String;Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(25, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
