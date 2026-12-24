package asm.dev.ryanhcode.offroad.config.server;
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
public class OffroadBlockConfigsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("OffroadBlockConfigs.java", null);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigInt", "net/createmod/catnip/config/ConfigBase", "ConfigInt", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigBool", "net/createmod/catnip/config/ConfigBase", "ConfigBool", ACC_PUBLIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "boreheadBearingSearchRadius", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "boreheadBearingStallRecoveryTicks", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "boreheadBearingStallingEnabled", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "boreheadBearingRotationDivisor", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/config/ConfigBase", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(9, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("1.5"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("10.0"));
methodVisitor.visitLdcInsn("borehead_bearing_search_radius");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("The block gathering search radius of the borehead bearing");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "boreheadBearingSearchRadius", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(12, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("borehead_bearing_stall_recovery_ticks");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("The amount of ticks it takes for the borehead bearing to recover from an item stall");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "i", "(IILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "boreheadBearingStallRecoveryTicks", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(15, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("borehead_bearing_stalling_enabled");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Whether the borehead bearing should stall when it doesn't have enough room to accept a mined block");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "b", "(ZLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "boreheadBearingStallingEnabled", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(20, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("4.0"));
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitLdcInsn("borehead_bearing_rotation_divisor");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("The divisor used to determine the max speed of the attached borehead contraption contraption");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "f", "(FFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/config/server/OffroadBlockConfigs", "boreheadBearingRotationDivisor", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/config/server/OffroadBlockConfigs;", null, label0, label5, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitLdcInsn("blocks");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/config/server/OffroadBlockConfigs;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
