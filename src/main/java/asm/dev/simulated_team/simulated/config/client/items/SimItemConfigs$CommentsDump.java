package asm.dev.simulated_team.simulated.config.client.items;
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
public class SimItemConfigs$CommentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", null, "java/lang/Object", null);

classWriter.visitSource("SimItemConfigs.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/config/client/items/SimItemConfigs");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "Comments", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_STATIC, "displayProperties", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "physicsStaffScrollSensitivity", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "physicsStaffRotateSensitivity", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_STATIC, "showNewPonderTag", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitLdcInsn("When to display physics properties in block tooltips");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "displayProperties", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitLdcInsn("The sensitivity of scrolling when holding a sub-level with the Creative Physics Staff");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "physicsStaffScrollSensitivity", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitLdcInsn("The sensitivity of rotation when holding a sub-level with the Creative Physics Staff");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "physicsStaffRotateSensitivity", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitLdcInsn("If ponders that have new additions should display the \"(New!)\" text");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "showNewPonderTag", "Ljava/lang/String;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
