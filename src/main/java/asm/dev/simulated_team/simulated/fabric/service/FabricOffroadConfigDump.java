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
public class FabricOffroadConfigDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", null, "java/lang/Object", new String[] { "dev/ryanhcode/offroad/config/OffroadConfig" });

classWriter.visitSource("FabricOffroadConfig.java", null);

classWriter.visitInnerClass("net/neoforged/fml/config/ModConfig$Type", "net/neoforged/fml/config/ModConfig", "Type", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/simibubi/create/infrastructure/config/CStress", "com/simibubi/create/api/stress/BlockStressValues", "IStressValueProvider", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "client", "Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "serverRegistered", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "clientRegistered", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNCHRONIZED, "ensureServerRegistered", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "serverRegistered", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(19, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "serverRegistered", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(23, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/config/server/OffroadServer", "<init>", "()V", false), Type.getType("()Ldev/ryanhcode/offroad/config/server/OffroadServer;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "build", "(Ljava/util/function/Supplier;)Lnet/createmod/catnip/config/ConfigBase;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/config/server/OffroadServer");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(24, label4);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "listen", "(Ljava/lang/String;Lnet/createmod/catnip/config/ConfigBase;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(25, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeConfigRegistry", "INSTANCE", "Lfuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeConfigRegistry;");
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitFieldInsn(GETSTATIC, "net/neoforged/fml/config/ModConfig$Type", "SERVER", "Lnet/neoforged/fml/config/ModConfig$Type;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/config/server/OffroadServer", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
methodVisitor.visitLdcInsn("offroad-server.toml");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeConfigRegistry", "register", "(Ljava/lang/String;Lnet/neoforged/fml/config/ModConfig$Type;Lnet/neoforged/fml/config/IConfigSpec;Ljava/lang/String;)Lnet/neoforged/fml/config/ModConfig;", true);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(27, label6);
methodVisitor.visitLdcInsn("offroad");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/config/server/OffroadServer", "kinetics", "Ldev/ryanhcode/offroad/config/server/OffroadKinetics;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/config/server/OffroadKinetics", "stressValues", "Ldev/ryanhcode/offroad/config/server/OffroadStress;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/StressBridge", "register", "(Ljava/lang/String;Lcom/simibubi/create/infrastructure/config/CStress;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(28, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label8, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNCHRONIZED, "ensureClientRegistered", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "clientRegistered", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(32, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "clientRegistered", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/config/client/OffroadClientConfig", "<init>", "()V", false), Type.getType("()Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "build", "(Ljava/util/function/Supplier;)Lnet/createmod/catnip/config/ConfigBase;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/config/client/OffroadClientConfig");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "client", "Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(37, label4);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "client", "Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "listen", "(Ljava/lang/String;Lnet/createmod/catnip/config/ConfigBase;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(38, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeConfigRegistry", "INSTANCE", "Lfuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeConfigRegistry;");
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitFieldInsn(GETSTATIC, "net/neoforged/fml/config/ModConfig$Type", "CLIENT", "Lnet/neoforged/fml/config/ModConfig$Type;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "client", "Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/config/client/OffroadClientConfig", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
methodVisitor.visitLdcInsn("offroad-client.toml");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeConfigRegistry", "register", "(Ljava/lang/String;Lnet/neoforged/fml/config/ModConfig$Type;Lnet/neoforged/fml/config/IConfigSpec;Ljava/lang/String;)Lnet/neoforged/fml/config/ModConfig;", true);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(40, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label7, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getServerConfig", "()Ldev/ryanhcode/offroad/config/server/OffroadServer;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "ensureServerRegistered", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;");
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getClientConfig", "()Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "ensureClientRegistered", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(51, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "client", "Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;");
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "serverLoaded", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "server", "Ldev/ryanhcode/offroad/config/server/OffroadServer;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "isLoaded", "(Lnet/createmod/catnip/config/ConfigBase;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientLoaded", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/fabric/service/FabricOffroadConfig", "client", "Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "isLoaded", "(Lnet/createmod/catnip/config/ConfigBase;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricOffroadConfig;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
