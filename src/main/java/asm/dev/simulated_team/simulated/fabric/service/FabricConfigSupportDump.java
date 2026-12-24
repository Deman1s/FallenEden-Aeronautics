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
public class FabricConfigSupportDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", null, "java/lang/Object", null);

classWriter.visitSource("FabricConfigSupport.java", null);

classWriter.visitInnerClass("net/neoforged/neoforge/common/ModConfigSpec$Builder", "net/neoforged/neoforge/common/ModConfigSpec", "Builder", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents$Loading", "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents", "Loading", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents$Reloading", "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents", "Reloading", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HOST_MOD_ID", "Ljava/lang/String;", null, "aeronautics");
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricConfigSupport;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "build", "(Ljava/util/function/Supplier;)Lnet/createmod/catnip/config/ConfigBase;", "<T:Lnet/createmod/catnip/config/ConfigBase;>(Ljava/util/function/Supplier<TT;>;)TT;", null);
methodVisitor.visitParameter("factory", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitTypeInsn(NEW, "net/neoforged/neoforge/common/ModConfigSpec$Builder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ljava/util/function/Supplier;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "lambda$build$0", "(Ljava/util/function/Supplier;Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)Lnet/createmod/catnip/config/ConfigBase;", false), Type.getType("(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)Lnet/createmod/catnip/config/ConfigBase;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec$Builder", "configure", "(Ljava/util/function/Function;)Lorg/apache/commons/lang3/tuple/Pair;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/apache/commons/lang3/tuple/Pair", "getLeft", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/config/ConfigBase");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(39, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/apache/commons/lang3/tuple/Pair", "getRight", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/neoforged/neoforge/common/ModConfigSpec");
methodVisitor.visitFieldInsn(PUTFIELD, "net/createmod/catnip/config/ConfigBase", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(40, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("factory", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("pair", "Lorg/apache/commons/lang3/tuple/Pair;", "Lorg/apache/commons/lang3/tuple/Pair<TT;Lnet/neoforged/neoforge/common/ModConfigSpec;>;", label1, label4, 1);
methodVisitor.visitLocalVariable("config", "Lnet/createmod/catnip/config/ConfigBase;", "TT;", label2, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "listen", "(Ljava/lang/String;Lnet/createmod/catnip/config/ConfigBase;)V", null, null);
methodVisitor.visitParameter("modId", 0);
methodVisitor.visitParameter("config", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents", "loading", "(Ljava/lang/String;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("onModConfigLoading", "(Lnet/createmod/catnip/config/ConfigBase;)Lfuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents$Loading;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/neoforged/fml/config/ModConfig;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "lambda$listen$1", "(Lnet/createmod/catnip/config/ConfigBase;Lnet/neoforged/fml/config/ModConfig;)V", false), Type.getType("(Lnet/neoforged/fml/config/ModConfig;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(54, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "fuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents", "reloading", "(Ljava/lang/String;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("onModConfigReloading", "(Lnet/createmod/catnip/config/ConfigBase;)Lfuzs/forgeconfigapiport/fabric/api/neoforge/v4/NeoForgeModConfigEvents$Reloading;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/neoforged/fml/config/ModConfig;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricConfigSupport", "lambda$listen$2", "(Lnet/createmod/catnip/config/ConfigBase;Lnet/neoforged/fml/config/ModConfig;)V", false), Type.getType("(Lnet/neoforged/fml/config/ModConfig;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(59, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("modId", "Ljava/lang/String;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("config", "Lnet/createmod/catnip/config/ConfigBase;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "isLoaded", "(Lnet/createmod/catnip/config/ConfigBase;)Z", null, null);
methodVisitor.visitParameter("config", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/createmod/catnip/config/ConfigBase", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/createmod/catnip/config/ConfigBase", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/neoforge/common/ModConfigSpec", "isLoaded", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("config", "Lnet/createmod/catnip/config/ConfigBase;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$listen$2", "(Lnet/createmod/catnip/config/ConfigBase;Lnet/neoforged/fml/config/ModConfig;)V", null, null);
methodVisitor.visitParameter("config", 0);
methodVisitor.visitParameter("modConfig", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/fml/config/ModConfig", "getSpec", "()Lnet/neoforged/fml/config/IConfigSpec;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/createmod/catnip/config/ConfigBase", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(56, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase", "onReload", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("config", "Lnet/createmod/catnip/config/ConfigBase;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("modConfig", "Lnet/neoforged/fml/config/ModConfig;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$listen$1", "(Lnet/createmod/catnip/config/ConfigBase;Lnet/neoforged/fml/config/ModConfig;)V", null, null);
methodVisitor.visitParameter("config", 0);
methodVisitor.visitParameter("modConfig", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/neoforged/fml/config/ModConfig", "getSpec", "()Lnet/neoforged/fml/config/IConfigSpec;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/createmod/catnip/config/ConfigBase", "specification", "Lnet/neoforged/neoforge/common/ModConfigSpec;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(51, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase", "onLoad", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("config", "Lnet/createmod/catnip/config/ConfigBase;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("modConfig", "Lnet/neoforged/fml/config/ModConfig;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$build$0", "(Ljava/util/function/Supplier;Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)Lnet/createmod/catnip/config/ConfigBase;", null, null);
methodVisitor.visitParameter("factory", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "java/lang/NullPointerException");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/config/ConfigBase");
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase", "registerAll", "(Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"java/util/function/Supplier", "net/neoforged/neoforge/common/ModConfigSpec$Builder", "net/createmod/catnip/config/ConfigBase"}, 1, new Object[] {"java/lang/NullPointerException"});
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(36, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("factory", "Ljava/util/function/Supplier;", null, label3, label5, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/neoforged/neoforge/common/ModConfigSpec$Builder;", null, label3, label5, 1);
methodVisitor.visitLocalVariable("config", "Lnet/createmod/catnip/config/ConfigBase;", "TT;", label0, label5, 2);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
