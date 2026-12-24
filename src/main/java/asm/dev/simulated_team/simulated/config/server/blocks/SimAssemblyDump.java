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
public class SimAssemblyDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("SimAssembly.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "Comments", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigInt", "net/createmod/catnip/config/ConfigBase", "ConfigInt", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigBool", "net/createmod/catnip/config/ConfigBase", "ConfigBool", ACC_PUBLIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxBlocksMoved", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "honeyGlueRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "mergingGlueRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "maxDisassemblyTicks", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "disassemblyDegreeTolerance", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "disassemblyMaxVelocity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "disassemblyMaxAngularVelocity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "disallowMidAirDisassembly", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "primaryDisassembly", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", null, null);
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
methodVisitor.visitLdcInsn(Integer.valueOf(128000));
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("maxBlocksMoved");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "maxBlocksMoved", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "i", "(IILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "maxBlocksMoved", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(10, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn("honeyGlueRange");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "honeyGlueRange", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "i", "(IIILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "honeyGlueRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(11, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("4.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("mergingGlueRange");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "mergingGlueRange", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "mergingGlueRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(12, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 20);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitLdcInsn("maxDisassemblyTicks");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "maxDisassemblyTicks", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "i", "(IILjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigInt;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "maxDisassemblyTicks", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(13, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("4.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn("disassemblyDegreeTolerance");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disassemblyDegreeTolerance", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "f", "(FFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "disassemblyDegreeTolerance", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(16, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("5.0"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn("disassemblyMaxVelocity");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disassemblyMaxVelocity", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "f", "(FFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "disassemblyMaxVelocity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(17, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("1.5707964"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn("disassemblyMaxAngularVelocity");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disassemblyMaxAngularVelocity", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "f", "(FFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "disassemblyMaxAngularVelocity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(20, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("disallowMidAirDisassembly");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disallowMidAirDisassembly", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "b", "(ZLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "disallowMidAirDisassembly", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(21, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Primary Disassembly");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("Whether only the original Physics Assembler can disassemble the Sub-Level it assembled");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("Disabling allows *ALL* Physics Assemblers to disassemble any Sub-Level");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "b", "(ZLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "primaryDisassembly", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;");
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimAssembly;", null, label0, label10, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitLdcInsn("assembly");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimAssembly;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
