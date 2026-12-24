package asm.dev.eriksonn.aeronautics;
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
public class AeronauticsClientDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/AeronauticsClient", null, "java/lang/Object", null);

classWriter.visitSource("AeronauticsClient.java", null);

classWriter.visitInnerClass("foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "foundry/veil/api/event/VeilRenderLevelStageEvent", "Stage", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "foundry/veil/api/event/VeilRegisterFixedBuffersEvent", "Registry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("foundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry", "foundry/veil/api/event/VeilRegisterBlockLayersEvent", "Registry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_4597$class_4598", "net/minecraft/class_4597", "class_4598", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/AeronauticsClient;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/ponder/foundation/PonderIndex", "addPlugin", "(Lnet/createmod/ponder/api/registration/PonderPlugin;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroClientRegistries", "init", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(18, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "init", "()V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(19, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "init", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(20, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroClickInteractions", "init", "()V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(21, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/AeronauticsClient", "registerEvents", "()V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(22, label6);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerEvents", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRenderLevelStage", "()Lfoundry/veil/api/event/VeilRenderLevelStageEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/AeronauticsClient", "lambda$registerEvents$0", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V", false), Type.getType("(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V")});
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilRenderLevelStage", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(31, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRegisterBlockLayers", "()Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/AeronauticsClient", "lambda$registerEvents$1", "(Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry;)V", false), Type.getType("(Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilRegisterBlockLayers", "(Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(35, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRegisterFixedBuffers", "()Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/AeronauticsClient", "lambda$registerEvents$2", "(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V", false), Type.getType("(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilRegisterFixedBuffers", "(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(39, label4);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerEvents$2", "(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V", null, null);
methodVisitor.visitParameter("registry", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "AFTER_BLOCK_ENTITIES", "Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "levitite", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "registerFixedBuffer", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_1921;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "AFTER_WEATHER", "Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "levititeGhosts", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "registerFixedBuffer", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_1921;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(38, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("registry", "Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;", null, label0, label3, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerEvents$1", "(Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry;)V", null, null);
methodVisitor.visitParameter("registry", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "levitite", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry", "registerBlockLayer", "(Lnet/minecraft/class_1921;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(33, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "levititeGhosts", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry", "registerBlockLayer", "(Lnet/minecraft/class_1921;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(34, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("registry", "Lfoundry/veil/api/event/VeilRegisterBlockLayersEvent$Registry;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerEvents$0", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V", null, null);
methodVisitor.visitParameter("stage", 0);
methodVisitor.visitParameter("levelRenderer", 0);
methodVisitor.visitParameter("bufferSource", 0);
methodVisitor.visitParameter("matrixStack", 0);
methodVisitor.visitParameter("frustumMatrix", 0);
methodVisitor.visitParameter("projectionMatrix", 0);
methodVisitor.visitParameter("renderTick", 0);
methodVisitor.visitParameter("deltaTracker", 0);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("frustum", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/effect/ClientBalloonEffectRenderer", "onRenderLevelStage", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("stage", "Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("levelRenderer", "Lnet/minecraft/class_761;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("bufferSource", "Lnet/minecraft/class_4597$class_4598;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("matrixStack", "Lfoundry/veil/api/client/render/MatrixStack;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("frustumMatrix", "Lorg/joml/Matrix4fc;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("projectionMatrix", "Lorg/joml/Matrix4fc;", null, label0, label1, 5);
methodVisitor.visitLocalVariable("renderTick", "I", null, label0, label1, 6);
methodVisitor.visitLocalVariable("deltaTracker", "Lnet/minecraft/class_9779;", null, label0, label1, 7);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label1, 8);
methodVisitor.visitLocalVariable("frustum", "Lnet/minecraft/class_4604;", null, label0, label1, 9);
methodVisitor.visitMaxs(4, 10);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
