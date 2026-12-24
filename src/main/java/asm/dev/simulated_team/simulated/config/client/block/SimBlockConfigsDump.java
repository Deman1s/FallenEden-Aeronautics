package asm.dev.simulated_team.simulated.config.client.block;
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

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("SimBlockConfigs.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/config/client/block/SimBlockConfigs$Comments");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/client/block/SimBlockConfigs$Comments", "dev/simulated_team/simulated/config/client/block/SimBlockConfigs", "Comments", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigInt", "net/createmod/catnip/config/ConfigBase", "ConfigInt", ACC_PUBLIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "steeringWheelXOffset", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "steeringWheelYOffset", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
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
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, -1000);
methodVisitor.visitIntInsn(SIPUSH, 1000);
methodVisitor.visitLdcInsn("steering_wheel_x_offset");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs$Comments", "steeringWheelXOffset", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs", "steeringWheelXOffset", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(9, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, -1000);
methodVisitor.visitIntInsn(SIPUSH, 1000);
methodVisitor.visitLdcInsn("steering_wheel_y_offset");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs$Comments", "steeringWheelYOffset", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/client/block/SimBlockConfigs", "steeringWheelYOffset", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/client/block/SimBlockConfigs;", null, label0, label3, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jspecify/annotations/NonNull;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitLdcInsn("block");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/client/block/SimBlockConfigs;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
