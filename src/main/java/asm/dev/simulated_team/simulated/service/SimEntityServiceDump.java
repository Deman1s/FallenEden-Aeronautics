package asm.dev.simulated_team.simulated.service;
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
public class SimEntityServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/service/SimEntityService", null, "java/lang/Object", null);

classWriter.visitSource("SimEntityService.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "dev/simulated_team/simulated/index/SimEntityTypes", "EntityLoaderData", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/simulated_team/simulated/service/SimEntityService;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getCustomData", "(Lnet/minecraft/class_1297;)Lnet/minecraft/class_2487;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getPlayerReach", "(Lnet/minecraft/class_1657;)D", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "isFake", "(Lnet/minecraft/class_1657;)Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "loaderEntityTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", "<T:Lnet/minecraft/class_1297;P:Ljava/lang/Object;>(Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/service/SimEntityService;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/service/ServiceUtil", "load", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/service/SimEntityService");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/service/SimEntityService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimEntityService;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
