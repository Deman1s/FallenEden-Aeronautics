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
public class SimAssembly$CommentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", null, "java/lang/Object", null);

classWriter.visitSource("SimAssembly.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/config/server/blocks/SimAssembly");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "Comments", ACC_PRIVATE | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_STATIC, "honeyGlueRange", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "mergingGlueRange", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "maxBlocksMoved", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "maxDisassemblyTicks", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "disassemblyDegreeTolerance", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "disassemblyMaxVelocity", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "disassemblyMaxAngularVelocity", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "disallowMidAirDisassembly", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitLdcInsn("Maximum range in blocks which honey glue may initially be placed");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "honeyGlueRange", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(36, label1);
methodVisitor.visitLdcInsn("Maximum range in blocks which merging glue may be placed by items such as slime balls");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "mergingGlueRange", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(37, label2);
methodVisitor.visitLdcInsn("Maximum amount of blocks in a structure assemble-able by Physics Assemblers, Swivel Bearings, or other means.");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "maxBlocksMoved", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(38, label3);
methodVisitor.visitLdcInsn("The amount of ticks that disassembly alignment is allowed to take before failing.");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "maxDisassemblyTicks", "Ljava/lang/String;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(39, label4);
methodVisitor.visitLdcInsn("The maximum amount of degrees a Simulated Contraption is allowed to be tilted to fully disassemble");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disassemblyDegreeTolerance", "Ljava/lang/String;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(40, label5);
methodVisitor.visitLdcInsn("The maximum velocity a Simulated Contraption is allowed to disassemble at in m/s");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disassemblyMaxVelocity", "Ljava/lang/String;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(41, label6);
methodVisitor.visitLdcInsn("The maximum angular velocity a Simulated Contraption is allowed to disassemble at in rad/s");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disassemblyMaxAngularVelocity", "Ljava/lang/String;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(42, label7);
methodVisitor.visitLdcInsn("Disallow disassembly of Simulated Contraptions in mid-air, requiring them to be within a few chunk sections of terrain");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimAssembly$Comments", "disallowMidAirDisassembly", "Ljava/lang/String;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
