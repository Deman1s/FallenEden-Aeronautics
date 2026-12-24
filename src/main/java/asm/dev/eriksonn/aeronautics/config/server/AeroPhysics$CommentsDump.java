package asm.dev.eriksonn.aeronautics.config.server;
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
public class AeroPhysics$CommentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", null, "java/lang/Object", null);

classWriter.visitSource("AeroPhysics.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/config/server/AeroPhysics");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "dev/eriksonn/aeronautics/config/server/AeroPhysics", "Comments", ACC_PRIVATE | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_STATIC, "mountedPotatoCannonComment", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "propellerBearingThrust", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "woodenPropellerThrust", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "woodenPropellerAirflow", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "andesitePropellerThrust", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "andesitePropellerAirflow", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "smartPropellerThrust", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "smartPropellerAirflow", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "propellerBearingAirflow", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "hotAirStrength", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "steamStrength", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics$Comments;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitLdcInsn("The recoil magnitude used whenever the Mounted Potato Cannon shoots");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "mountedPotatoCannonComment", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(43, label1);
methodVisitor.visitLdcInsn("Thrust scaling for Propeller Bearings");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "propellerBearingThrust", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(44, label2);
methodVisitor.visitLdcInsn("Thrust scaling for Wooden Propellers");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "woodenPropellerThrust", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(45, label3);
methodVisitor.visitLdcInsn("Airflow scaling for Wooden Propellers");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "woodenPropellerAirflow", "Ljava/lang/String;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(46, label4);
methodVisitor.visitLdcInsn("Thrust scaling for Andesite Propellers");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "andesitePropellerThrust", "Ljava/lang/String;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(47, label5);
methodVisitor.visitLdcInsn("Airflow scaling for Andesite Propellers");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "andesitePropellerAirflow", "Ljava/lang/String;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(48, label6);
methodVisitor.visitLdcInsn("Thrust scaling for Smart Propellers");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "smartPropellerThrust", "Ljava/lang/String;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(49, label7);
methodVisitor.visitLdcInsn("Airflow scaling for Smart Propellers");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "smartPropellerAirflow", "Ljava/lang/String;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(50, label8);
methodVisitor.visitLdcInsn("Airflow scaling for Propeller Bearings");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "propellerBearingAirflow", "Ljava/lang/String;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(51, label9);
methodVisitor.visitLdcInsn("kpg lifted per cubic meter of Hot Air");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "hotAirStrength", "Ljava/lang/String;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(52, label10);
methodVisitor.visitLdcInsn("kpg lifted per cubic meter of Steam");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "steamStrength", "Ljava/lang/String;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
