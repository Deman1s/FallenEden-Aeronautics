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
public class SimulatedFabricDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/SimulatedFabric", null, "java/lang/Object", new String[] { "net/fabricmc/api/ModInitializer" });

classWriter.visitSource("SimulatedFabric.java", null);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "dev/eriksonn/aeronautics/index/AeroTags", "ItemTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyCallback", "net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents", "ModifyCallback", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents$SyncDataPackContents", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents", "SyncDataPackContents", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents$EndTick", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents", "EndTick", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents$EndWorldTick", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents", "EndWorldTick", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents$ServerStopped", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents", "ServerStopped", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/networking/v1/ServerPlayConnectionEvents$Join", "net/fabricmc/fabric/api/networking/v1/ServerPlayConnectionEvents", "Join", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents$Load", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents", "Load", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents$Generate", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents", "Generate", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("foundry/veil/api/network/VeilPacketManager$PacketSink", "foundry/veil/api/network/VeilPacketManager", "PacketSink", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext", "net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents", "ModifyContext", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_1761$class_7913", "net/minecraft/class_1761", "class_7913", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2170$class_5364", "net/minecraft/class_2170", "class_5364", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAB", "Lnet/minecraft/class_1761;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/SimulatedFabric;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onInitialize", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7923", "field_44687", "Lnet/minecraft/class_2378;");
methodVisitor.visitLdcInsn("main_tab");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "TAB", "Lnet/minecraft/class_1761;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2378", "method_10230", "(Lnet/minecraft/class_2378;Lnet/minecraft/class_2960;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(61, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "init", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(62, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricSimStats", "register", "()V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(63, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "init", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(64, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "init", "()V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(65, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricParticles", "registerTypes", "()V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(69, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimArmInteractions", "init", "()V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(70, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroArmInteractionPoints", "init", "()V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(73, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/registry/FuelRegistry", "INSTANCE", "Lnet/fabricmc/fabric/api/registry/FuelRegistry;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "ENVELOPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitIntInsn(BIPUSH, 100);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/registry/FuelRegistry", "add", "(Lnet/minecraft/class_6862;Ljava/lang/Object;)V", true);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(75, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "registerCommonEvents", "()V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(76, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/SimulatedFabric;", null, label0, label11, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerCommonEvents", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/command/v2/CommandRegistrationCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("register", "()Lnet/fabricmc/fabric/api/command/v2/CommandRegistrationCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lcom/mojang/brigadier/CommandDispatcher;Lnet/minecraft/class_7157;Lnet/minecraft/class_2170$class_5364;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$1", "(Lcom/mojang/brigadier/CommandDispatcher;Lnet/minecraft/class_7157;Lnet/minecraft/class_2170$class_5364;)V", false), Type.getType("(Lcom/mojang/brigadier/CommandDispatcher;Lnet/minecraft/class_7157;Lnet/minecraft/class_2170$class_5364;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(84, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents", "MODIFY", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("modify", "()Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$2", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)V", false), Type.getType("(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(90, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3264", "field_14190", "Lnet/minecraft/class_3264;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/resource/ResourceManagerHelper", "get", "(Lnet/minecraft/class_3264;)Lnet/fabricmc/fabric/api/resource/ResourceManagerHelper;", true);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/fabric/service/FabricEndSeaReloadListener");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/fabric/service/FabricEndSeaReloadListener", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/resource/ResourceManagerHelper", "registerReloadListener", "(Lnet/fabricmc/fabric/api/resource/IdentifiableResourceReloadListener;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(91, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents", "SYNC_DATA_PACK_CONTENTS", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onSyncDataPackContents", "()Lnet/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents$SyncDataPackContents;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_3222;Z)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$4", "(Lnet/minecraft/class_3222;Z)V", false), Type.getType("(Lnet/minecraft/class_3222;Z)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(95, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/player/UseBlockCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("interact", "()Lnet/fabricmc/fabric/api/event/player/UseBlockCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$5", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;", false), Type.getType("(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(109, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents", "END_SERVER_TICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onEndTick", "()Lnet/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents$EndTick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/server/MinecraftServer;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$6", "(Lnet/minecraft/server/MinecraftServer;)V", false), Type.getType("(Lnet/minecraft/server/MinecraftServer;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(118, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents", "END_WORLD_TICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onEndTick", "()Lnet/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents$EndWorldTick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_3218;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "tickLevelEvent", "(Lnet/minecraft/class_1937;)V", false), Type.getType("(Lnet/minecraft/class_3218;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(120, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents", "SERVER_STOPPED", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onServerStopped", "()Lnet/fabricmc/fabric/api/event/lifecycle/v1/ServerLifecycleEvents$ServerStopped;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/server/MinecraftServer;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$7", "(Lnet/minecraft/server/MinecraftServer;)V", false), Type.getType("(Lnet/minecraft/server/MinecraftServer;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(124, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/networking/v1/ServerPlayConnectionEvents", "JOIN", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onPlayReady", "()Lnet/fabricmc/fabric/api/networking/v1/ServerPlayConnectionEvents$Join;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_3244;Lnet/fabricmc/fabric/api/networking/v1/PacketSender;Lnet/minecraft/server/MinecraftServer;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$8", "(Lnet/minecraft/class_3244;Lnet/fabricmc/fabric/api/networking/v1/PacketSender;Lnet/minecraft/server/MinecraftServer;)V", false), Type.getType("(Lnet/minecraft/class_3244;Lnet/fabricmc/fabric/api/networking/v1/PacketSender;Lnet/minecraft/server/MinecraftServer;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(128, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents", "CHUNK_LOAD", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onChunkLoad", "()Lnet/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents$Load;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$9", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V", false), Type.getType("(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(130, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "net/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents", "CHUNK_GENERATE", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInvokeDynamicInsn("onChunkGenerate", "()Lnet/fabricmc/fabric/api/event/lifecycle/v1/ServerChunkEvents$Generate;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$10", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V", false), Type.getType("(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "register", "(Ljava/lang/Object;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(132, label11);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$10", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("chunk", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(131, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "onChunkLoad", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2791;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("chunk", "Lnet/minecraft/class_2818;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$9", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2818;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("chunk", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(129, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "onChunkLoad", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2791;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("chunk", "Lnet/minecraft/class_2818;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$8", "(Lnet/minecraft/class_3244;Lnet/fabricmc/fabric/api/networking/v1/PacketSender;Lnet/minecraft/server/MinecraftServer;)V", null, null);
methodVisitor.visitParameter("handler", 0);
methodVisitor.visitParameter("sender", 0);
methodVisitor.visitParameter("server", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(125, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_3244", "field_14140", "Lnet/minecraft/class_3222;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "onPlayerLoggedIn", "(Lnet/minecraft/class_1657;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("handler", "Lnet/minecraft/class_3244;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("sender", "Lnet/fabricmc/fabric/api/networking/v1/PacketSender;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("server", "Lnet/minecraft/server/MinecraftServer;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$7", "(Lnet/minecraft/server/MinecraftServer;)V", null, null);
methodVisitor.visitParameter("server", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "onServerStopped", "(Lnet/minecraft/server/MinecraftServer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(122, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/events/AeronauticsCommonEvents", "onServerStopped", "(Lnet/minecraft/server/MinecraftServer;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(123, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("server", "Lnet/minecraft/server/MinecraftServer;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$6", "(Lnet/minecraft/server/MinecraftServer;)V", null, null);
methodVisitor.visitParameter("server", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/handle/ServerHandleHoldingHandler", "tick", "(Lnet/minecraft/server/MinecraftServer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(111, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/server/MinecraftServer", "method_3738", "()Ljava/lang/Iterable;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Iterable", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3218");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(112, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "onServerTickEnd", "(Lnet/minecraft/class_3218;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(113, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/events/AeronauticsCommonEvents", "onServerTickEnd", "(Lnet/minecraft/class_3218;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(114, label6);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(115, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label4, label6, 2);
methodVisitor.visitLocalVariable("server", "Lnet/minecraft/server/MinecraftServer;", null, label0, label7, 0);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$5", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1937;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitParameter("hitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(97, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17777", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "rightClickBlock", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1799;)Lnet/minecraft/class_1269;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(98, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(99, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_1799", "net/minecraft/class_1269"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31574", "(Lnet/minecraft/class_1792;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(104, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5812", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(106, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("hitResult", "Lnet/minecraft/class_3965;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label1, label7, 4);
methodVisitor.visitLocalVariable("result", "Lnet/minecraft/class_1269;", null, label2, label7, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$4", "(Lnet/minecraft/class_3222;Z)V", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("joined", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("sendPacket", "(Lnet/minecraft/class_3222;)Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2596;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$registerCommonEvents$3", "(Lnet/minecraft/class_3222;Lnet/minecraft/class_2596;)V", false), Type.getType("(Lnet/minecraft/class_2596;)V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/end_sea/EndSeaPhysicsData", "syncDataPacket", "(Lfoundry/veil/api/network/VeilPacketManager$PacketSink;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("joined", "Z", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$3", "(Lnet/minecraft/class_3222;Lnet/minecraft/class_2596;)V", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("packet", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_3222", "field_13987", "Lnet/minecraft/class_3244;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3244", "method_14364", "(Lnet/minecraft/class_2596;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("packet", "Lnet/minecraft/class_2596;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$2", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricDefaultComponents", "adapter", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)Ljava/util/function/BiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/events/SimulatedCommonEvents", "modifyDefaultComponents", "(Ljava/util/function/BiConsumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricDefaultComponents", "adapter", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)Ljava/util/function/BiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/events/OffroadCommonEvents", "modifyDefaultComponents", "(Ljava/util/function/BiConsumer;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(87, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("context", "Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$registerCommonEvents$1", "(Lcom/mojang/brigadier/CommandDispatcher;Lnet/minecraft/class_7157;Lnet/minecraft/class_2170$class_5364;)V", null, null);
methodVisitor.visitParameter("dispatcher", 0);
methodVisitor.visitParameter("registryAccess", 0);
methodVisitor.visitParameter("environment", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/command/SimCommand", "register", "(Lcom/mojang/brigadier/CommandDispatcher;Lnet/minecraft/class_7157;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("dispatcher", "Lcom/mojang/brigadier/CommandDispatcher;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("registryAccess", "Lnet/minecraft/class_7157;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("environment", "Lnet/minecraft/class_2170$class_5364;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_1799");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "PHYSICS_ASSEMBLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1799", "<init>", "(Lnet/minecraft/class_1935;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/itemgroup/v1/FabricItemGroup", "builder", "()Lnet/minecraft/class_1761$class_7913;", false);
methodVisitor.visitLdcInsn("itemGroup.simulated.group");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(54, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1761$class_7913", "method_47321", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_1761$class_7913;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "lambda$static$0", "()Lnet/minecraft/class_1799;", false), Type.getType("()Lnet/minecraft/class_1799;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(55, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1761$class_7913", "method_47320", "(Ljava/util/function/Supplier;)Lnet/minecraft/class_1761$class_7913;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(56, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1761$class_7913", "method_47324", "()Lnet/minecraft/class_1761;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/fabric/SimulatedFabric", "TAB", "Lnet/minecraft/class_1761;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(53, label4);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
