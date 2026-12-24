package asm.dev.simulated_team.simulated.fabric.service;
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
public class FabricSimEntityServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricSimEntityService", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/service/SimEntityService" });

classWriter.visitSource("FabricSimEntityService.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "dev/simulated_team/simulated/index/SimEntityTypes", "EntityLoaderData", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "CUSTOM_DATA", "Lnet/fabricmc/fabric/api/attachment/v1/AttachmentType;", "Lnet/fabricmc/fabric/api/attachment/v1/AttachmentType<Lnet/minecraft/class_2487;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimEntityService;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getCustomData", "(Lnet/minecraft/class_1297;)Lnet/minecraft/class_2487;", null, null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimEntityService", "CUSTOM_DATA", "Lnet/fabricmc/fabric/api/attachment/v1/AttachmentType;");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_2487", "<init>", "()V", false), Type.getType("()Lnet/minecraft/class_2487;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/attachment/v1/AttachmentTarget", "getAttachedOrCreate", "(Lnet/fabricmc/fabric/api/attachment/v1/AttachmentType;Ljava/util/function/Supplier;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2487");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimEntityService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPlayerReach", "(Lnet/minecraft/class_1657;)D", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_5134", "field_47758", "Lnet/minecraft/class_6880;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_45325", "(Lnet/minecraft/class_6880;)D", false);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimEntityService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isFake", "(Lnet/minecraft/class_1657;)Z", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Object", "getClass", "()Ljava/lang/Class;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "getSimpleName", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "toLowerCase", "()Ljava/lang/String;", false);
methodVisitor.visitLdcInsn("fake");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "contains", "(Ljava/lang/CharSequence;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimEntityService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "loaderEntityTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", "<T:Lnet/minecraft/class_1297;P:Ljava/lang/Object;>(Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimEntityService", "lambda$loaderEntityTransform$0", "(Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;Lnet/minecraft/class_1299$class_1300;)V", false), Type.getType("(Lnet/minecraft/class_1299$class_1300;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimEntityService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/EntityBuilder;", "Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("data", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$loaderEntityTransform$0", "(Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;Lnet/minecraft/class_1299$class_1300;)V", null, null);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "immuneToFire", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1299$class_1300", "method_19947", "()Lnet/minecraft/class_1299$class_1300;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "width", "()F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "height", "()F", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1299$class_1300", "method_17687", "(FF)Lnet/minecraft/class_1299$class_1300;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(50, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "clientTrackingRange", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1299$class_1300", "method_27299", "(I)Lnet/minecraft/class_1299$class_1300;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(51, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "updateFrequency", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1299$class_1300", "method_27300", "(I)Lnet/minecraft/class_1299$class_1300;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(52, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "sendVelocity", "()Z", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(53, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("data", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_1299$class_1300;", null, label0, label7, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitLdcInsn("custom_data");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(22, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2487", "field_25128", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/attachment/v1/AttachmentRegistry", "createPersistent", "(Lnet/minecraft/class_2960;Lcom/mojang/serialization/Codec;)Lnet/fabricmc/fabric/api/attachment/v1/AttachmentType;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimEntityService", "CUSTOM_DATA", "Lnet/fabricmc/fabric/api/attachment/v1/AttachmentType;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
