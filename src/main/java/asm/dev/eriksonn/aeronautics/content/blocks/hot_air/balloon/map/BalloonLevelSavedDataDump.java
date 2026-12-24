package asm.dev.eriksonn.aeronautics.content.blocks.hot_air.balloon.map;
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
public class BalloonLevelSavedDataDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", null, "net/minecraft/class_18", null);

classWriter.visitSource("BalloonLevelSavedData.java", null);

classWriter.visitInnerClass("net/minecraft/class_18$class_8645", "net/minecraft/class_18", "class_8645", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_7225$class_7874", "net/minecraft/class_7225", "class_7874", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ID", "Ljava/lang/String;", null, "aeronautics_unloaded_balloons");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ljava/util/List<Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "level", "Lnet/minecraft/class_1937;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_18", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitParameter("registries", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("aeronautics_unloaded_balloons");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10545", "(Ljava/lang/String;)Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2509", "field_11560", "Lnet/minecraft/class_2509;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("aeronautics_unloaded_balloons");
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10554", "(Ljava/lang/String;I)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "decode", "(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(30, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(31, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "lambda$create$0", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;Lcom/mojang/datafixers/util/Pair;)V", false), Type.getType("(Lcom/mojang/datafixers/util/Pair;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/DataResult", "ifSuccess", "(Ljava/util/function/Consumer;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(34, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("result", "Lcom/mojang/serialization/DataResult;", "Lcom/mojang/serialization/DataResult<Lcom/mojang/datafixers/util/Pair<Ljava/util/List<Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;>;Lnet/minecraft/class_2520;>;>;", label4, label2, 4);
methodVisitor.visitLocalVariable("map", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;", null, label5, label2, 5);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2487;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("registries", "Lnet/minecraft/class_7225$class_7874;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("sd", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, label1, label6, 3);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "get", "(Lnet/minecraft/class_3218;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_14178", "()Lnet/minecraft/class_3215;", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3215", "method_17981", "()Lnet/minecraft/class_26;", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_18$class_8645");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "<init>", "()V", false), Type.getType("()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;")});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_3218;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "lambda$get$1", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", false), Type.getType("(Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;")});
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_18$class_8645", "<init>", "(Ljava/util/function/Supplier;Ljava/util/function/BiFunction;Lnet/minecraft/class_4284;)V", false);
methodVisitor.visitLdcInsn("aeronautics_unloaded_balloons");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_26", "method_17924", "(Lnet/minecraft/class_18$class_8645;Ljava/lang/String;)Lnet/minecraft/class_18;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "level", "Lnet/minecraft/class_1937;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("data", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, label3, label5, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_75", "(Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Lnet/minecraft/class_2487;", null, null);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitParameter("provider", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "level", "Lnet/minecraft/class_1937;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "getUnloadedBalloons", "()Ljava/util/Collection;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "<init>", "(Ljava/util/Collection;)V", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(50, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "getBalloons", "()Ljava/lang/Iterable;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Iterable", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "it/unimi/dsi/fastutil/objects/ObjectArrayList", "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(51, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "saveBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "add", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(52, label6);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(54, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2509", "field_11560", "Lnet/minecraft/class_2509;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "encodeStart", "(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(55, label7);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_2487;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "lambda$save$2", "(Lnet/minecraft/class_2487;Lnet/minecraft/class_2520;)V", false), Type.getType("(Lnet/minecraft/class_2520;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/DataResult", "ifSuccess", "(Ljava/util/function/Consumer;)Lcom/mojang/serialization/DataResult;", true);
methodVisitor.visitInsn(POP);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(56, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("balloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", null, label5, label6, 6);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2487;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_7225$class_7874;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("map", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;", null, label1, label9, 3);
methodVisitor.visitLocalVariable("list", "Lit/unimi/dsi/fastutil/objects/ObjectArrayList;", "Lit/unimi/dsi/fastutil/objects/ObjectArrayList<Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;>;", label2, label9, 4);
methodVisitor.visitLocalVariable("result", "Lcom/mojang/serialization/DataResult;", "Lcom/mojang/serialization/DataResult<Lnet/minecraft/class_2520;>;", label7, label9, 5);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$save$2", "(Lnet/minecraft/class_2487;Lnet/minecraft/class_2520;)V", null, null);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("aeronautics_unloaded_balloons");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10566", "(Ljava/lang/String;Lnet/minecraft/class_2520;)Lnet/minecraft/class_2520;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2487;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("data", "Lnet/minecraft/class_2520;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$get$1", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("nbt", 0);
methodVisitor.visitParameter("lookup", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "create", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("nbt", "Lnet/minecraft/class_2487;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("lookup", "Lnet/minecraft/class_7225$class_7874;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$create$0", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;Lcom/mojang/datafixers/util/Pair;)V", null, null);
methodVisitor.visitParameter("map", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "getUnloadedBalloons", "()Ljava/util/Collection;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/datafixers/util/Pair", "getFirst", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Collection");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Collection", "addAll", "(Ljava/util/Collection;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("map", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x", "Lcom/mojang/datafixers/util/Pair;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/Codec", "list", "(Lcom/mojang/serialization/Codec;)Lcom/mojang/serialization/Codec;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonLevelSavedData", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
