package asm.dev.ryanhcode.offroad.index;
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
public class OffroadPonderScenesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/index/OffroadPonderScenes", null, "java/lang/Object", null);

classWriter.visitSource("OffroadPonderScenes.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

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
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/index/OffroadPonderScenes;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;)V", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;)V", null);
methodVisitor.visitParameter("registry", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/ponder/PonderItemKeys", "getId", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2960;", false), Type.getType("(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2960;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "withKeyFunction", "(Ljava/util/function/Function;)Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(14, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/tterrag/registrate/util/entry/ItemProviderEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "BOREHEAD_BEARING_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "ROCK_CUTTER_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderSceneRegistrationHelper", "forComponents", "([Ljava/lang/Object;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("borehead_bearing/intro");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/content/ponder/scenes/BoreheadBearingScenes", "boreheadIntro", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(15, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("borehead_bearing/excavating");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/content/ponder/scenes/BoreheadBearingScenes", "boreheadExcavating", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(16, label3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitLdcInsn("borehead_bearing/efficiency");
methodVisitor.visitInvokeDynamicInsn("program", "()Lnet/createmod/ponder/api/scene/PonderStoryBoard;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/content/ponder/scenes/BoreheadBearingScenes", "boreheadEfficiency", "(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", false), Type.getType("(Lnet/createmod/ponder/api/scene/SceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V")});
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(17, label4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/MultiSceneBuilder", "addStoryBoard", "(Ljava/lang/String;Lnet/createmod/ponder/api/scene/PonderStoryBoard;)Lnet/createmod/ponder/api/registration/MultiSceneBuilder;", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(18, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("registry", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;", label0, label6, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_1935;>;", label1, label6, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
