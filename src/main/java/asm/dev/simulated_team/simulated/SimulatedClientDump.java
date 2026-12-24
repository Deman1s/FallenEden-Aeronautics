package asm.dev.simulated_team.simulated;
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
public class SimulatedClientDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/SimulatedClient", null, "java/lang/Object", null);

classWriter.visitSource("SimulatedClient.java", null);

classWriter.visitInnerClass("net/createmod/catnip/render/SuperByteBufferCache$Compartment", "net/createmod/catnip/render/SuperByteBufferCache", "Compartment", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "foundry/veil/api/event/VeilRenderLevelStageEvent", "Stage", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "foundry/veil/api/event/VeilRegisterFixedBuffersEvent", "Registry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("foundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry", "foundry/veil/api/event/VeilAddShaderPreProcessorsEvent", "Registry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler", "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer", "RenderHandler", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4597$class_4598", "net/minecraft/class_4597", "class_4598", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_CLIENT_HANDLER", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "PLUNGER_LAUNCHER_RENDER_HANDLER", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MERGING_GLUE_ITEM_HANDLER", "Ldev/simulated_team/simulated/content/items/merging_glue/MergingGlueItemHandler;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/SimulatedClient;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "init", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimResourceManagers", "init", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(29, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/ponder/SimPonderPlugin");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/ponder/SimPonderPlugin", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/ponder/foundation/PonderIndex", "addPlugin", "(Lnet/createmod/ponder/api/registration/PonderPlugin;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRenderLevelStage", "()Lfoundry/veil/api/event/VeilRenderLevelStageEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/end_sea/EndSeaShadowRenderer", "renderShadowMap", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V", false), Type.getType("(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilRenderLevelStage", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRegisterShaderPreProcessors", "()Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_5912;Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/SimulatedClient", "lambda$init$0", "(Lnet/minecraft/class_5912;Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry;)V", false), Type.getType("(Lnet/minecraft/class_5912;Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilAddShaderProcessors", "(Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(32, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRegisterFixedBuffers", "()Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/SimulatedClient", "lambda$init$1", "(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V", false), Type.getType("(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilRegisterFixedBuffers", "(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent;)V", true);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(37, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/platform/VeilEventPlatform", "INSTANCE", "Lfoundry/veil/platform/VeilEventPlatform;");
methodVisitor.visitInvokeDynamicInsn("onRenderLevelStage", "()Lfoundry/veil/api/event/VeilRenderLevelStageEvent;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "onRenderLevelStage", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V", false), Type.getType("(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_761;Lnet/minecraft/class_4597$class_4598;Lfoundry/veil/api/client/render/MatrixStack;Lorg/joml/Matrix4fc;Lorg/joml/Matrix4fc;ILnet/minecraft/class_9779;Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/VeilEventPlatform", "onVeilRenderLevelStage", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(38, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/render/SuperByteBufferCache", "getInstance", "()Lnet/createmod/catnip/render/SuperByteBufferCache;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelRenderer", "STEERING_WHEEL", "Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/render/SuperByteBufferCache", "registerCompartment", "(Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(39, label8);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$init$1", "(Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;)V", null, null);
methodVisitor.visitParameter("registry", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "AFTER_PARTICLES", "Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "laser", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "registerFixedBuffer", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_1921;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "AFTER_TRANSLUCENT_BLOCKS", "Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "lens", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "registerFixedBuffer", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_1921;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "foundry/veil/api/event/VeilRenderLevelStageEvent$Stage", "AFTER_LEVEL", "Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "staffOverlay", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry", "registerFixedBuffer", "(Lfoundry/veil/api/event/VeilRenderLevelStageEvent$Stage;Lnet/minecraft/class_1921;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("registry", "Lfoundry/veil/api/event/VeilRegisterFixedBuffersEvent$Registry;", null, label0, label4, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$init$0", "(Lnet/minecraft/class_5912;Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry;)V", null, null);
methodVisitor.visitParameter("provider", 0);
methodVisitor.visitParameter("registry", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/end_sea/EndSeaFadeTransformer");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/end_sea/EndSeaFadeTransformer", "<init>", "()V", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry", "addPreprocessor", "(Lfoundry/veil/api/client/render/shader/processor/ShaderPreProcessor;Z)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_5912;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("registry", "Lfoundry/veil/api/event/VeilAddShaderPreProcessorsEvent$Registry;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/SimulatedClient", "PHYSICS_STAFF_CLIENT_HANDLER", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/SimulatedClient", "PLUNGER_LAUNCHER_RENDER_HANDLER", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/items/merging_glue/MergingGlueItemHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/items/merging_glue/MergingGlueItemHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/SimulatedClient", "MERGING_GLUE_ITEM_HANDLER", "Ldev/simulated_team/simulated/content/items/merging_glue/MergingGlueItemHandler;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
