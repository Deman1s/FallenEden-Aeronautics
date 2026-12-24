package asm.dev.simulated_team.simulated.content.entities.honey_glue;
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
public class HoneyGlueClientHandler$StateDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "Ljava/lang/Enum<Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;>;", "java/lang/Enum", null);

classWriter.visitSource("HoneyGlueClientHandler.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler", "State", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "UNBOUND", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "BINDING", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(370, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "$VALUES", "[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(370, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(370, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(370, label0);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "UNBOUND", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "BINDING", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(371, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("UNBOUND");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "UNBOUND", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(372, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("BINDING");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "BINDING", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(370, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "$values", "()[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State", "$VALUES", "[Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler$State;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
