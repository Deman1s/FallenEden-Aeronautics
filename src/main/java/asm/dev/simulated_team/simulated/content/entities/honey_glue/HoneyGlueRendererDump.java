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
public class HoneyGlueRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer", "Lnet/minecraft/class_897<Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;>;", "net/minecraft/class_897", null);

classWriter.visitSource("HoneyGlueRenderer.java", null);

classWriter.visitInnerClass("net/minecraft/class_5617$class_5618", "net/minecraft/class_5617", "class_5618", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5617$class_5618;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_897", "<init>", "(Lnet/minecraft/class_5617$class_5618;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_5617$class_5618;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getTextureLocation", "(Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;)Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitLdcInsn("");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60654", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("entity", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "shouldRender", "(Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;Lnet/minecraft/class_4604;DDD)Z", null, null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("frustum", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("entity", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("frustum", "Lnet/minecraft/class_4604;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label1, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label1, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label1, 7);
methodVisitor.visitMaxs(1, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "method_3931", "(Lnet/minecraft/class_1297;)Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer", "getTextureLocation", "(Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "method_3933", "(Lnet/minecraft/class_1297;Lnet/minecraft/class_4604;DDD)Z", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer", "shouldRender", "(Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;Lnet/minecraft/class_4604;DDD)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(9, 9);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
