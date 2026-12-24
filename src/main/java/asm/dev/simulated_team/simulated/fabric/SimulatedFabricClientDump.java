package asm.dev.simulated_team.simulated.fabric;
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
public class SimulatedFabricClientDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", null, "java/lang/Object", new String[] { "net/fabricmc/api/ClientModInitializer" });

classWriter.visitSource("SimulatedFabricClient.java", null);

classWriter.visitInnerClass("net/createmod/catnip/render/SuperByteBufferCache$Compartment", "net/createmod/catnip/render/SuperByteBufferCache", "Compartment", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$EndTick", "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents", "EndTick", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry$DynamicItemRenderer", "net/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry", "DynamicItemRenderer", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler", "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer", "RenderHandler", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$SpringHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "SpringHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$PhysicsStaffMouseHandler", "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler", "PhysicsStaffMouseHandler", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$HandleHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "HandleHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "PhysicsAssemblerHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "SteeringWheelHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler", "dev/simulated_team/simulated/index/SimClickInteractions", "ThrottleLeverHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$StartTick", "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents", "StartTick", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/InteractEvents$Use", "falleneden/aero/compat/event/client/InteractEvents", "Use", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler", "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "InboundHandler", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$RenderFog", "falleneden/aero/compat/event/client/FogEvents", "RenderFog", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$SetColor", "falleneden/aero/compat/event/client/FogEvents", "SetColor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$ColorData", "falleneden/aero/compat/event/client/FogEvents", "ColorData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$FogData", "falleneden/aero/compat/event/client/FogEvents", "FogData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData", "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler", "ClientBlockBreakingData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "InboundProgress", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_9080$class_9081", "net/minecraft/class_9080", "class_9081", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context", "net/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin", "Context", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_758$class_4596", "net/minecraft/class_758", "class_4596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_1792$class_9635", "net/minecraft/class_1792", "class_9635", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HONEY_GLUE_MANAGER", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "noticeShown", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "partialModelsBaked", "Z", null, null);
fieldVisitor.visitEnd();
}
part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
part15(classWriter);
part16(classWriter);
part17(classWriter);
part18(classWriter);
part19(classWriter);
part20(classWriter);
part21(classWriter);
part22(classWriter);
part23(classWriter);
part24(classWriter);
part25(classWriter);
part26(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/SimulatedFabricClient;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onInitializeClient", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimConfigService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimConfigService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimConfigService", "client", "()Ldev/simulated_team/simulated/config/client/SimClient;", true);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(90, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/AeroConfig", "INSTANCE", "Ldev/eriksonn/aeronautics/config/AeroConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/config/AeroConfig", "getClientConfig", "()Ldev/eriksonn/aeronautics/config/client/AeroClient;", true);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(91, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/config/OffroadConfig", "INSTANCE", "Ldev/ryanhcode/offroad/config/OffroadConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/config/OffroadConfig", "getClientConfig", "()Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;", true);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(93, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/SimulatedClient", "init", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(94, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/AeronauticsClient", "init", "()V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(95, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/OffroadClient", "init", "()V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(97, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricParticles", "registerProviders", "()V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(98, label7);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "net/fabricmc/fabric/api/client/keybinding/v1/KeyBindingHelper", "registerKeyBinding", "(Lnet/minecraft/class_304;)Lnet/minecraft/class_304;", false), Type.getType("(Lnet/minecraft/class_304;)V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimKeys", "registerTo", "(Ljava/util/function/Consumer;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(99, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerReloadListeners", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(100, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerRenderers", "()V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(101, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerClickInteractions", "()V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(102, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerClientEvents", "()V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(103, label12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerOffroadMultiMining", "()V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(104, label13);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerLevititeBlendFog", "()V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(105, label14);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "registerAssetNotice", "()V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(106, label15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "selfCheckFlywheelSlice", "()V", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(107, label16);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap", "INSTANCE", "Lnet/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_23579", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap", "putBlock", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_1921;)V", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap", "INSTANCE", "Lnet/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_23579", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap", "putBlock", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_1921;)V", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap", "INSTANCE", "Lnet/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_23579", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/blockrenderlayer/v1/BlockRenderLayerMap", "putBlock", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_1921;)V", true);
methodVisitor.visitInsn(RETURN);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/SimulatedFabricClient;", null, label0, label17, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerReloadListeners", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(111, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(112, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimpleResourceManagerRegistry", "LISTENERS", "Ljava/util/List;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.INTEGER, "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3302");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(113, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3264", "field_14188", "Lnet/minecraft/class_3264;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/resource/ResourceManagerHelper", "get", "(Lnet/minecraft/class_3264;)Lnet/fabricmc/fabric/api/resource/ResourceManagerHelper;", true);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricResourceManagerListener");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitIincInsn(0, 1);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(I)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"client_resource_manager_\u0001"});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(114, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricResourceManagerListener", "<init>", "(Lnet/minecraft/class_3302;Lnet/minecraft/class_2960;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(113, label6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/resource/ResourceManagerHelper", "registerReloadListener", "(Lnet/fabricmc/fabric/api/resource/IdentifiableResourceReloadListener;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(115, label7);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(116, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("listener", "Lnet/minecraft/class_3302;", null, label4, label7, 2);
methodVisitor.visitLocalVariable("index", "I", null, label1, label8, 0);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerRenderers", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(123, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/render/SuperByteBufferCache", "getInstance", "()Lnet/createmod/catnip/render/SuperByteBufferCache;", false);
methodVisitor.visitVarInsn(ASTORE, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(124, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/render/CachedBuffers", "GENERIC_BLOCK", "Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/render/SuperByteBufferCache", "registerCompartment", "(Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(125, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/render/CachedBuffers", "PARTIAL", "Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/render/SuperByteBufferCache", "registerCompartment", "(Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(126, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/render/CachedBuffers", "DIRECTIONAL_PARTIAL", "Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/render/SuperByteBufferCache", "registerCompartment", "(Lnet/createmod/catnip/render/SuperByteBufferCache$Compartment;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(131, label4);
methodVisitor.visitInvokeDynamicInsn("onInitializeModelLoader", "()Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerRenderers$0", "(Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context;)V", false), Type.getType("(Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context;)V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin", "register", "(Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(137, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents", "END_CLIENT_TICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onEndTick", "()Lnet/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$EndTick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerRenderers$1", "(Lnet/minecraft/class_310;)V", false), Type.getType("(Lnet/minecraft/class_310;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(151, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "PHYSICS_STAFF", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/item/render/CustomRenderedItems", "register", "(Lnet/minecraft/class_1792;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(152, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry", "INSTANCE", "Lnet/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "PHYSICS_STAFF", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffItemRenderer");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffItemRenderer", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry", "register", "(Lnet/minecraft/class_1935;Lnet/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry$DynamicItemRenderer;)V", true);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(153, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "PLUNGER_LAUNCHER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/item/render/CustomRenderedItems", "register", "(Lnet/minecraft/class_1792;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(154, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry", "INSTANCE", "Lnet/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "PLUNGER_LAUNCHER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry", "register", "(Lnet/minecraft/class_1935;Lnet/fabricmc/fabric/api/client/rendering/v1/BuiltinItemRendererRegistry$DynamicItemRenderer;)V", true);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(155, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/SimulatedClient", "PLUNGER_LAUNCHER_RENDER_HANDLER", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "falleneden$registerPlunger", "(Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(156, label11);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("buffers", "Lnet/createmod/catnip/render/SuperByteBufferCache;", null, label1, label12, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerClickInteractions", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(163, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/items/spring/SpringItemHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/items/spring/SpringItemHandler", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/items/spring/SpringItemHandler");
methodVisitor.visitVarInsn(ASTORE, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(164, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "SPRING_INTERACTION", "Ldev/simulated_team/simulated/index/SimClickInteractions$SpringHandler;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("test", "(Ldev/simulated_team/simulated/content/items/spring/SpringItemHandler;)Ljava/util/function/Predicate;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Z"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/items/spring/SpringItemHandler", "tryStartPlacement", "(Lnet/minecraft/class_1838;)Z", false), Type.getType("(Lnet/minecraft/class_1838;)Z")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimClickInteractions$SpringHandler", "setClientHandler", "(Ljava/util/function/Predicate;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(165, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ZiplineClientManager");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/rope/strand/client/ZiplineClientManager", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(166, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "HONEY_GLUE_MANAGER", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(167, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$PhysicsStaffMouseHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler$PhysicsStaffMouseHandler", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(169, label5);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/handle/ClientHandleHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/handle/ClientHandleHandler", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/handle/ClientHandleHandler");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(170, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "HANDLE_HANDLER", "Ldev/simulated_team/simulated/index/SimClickInteractions$HandleHandler;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimClickInteractions$HandleHandler", "setClientHandler", "(Ldev/simulated_team/simulated/util/hold_interaction/ClientHoldStarter;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(171, label7);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "updatePlayerList", "(Ljava/util/Collection;)V", false), Type.getType("(Ljava/util/Collection;)V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/ClientPlayerHandleBridge", "setHandler", "(Ljava/util/function/Consumer;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(173, label8);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerGUIHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerGUIHandler", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerGUIHandler");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(174, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "PHYSICS_ASSEMBLER_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("start", "(Ldev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerGUIHandler;)Ldev/simulated_team/simulated/util/hold_interaction/ClientHoldStarter;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerGUIHandler", "startHold", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;)V", false), Type.getType("(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimClickInteractions$PhysicsAssemblerHandler", "setClientStarter", "(Ldev/simulated_team/simulated/util/hold_interaction/ClientHoldStarter;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(176, label10);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelHandler", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelHandler");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(177, label11);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "STEERING_WHEEL_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimClickInteractions$SteeringWheelHandler", "setClientHandler", "(Ldev/simulated_team/simulated/util/hold_interaction/ClientHoldStarter;)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(179, label12);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/throttle_lever/ThrottleLeverHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/throttle_lever/ThrottleLeverHandler", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "register", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/throttle_lever/ThrottleLeverHandler");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(180, label13);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimClickInteractions", "THROTTLE_LEVER_MANAGER", "Ldev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimClickInteractions$ThrottleLeverHandler", "setClientHandler", "(Ldev/simulated_team/simulated/util/hold_interaction/ClientHoldStarter;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(181, label14);
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("springItemHandler", "Ldev/simulated_team/simulated/content/items/spring/SpringItemHandler;", null, label1, label15, 0);
methodVisitor.visitLocalVariable("handleHandler", "Ldev/simulated_team/simulated/content/blocks/handle/ClientHandleHandler;", null, label6, label15, 1);
methodVisitor.visitLocalVariable("physicsAssembler", "Ldev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerGUIHandler;", null, label9, label15, 2);
methodVisitor.visitLocalVariable("steeringWheelHandler", "Ldev/simulated_team/simulated/content/blocks/steering_wheel/SteeringWheelHandler;", null, label11, label15, 3);
methodVisitor.visitLocalVariable("throttleLeverHandler", "Ldev/simulated_team/simulated/content/blocks/throttle_lever/ThrottleLeverHandler;", null, label13, label15, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerClientEvents", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(185, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents", "START_CLIENT_TICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onStartTick", "()Lnet/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$StartTick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$2", "(Lnet/minecraft/class_310;)V", false), Type.getType("(Lnet/minecraft/class_310;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(189, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents", "END_CLIENT_TICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onEndTick", "()Lnet/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$EndTick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$3", "(Lnet/minecraft/class_310;)V", false), Type.getType("(Lnet/minecraft/class_310;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(199, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/rendering/v1/HudRenderCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onHudRender", "()Lnet/fabricmc/fabric/api/client/rendering/v1/HudRenderCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$4", "(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V", false), Type.getType("(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(205, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/KeyInputCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onKeyInput", "()Lfalleneden/aero/compat/event/client/KeyInputCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(IIII)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "onAfterKeyPress", "(IIII)V", false), Type.getType("(IIII)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(209, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/InteractEvents", "USE", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onUse", "()Lfalleneden/aero/compat/event/client/InteractEvents$Use;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$5", "(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", false), Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(213, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/player/UseBlockCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("interact", "()Lnet/fabricmc/fabric/api/event/player/UseBlockCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$6", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;", false), Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(232, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/player/UseItemCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("interact", "()Lnet/fabricmc/fabric/api/event/player/UseItemCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1271;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$7", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1271;", false), Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1271;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(241, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/item/v1/ItemTooltipCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("getTooltip", "()Lnet/fabricmc/fabric/api/client/item/v1/ItemTooltipCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1799;Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1836;Ljava/util/List;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerClientEvents$8", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1836;Ljava/util/List;)V", false), Type.getType("(Lnet/minecraft/class_1799;Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1836;Ljava/util/List;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(243, label8);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerOffroadMultiMining", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(247, label0);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1937;Ljava/util/Map;I)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerOffroadMultiMining$10", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", false), Type.getType("(Lnet/minecraft/class_1937;Ljava/util/Map;I)V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "setInboundHandler", "(Ldev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(259, label1);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler", "tick", "(Lnet/minecraft/class_1937;)V", false), Type.getType("(Lnet/minecraft/class_1937;)V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "setTicker", "(Ljava/util/function/Consumer;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(260, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerLevititeBlendFog", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(267, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/FogEvents", "RENDER_FOG", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onFogRender", "()Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerLevititeBlendFog$11", "(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", false), Type.getType("(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(277, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/FogEvents", "SET_COLOR", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("setColor", "()Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerLevititeBlendFog$12", "(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V", false), Type.getType("(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(284, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "isCameraInLevititeBlend", "(Lnet/minecraft/class_4184;)Z", null, null);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(287, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1687", "Lnet/minecraft/class_638;");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(288, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(289, label3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(291, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1937"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4184", "method_19328", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(292, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8316", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_3610;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(293, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid", "TAG", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3610", "method_15767", "(Lnet/minecraft/class_6862;)Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4184", "method_19326", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10264", "()I", false);
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3610", "method_15763", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)F", false);
methodVisitor.visitInsn(FADD);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCMPG);
methodVisitor.visitJumpInsn(IFGE, label6);
methodVisitor.visitInsn(ICONST_1);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_2338", "net/minecraft/class_3610"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label8, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label4, label8, 2);
methodVisitor.visitLocalVariable("fluidState", "Lnet/minecraft/class_3610;", null, label5, label8, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerAssetNotice", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(298, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents", "END_CLIENT_TICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onEndTick", "()Lnet/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$EndTick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerAssetNotice$13", "(Lnet/minecraft/class_310;)V", false), Type.getType("(Lnet/minecraft/class_310;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(307, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "selfCheckFlywheelSlice", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "java/lang/Throwable");
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(315, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_4587");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_4587", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/transform/TransformStack", "of", "(Lnet/minecraft/class_4587;)Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", true);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "translate", "(FFF)Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateYDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(316, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/util/ShadersModHelper", "isShaderPackInUse", "()Z", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(319, label1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(317, label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/Throwable"});
methodVisitor.visitVarInsn(ASTORE, 0);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(318, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/Simulated", "LOGGER", "Lorg/slf4j/Logger;");
methodVisitor.visitLdcInsn("Ponder Flywheel compatibility self-check failed");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/slf4j/Logger", "error", "(Ljava/lang/String;Ljava/lang/Throwable;)V", true);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(320, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLocalVariable("t", "Ljava/lang/Throwable;", null, label5, label4, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerAssetNotice$13", "(Lnet/minecraft/class_310;)V", null, null);
methodVisitor.visitParameter("client", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(299, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "noticeShown", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/asset/AeroAssetPackFinder", "hasAssets", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(300, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(302, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1755", "Lnet/minecraft/class_437;");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_442");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_442");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_18506", "()Lnet/minecraft/class_4071;", false);
methodVisitor.visitJumpInsn(IFNONNULL, label4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(303, label6);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "noticeShown", "Z");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(304, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/asset/AeroAssetRedirectScreen");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/asset/AeroAssetRedirectScreen", "<init>", "(Lnet/minecraft/class_437;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_1507", "(Lnet/minecraft/class_437;)V", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(306, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("patt0$temp", "Lnet/minecraft/class_437;", null, label3, label5, 2);
methodVisitor.visitLocalVariable("title", "Lnet/minecraft/class_442;", null, label5, label4, 1);
methodVisitor.visitLocalVariable("client", "Lnet/minecraft/class_310;", null, label0, label8, 0);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerLevititeBlendFog$12", "(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V", null, null);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(278, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "getCamera", "()Lnet/minecraft/class_4184;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "isCameraInLevititeBlend", "(Lnet/minecraft/class_4184;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(279, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.0627451"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "setRed", "(F)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(280, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.24313726"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "setGreen", "(F)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(281, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.26666668"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "setBlue", "(F)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(283, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("data", "Lfalleneden/aero/compat/event/client/FogEvents$ColorData;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label5, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerLevititeBlendFog$11", "(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", null, null);
methodVisitor.visitParameter("mode", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitParameter("renderDistance", 0);
methodVisitor.visitParameter("nearDistance", 0);
methodVisitor.visitParameter("farDistance", 0);
methodVisitor.visitParameter("shape", 0);
methodVisitor.visitParameter("fogData", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(268, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "isCameraInLevititeBlend", "(Lnet/minecraft/class_4184;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(269, label2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(271, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitLdcInsn(Float.valueOf("0.03125"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/infrastructure/config/AllConfigs", "client", "()Lcom/simibubi/create/infrastructure/config/CClient;", false);
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/infrastructure/config/CClient", "chocolateTransparencyMultiplier", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigFloat", "getF", "()F", false);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitVarInsn(FSTORE, 9);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(272, label3);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_6854", "field_36351", "Lnet/minecraft/class_6854;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "setFogShape", "(Lnet/minecraft/class_6854;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(273, label4);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitLdcInsn(Float.valueOf("-8.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "setNearPlaneDistance", "(F)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(274, label5);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitLdcInsn(Float.valueOf("96.0"));
methodVisitor.visitVarInsn(FLOAD, 9);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "setFarPlaneDistance", "(F)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(275, label6);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("mode", "Lnet/minecraft/class_758$class_4596;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_5636;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label7, 3);
methodVisitor.visitLocalVariable("renderDistance", "F", null, label0, label7, 4);
methodVisitor.visitLocalVariable("nearDistance", "F", null, label0, label7, 5);
methodVisitor.visitLocalVariable("farDistance", "F", null, label0, label7, 6);
methodVisitor.visitLocalVariable("shape", "Lnet/minecraft/class_6854;", null, label0, label7, 7);
methodVisitor.visitLocalVariable("fogData", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label7, 8);
methodVisitor.visitLocalVariable("modifier", "F", null, label3, label7, 9);
methodVisitor.visitMaxs(3, 10);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerOffroadMultiMining$10", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("breakingID", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(248, label0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(249, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/util/Map;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "lambda$registerOffroadMultiMining$9", "(Ljava/util/Map;Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;)V", false), Type.getType("(Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "forEach", "(Ljava/util/function/BiConsumer;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(257, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler", "handleInboundClientUpdate", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(258, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("data", "Ljava/util/Map;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("breakingID", "I", null, label0, label4, 2);
methodVisitor.visitLocalVariable("converted", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData;>;", label1, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerOffroadMultiMining$9", "(Ljava/util/Map;Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;)V", null, null);
methodVisitor.visitParameter("converted", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("progress", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(250, label0);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(251, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "()Z", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData", "invalid", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(252, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "invalid", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNE, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(253, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "destroyProgress", "()B", false);
methodVisitor.visitInsn(I2F);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData", "destroyProgress", "F");
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(255, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(256, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("converted", "Ljava/util/Map;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("progress", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("target", "Ldev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData;", null, label1, label6, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$8", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_1836;Ljava/util/List;)V", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitParameter("flag", 0);
methodVisitor.visitParameter("lines", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(242, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1724", "Lnet/minecraft/class_746;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "appendTooltip", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1836;Lnet/minecraft/class_1657;Ljava/util/List;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1792$class_9635;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("flag", "Lnet/minecraft/class_1836;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("lines", "Ljava/util/List;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$7", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1271;", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(233, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(234, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_7340", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(235, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "useItemOnAirEvent", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_1799;Lnet/minecraft/class_1268;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(237, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1799"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1271", "method_22430", "(Ljava/lang/Object;)Lnet/minecraft/class_1271;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label1, label4, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$6", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitParameter("hitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(214, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(215, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(217, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_7340", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(218, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17777", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "onRightClickBlock", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_2338;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(219, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(220, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(223, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(224, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31574", "(Lnet/minecraft/class_1792;)Z", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(225, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "HONEY_GLUE_MANAGER", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17777", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler", "selectPos", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1799;)Z", false);
methodVisitor.visitInsn(POP);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(226, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5812", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(228, label8);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1799"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("result", "Lnet/minecraft/class_1269;", null, label5, label3, 4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label11, 2);
methodVisitor.visitLocalVariable("hitResult", "Lnet/minecraft/class_3965;", null, label0, label11, 3);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label7, label11, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$5", "(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("minecraft", 0);
methodVisitor.visitParameter("hitResult", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(210, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "useItemMappingTriggered", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5814", "Lnet/minecraft/class_1269;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_1269"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("minecraft", "Lnet/minecraft/class_310;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("hitResult", "Lnet/minecraft/class_239;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label3, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$4", "(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("deltaTracker", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(200, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterItemBindHandler", "OVERLAY", "Lnet/minecraft/class_9080$class_9081;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_9080$class_9081", "render", "(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(201, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_9779", "method_60637", "(Z)F", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "renderOverlays", "(Lnet/minecraft/class_332;F)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(202, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("deltaTracker", "Lnet/minecraft/class_9779;", null, label0, label3, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$3", "(Lnet/minecraft/class_310;)V", null, null);
methodVisitor.visitParameter("client", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(190, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "postClientTick", "(Lnet/minecraft/class_310;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(191, label1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/events/AeronauticsClientEvents", "clientLevelTick", "(Z)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(193, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1687", "Lnet/minecraft/class_638;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(194, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1687", "Lnet/minecraft/class_638;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "tickLevelEvent", "(Lnet/minecraft/class_1937;)V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(196, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("client", "Lnet/minecraft/class_310;", null, label0, label5, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerClientEvents$2", "(Lnet/minecraft/class_310;)V", null, null);
methodVisitor.visitParameter("client", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(186, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonClientEvents", "preClientTick", "(Lnet/minecraft/class_310;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(187, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/events/AeronauticsClientEvents", "clientLevelTick", "(Z)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(188, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("client", "Lnet/minecraft/class_310;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerRenderers$1", "(Lnet/minecraft/class_310;)V", null, null);
methodVisitor.visitParameter("client", 0);
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "java/lang/Throwable");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(138, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "partialModelsBaked", "Z");
methodVisitor.visitJumpInsn(IFEQ, label0);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(139, label4);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(142, label0);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_1554", "()Lnet/minecraft/class_1092;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModelEventHandler", "onBakingCompleted", "(Lnet/minecraft/class_1092;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(143, label5);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "partialModelsBaked", "Z");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(146, label1);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(144, label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/Throwable"});
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(147, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("client", "Lnet/minecraft/class_310;", null, label3, label7, 0);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
}

private static void part24(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerRenderers$0", "(Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "init", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(133, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "init", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(134, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadPartialModels", "init", "()V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(135, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModelEventHandler", "onRegisterAdditional", "()[Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context", "addModels", "([Lnet/minecraft/class_2960;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(136, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("context", "Lnet/fabricmc/fabric/api/client/model/loading/v1/ModelLoadingPlugin$Context;", null, label0, label5, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabricClient", "HONEY_GLUE_MANAGER", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueClientHandler;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
}

private static void part26(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "falleneden$registerPlunger", "(Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler;)V", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/event/bus/CreateEventBus", "BUS", "Lcom/simibubi/create/foundation/event/bus/EventBus;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItemRenderer$RenderHandler", "registerListeners", "(Lcom/simibubi/create/foundation/event/bus/IEventBus;)V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}
}
