package asm.dev.eriksonn.aeronautics.index;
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
public class AeroPonderScenesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroPonderScenes", null, "java/lang/Object", null);

classWriter.visitSource("AeroPonderScenes.java", null);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "Miniprop", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "PressureItem", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "GyroBearing", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PropellerBearing", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "PropellerBearing", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Vent", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "Vent", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Burner", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "Burner", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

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
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroPonderScenes;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;)V", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;)V", null);
methodVisitor.visitParameter("registry", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/ponder/PonderItemKeys", "getId", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2960;", false), Type.getType("(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2960;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "withKeyFunction", "(Ljava/util/function/Function;)Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/service/AeroLevititeService", "INSTANCE", "Ldev/eriksonn/aeronautics/service/AeroLevititeService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/service/AeroLevititeService", "getBucket", "()Lnet/minecraft/class_1792;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(22, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_1935");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("levitite/blend");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/LevititeScenes", "levititeBlend", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(23, label5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("levitite/levitite");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$0", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(24, label6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "net/minecraft/class_1792"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("levitite/levitite");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$1", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(27, label7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("levitite/blend");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/LevititeScenes", "levititeBlend", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(28, label8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(29, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PEARLESCENT_LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("levitite/levitite");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$2", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(30, label10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("levitite/blend");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/LevititeScenes", "levititeBlend", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(31, label11);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(32, label12);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("hot_air/adjustable_burner");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$3", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(33, label13);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("airpressure/burner");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$4", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(34, label14);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(35, label15);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("hot_air/steam_vent");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$5", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(36, label16);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("airpressure/vent");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$6", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(37, label17);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(38, label18);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "DYED_ENVELOPE_BLOCKS", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "(Ljava/lang/Iterable;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("hot_air/envelope");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/HotAirScenes", "envelope", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(39, label19);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("propeller_bearing/thrust");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$7", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(40, label20);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("propeller_bearing/size");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "propellerBearingSize", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(41, label21);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("airpressure/propeller");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$8", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(42, label22);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(43, label23);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "GYROSCOPIC_PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing/helicopter");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "gyroBearingStabilize", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(44, label24);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing/island");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "gyroBearingIsland", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(45, label25);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing/redstone");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "gyroBearingRedstone", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(46, label26);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("airpressure/gyro");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$9", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(47, label27);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(48, label28);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("mounted_potato_cannon/intro");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/MountedPotatoCannonScenes", "mountedPotatoCannonIntro", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(49, label29);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(50, label30);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "ANDESITE_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("propeller_bearing/thrust");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$10", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(51, label31);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("airpressure/miniprop");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$11", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(52, label32);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(53, label33);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("propeller_bearing/thrust");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$12", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(54, label34);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("airpressure/miniprop");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "lambda$register$13", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(55, label35);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(56, label36);
methodVisitor.visitInsn(RETURN);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLocalVariable("registry", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;", label0, label37, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_1935;>;", label1, label37, 1);
methodVisitor.visitLocalVariable("bucket", "Lnet/minecraft/class_1792;", null, label2, label37, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$13", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "airPressure", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$12", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "propellerBearingThrust", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$11", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "airPressure", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$10", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "propellerBearingThrust", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$9", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "airPressure", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$8", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PropellerBearing");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PropellerBearing", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "airPressure", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$7", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/PropellerScenes", "propellerBearingThrust", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$6", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Vent");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Vent", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "airPressure", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$5", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/HotAirScenes", "hotAirBurner", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$4", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Burner");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Burner", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "airPressure", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$3", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/HotAirScenes", "hotAirBurner", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$2", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/LevititeScenes", "levitite", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$1", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/LevititeScenes", "levitite", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$0", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/scenes/LevititeScenes", "levitite", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;Z)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/createmod/ponder/api/scene/SceneBuilder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}
}
