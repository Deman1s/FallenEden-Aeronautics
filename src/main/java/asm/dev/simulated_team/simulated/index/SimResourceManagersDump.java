package asm.dev.simulated_team.simulated.index;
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
public class SimResourceManagersDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimResourceManagers", null, "java/lang/Object", null);

classWriter.visitSource("SimResourceManagers.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "SIMULATED_SECTION", "Ldev/simulated_team/simulated/api/SimpleResourceManager;", "Ldev/simulated_team/simulated/api/SimpleResourceManager<Ldev/simulated_team/simulated/client/sections/SimulatedSection;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "GREEBLE", "Ldev/simulated_team/simulated/api/SimpleResourceManager;", "Ldev/simulated_team/simulated/api/SimpleResourceManager<Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "SEARCH_ALIAS", "Ldev/simulated_team/simulated/api/SimpleResourceManager;", "Ldev/simulated_team/simulated/api/SimpleResourceManager<Ldev/simulated_team/simulated/client/SearchAlias;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimResourceManagers;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/sections/SimulatedSection", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("sections");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(10, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/api/SimpleResourceManager", "create", "(Lcom/mojang/serialization/Codec;Lnet/minecraft/class_2960;)Ldev/simulated_team/simulated/api/SimpleResourceManager;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(13, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/SimpleResourceManager", "sorted", "()Ldev/simulated_team/simulated/api/SimpleResourceManager;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimResourceManagers", "SIMULATED_SECTION", "Ldev/simulated_team/simulated/api/SimpleResourceManager;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(14, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("greebles");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/api/SimpleResourceManager", "create", "(Lcom/mojang/serialization/Codec;Lnet/minecraft/class_2960;)Ldev/simulated_team/simulated/api/SimpleResourceManager;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimResourceManagers", "GREEBLE", "Ldev/simulated_team/simulated/api/SimpleResourceManager;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(15, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/SearchAlias", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("search_aliases");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/api/SimpleResourceManager", "create", "(Lcom/mojang/serialization/Codec;Lnet/minecraft/class_2960;)Ldev/simulated_team/simulated/api/SimpleResourceManager;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimResourceManagers", "SEARCH_ALIAS", "Ldev/simulated_team/simulated/api/SimpleResourceManager;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
