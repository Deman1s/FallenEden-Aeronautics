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
public class SimStressDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/config/server/blocks/SimStress", null, "com/simibubi/create/infrastructure/config/CStress", null);

classWriter.visitSource("SimStress.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/config/server/blocks/SimStress$Comments");

classWriter.visitInnerClass("dev/simulated_team/simulated/config/server/blocks/SimStress$Comments", "dev/simulated_team/simulated/config/server/blocks/SimStress", "Comments", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("net/neoforged/neoforge/common/ModConfigSpec$Builder", "net/neoforged/neoforge/common/ModConfigSpec", "Builder", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/neoforged/neoforge/common/ModConfigSpec$ConfigValue", "net/neoforged/neoforge/common/ModConfigSpec", "ConfigValue", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_IMPACTS", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap<Lnet/minecraft/class_2960;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_CAPACITIES", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap<Lnet/minecraft/class_2960;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/infrastructure/config/CStress", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimStress;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerAll", "(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(".");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress$Comments", "su", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress$Comments", "impact", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "comment", "([Ljava/lang/String;)Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", false);
methodVisitor.visitLdcInsn("impact");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "push", "(Ljava/lang/String;)Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "DEFAULT_IMPACTS", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/simulated_team/simulated/config/server/blocks/SimStress;Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimStress", "lambda$registerAll$0", "(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;Lnet/minecraft/class_2960;Ljava/lang/Double;)V", false), Type.getType("(Lnet/minecraft/class_2960;Ljava/lang/Double;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/Object2DoubleMap", "forEach", "(Ljava/util/function/BiConsumer;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "pop", "()Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(23, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn(".");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress$Comments", "su", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress$Comments", "capacity", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "comment", "([Ljava/lang/String;)Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", false);
methodVisitor.visitLdcInsn("capacity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "push", "(Ljava/lang/String;)Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(24, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "DEFAULT_CAPACITIES", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/simulated_team/simulated/config/server/blocks/SimStress;Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/config/server/blocks/SimStress", "lambda$registerAll$1", "(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;Lnet/minecraft/class_2960;Ljava/lang/Double;)V", false), Type.getType("(Lnet/minecraft/class_2960;Ljava/lang/Double;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/Object2DoubleMap", "forEach", "(Ljava/util/function/BiConsumer;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(25, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "pop", "()Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(26, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimStress;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", null, label0, label7, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setNoImpact", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "<B:Lnet/minecraft/class_2248;P:Ljava/lang/Object;>()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lcom/tterrag/registrate/builders/BlockBuilder<TB;TP;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "<B:Lnet/minecraft/class_2248;P:Ljava/lang/Object;>(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lcom/tterrag/registrate/builders/BlockBuilder<TB;TP;>;>;", null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(DLOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "lambda$setImpact$2", "(DLcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("value", "D", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setCapacity", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "<B:Lnet/minecraft/class_2248;P:Ljava/lang/Object;>(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lcom/tterrag/registrate/builders/BlockBuilder<TB;TP;>;>;", null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(DLOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "lambda$setCapacity$3", "(DLcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("value", "D", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "setGeneratorSpeed", "(I)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "<B:Lnet/minecraft/class_2248;P:Ljava/lang/Object;>(I)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lcom/tterrag/registrate/builders/BlockBuilder<TB;TP;>;>;", null);
methodVisitor.visitParameter("speed", 0);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/StressBridge", "speed", "(I)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "assertFromSimulated", "(Lcom/tterrag/registrate/builders/BlockBuilder;)V", "(Lcom/tterrag/registrate/builders/BlockBuilder<**>;)V", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "getOwner", "()Lcom/tterrag/registrate/AbstractRegistrate;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/AbstractRegistrate", "getModid", "()Ljava/lang/String;", false);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Non-Simulated blocks cannot be added to Simulated's config.");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(56, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/BlockBuilder;", "Lcom/tterrag/registrate/builders/BlockBuilder<**>;", label0, label3, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$setGeneratorSpeed$4", "(I)Lnet/createmod/catnip/data/Couple;", null, null);
methodVisitor.visitParameter("speed", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/data/Couple", "create", "(Ljava/lang/Object;Ljava/lang/Object;)Lnet/createmod/catnip/data/Couple;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("speed", "I", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$setCapacity$3", "(DLcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "assertFromSimulated", "(Lcom/tterrag/registrate/builders/BlockBuilder;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(43, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "DEFAULT_CAPACITIES", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(DLOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/Object2DoubleMap", "put", "(Ljava/lang/Object;D)D", true);
methodVisitor.visitInsn(POP2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(44, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("value", "D", null, label0, label3, 0);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/BlockBuilder;", null, label0, label3, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$setImpact$2", "(DLcom/tterrag/registrate/builders/BlockBuilder;)Lcom/tterrag/registrate/builders/BlockBuilder;", null, null);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "assertFromSimulated", "(Lcom/tterrag/registrate/builders/BlockBuilder;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "DEFAULT_IMPACTS", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(DLOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/Object2DoubleMap", "put", "(Ljava/lang/Object;D)D", true);
methodVisitor.visitInsn(POP2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("value", "D", null, label0, label3, 0);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/BlockBuilder;", null, label0, label3, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$registerAll$1", "(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;Lnet/minecraft/class_2960;Ljava/lang/Double;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/config/server/blocks/SimStress", "capacities", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2960", "method_12832", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "define", "(Ljava/lang/String;Ljava/lang/Object;)Lnet/neoforged/neoforge/common/ModConfigSpec$ConfigValue;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimStress;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Double;", null, label0, label1, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$registerAll$0", "(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;Lnet/minecraft/class_2960;Ljava/lang/Double;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/config/server/blocks/SimStress", "impacts", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2960", "method_12832", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "define", "(Ljava/lang/String;Ljava/lang/Object;)Lnet/neoforged/neoforge/common/ModConfigSpec$ConfigValue;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/server/blocks/SimStress;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Double;", null, label0, label1, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2DoubleOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2DoubleOpenHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "DEFAULT_IMPACTS", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2DoubleOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2DoubleOpenHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/config/server/blocks/SimStress", "DEFAULT_CAPACITIES", "Lit/unimi/dsi/fastutil/objects/Object2DoubleMap;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
