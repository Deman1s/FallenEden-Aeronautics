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
public class AeroPhysicsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/config/server/AeroPhysics", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("AeroPhysics.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "dev/eriksonn/aeronautics/config/server/AeroPhysics", "Comments", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "mountedPotatoCannonMagnitude", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "propellerBearingThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "propellerBearingAirflowMult", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "woodenPropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "woodenPropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "andesitePropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "andesitePropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "smartPropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "smartPropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "hotAirStrength", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "steamStrength", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/config/ConfigBase", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(7, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.2"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("recoil_magnitude");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "mountedPotatoCannonComment", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "mountedPotatoCannonMagnitude", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(10, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.2"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("propellerBearingThrust");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "propellerBearingThrust", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "propellerBearingThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(13, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.05"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("propellerBearingAirflow");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "propellerBearingAirflow", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "propellerBearingAirflowMult", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(16, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("woodenPropellerThrust");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "woodenPropellerThrust", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "woodenPropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(19, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("woodenPropellerAirflow");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "woodenPropellerAirflow", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "woodenPropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(22, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("andesitePropellerThrust");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "andesitePropellerThrust", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "andesitePropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(25, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("andesitePropellerAirflow");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "andesitePropellerAirflow", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "andesitePropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(28, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("smartPropellerThrust");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "smartPropellerThrust", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "smartPropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(31, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("smartPropellerAirflow");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "smartPropellerAirflow", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "smartPropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(34, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("1.5"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("hotAirStrength");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "hotAirStrength", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "hotAirStrength", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(35, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("1.5"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("steamStrength");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroPhysics$Comments", "steamStrength", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "steamStrength", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics;", null, label0, label12, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitLdcInsn("physics");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
