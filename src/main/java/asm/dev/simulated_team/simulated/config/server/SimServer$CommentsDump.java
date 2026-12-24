package asm.dev.simulated_team.simulated.config.server;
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
public class SimServer$CommentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/config/server/SimServer$Comments", null, "java/lang/Object", null);

classWriter.visitSource("SimServer.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/config/server/SimServer");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/server/SimServer$Comments", "dev/simulated_team/simulated/config/server/SimServer", "Comments", ACC_PRIVATE | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_STATIC, "kinetics", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "assembly", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "physics", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "blockConfig", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "equipmentConfig", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/SimServer$Comments;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitLdcInsn("Parameters and abilities of Simulated's kinetic mechanisms");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/SimServer$Comments", "kinetics", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitLdcInsn("Settings for sub-level assembly");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/SimServer$Comments", "assembly", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitLdcInsn("Parameters related to the physics of Simulated Contraptions");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/SimServer$Comments", "physics", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(25, label3);
methodVisitor.visitLdcInsn("Parameters and abilities of Simulated Blocks");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/SimServer$Comments", "blockConfig", "Ljava/lang/String;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(26, label4);
methodVisitor.visitLdcInsn("Equipment and gadgets added by Simulated");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/SimServer$Comments", "equipmentConfig", "Ljava/lang/String;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
