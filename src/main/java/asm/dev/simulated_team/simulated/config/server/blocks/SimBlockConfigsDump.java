package asm.dev.simulated_team.simulated.config.server.blocks;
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
public class SimBlockConfigsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("SimBlockConfigs.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs$Comments");

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigInt", "net/createmod/catnip/config/ConfigBase", "ConfigInt", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs$Comments", "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "Comments", ACC_PRIVATE | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "opticalSensorRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "laserPointerRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxRopeRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxRopeStretchAllowed", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxRopeZiplineAngle", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxSwivelBearingSpeed", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "dockingConnectorFECapacity", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "dockingConnectorFEThroughput", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(7, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/config/ConfigBase", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(8, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 15);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn("optical_sensor_max_range");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Maximum range for the Optical Sensor");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "opticalSensorRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(11, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 100);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn("laser_pointer_max_range");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Maximum range for the Laser Pointer");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "laserPointerRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(12, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("40.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("1000.0"));
methodVisitor.visitLdcInsn("max_rope_range");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Maximum range for rope connections");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "maxRopeRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(13, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("25.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("100.0"));
methodVisitor.visitLdcInsn("max_rope_winch_stretch_allowed");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Maximum percent the rope mounted on a Rope Winch is allowed to stretch before not accepting input");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "maxRopeStretchAllowed", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(20, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("85.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("90.0"));
methodVisitor.visitLdcInsn("max_rope_zipline_angle");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Steepest angle at which a rope can be grabbed onto using a wrench in degrees");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "maxRopeZiplineAngle", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(23, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("96.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("256.0"));
methodVisitor.visitLdcInsn("max_swivel_bearing_speed");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("The maximum RPM a Swivel Bearing is allowed to rotate at");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "maxSwivelBearingSpeed", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(26, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(SIPUSH, 10000);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn("docking_connector_fe_capacity");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("The maximum FE capacity of Docking Connectors");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "dockingConnectorFECapacity", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(29, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(SIPUSH, 10000);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn("docking_connector_fe_throughput");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("The maximum FE/t throughput of Docking Connectors");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimBlockConfigs", "dockingConnectorFEThroughput", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimBlockConfigs;", null, label0, label9, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitLdcInsn("blocks");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimBlockConfigs;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
