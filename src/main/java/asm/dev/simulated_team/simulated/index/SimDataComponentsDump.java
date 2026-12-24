package asm.dev.simulated_team.simulated.index;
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
public class SimDataComponentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimDataComponents", null, "java/lang/Object", null);

classWriter.visitSource("SimDataComponents.java", null);

classWriter.visitInnerClass("net/minecraft/class_9331$class_9332", "net/minecraft/class_9331", "class_9332", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRY", "Lfoundry/veil/platform/registry/RegistrationProvider;", "Lfoundry/veil/platform/registry/RegistrationProvider<Lnet/minecraft/class_9331<*>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE_FIRST_CONNECTION", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Lnet/minecraft/class_2338;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LODESTONE_COMPASS_SUBLEVEL_TRACKER", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Ljava/util/UUID;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "COMPASS_PLACER_UUID", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Ljava/util/UUID;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LAST_PLAYER_DEATH_LOCATION", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Lnet/minecraft/class_4208;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TARGET", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BOUNCINESS", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Ljava/lang/Float;>;", null);
fieldVisitor.visitEnd();
}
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimDataComponents;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", "<T:Ljava/lang/Object;>(Ljava/lang/String;Ljava/util/function/UnaryOperator<Lnet/minecraft/class_9331$class_9332<TT;>;>;)Lnet/minecraft/class_9331<TT;>;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9331", "method_57873", "()Lnet/minecraft/class_9331$class_9332;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/UnaryOperator", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_9331$class_9332");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57880", "()Lnet/minecraft/class_9331;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "REGISTRY", "Lfoundry/veil/platform/registry/RegistrationProvider;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("get", "(Lnet/minecraft/class_9331;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$register$6", "(Lnet/minecraft/class_9331;)Lnet/minecraft/class_9331;", false), Type.getType("()Lnet/minecraft/class_9331;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistrationProvider", "register", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", true);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("builder", "Ljava/util/function/UnaryOperator;", "Ljava/util/function/UnaryOperator<Lnet/minecraft/class_9331$class_9332<TT;>;>;", label0, label3, 1);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<TT;>;", label1, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$6", "(Lnet/minecraft/class_9331;)Lnet/minecraft/class_9331;", null, null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_9331;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "FLOAT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_48552", "Lnet/minecraft/class_9139;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57882", "(Lnet/minecraft/class_9139;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRegistries", "NAVIGATION_TARGET", "Lnet/minecraft/class_2378;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_2378", "method_39673", "()Lcom/mojang/serialization/Codec;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2960", "field_48267", "Lnet/minecraft/class_9139;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRegistries", "NAVIGATION_TARGET", "Lnet/minecraft/class_2378;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_2378;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEINTERFACE, "net/minecraft/class_2378", "method_10223", "(Lnet/minecraft/class_2960;)Ljava/lang/Object;", true), Type.getType("(Lnet/minecraft/class_2960;)Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRegistries", "NAVIGATION_TARGET", "Lnet/minecraft/class_2378;");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_2378;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEINTERFACE, "net/minecraft/class_2378", "method_10221", "(Ljava/lang/Object;)Lnet/minecraft/class_2960;", true), Type.getType("(Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;)Lnet/minecraft/class_2960;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_9139", "method_56432", "(Ljava/util/function/Function;Ljava/util/function/Function;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57882", "(Lnet/minecraft/class_9139;)Lnet/minecraft/class_9331$class_9332;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(31, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label3, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4208", "field_25066", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4844", "field_41525", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("uuidBuilder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4844", "field_25122", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("uuidBuilder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_25064", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57882", "(Lnet/minecraft/class_9139;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_49659", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/platform/registry/RegistrationProvider", "get", "(Lnet/minecraft/class_5321;Ljava/lang/String;)Lfoundry/veil/platform/registry/RegistrationProvider;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "REGISTRY", "Lfoundry/veil/platform/registry/RegistrationProvider;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitLdcInsn("rope_first_connection");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$static$0", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "ROPE_FIRST_CONNECTION", "Lnet/minecraft/class_9331;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitLdcInsn("lodestone_compass_tracker");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$static$1", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "LODESTONE_COMPASS_SUBLEVEL_TRACKER", "Lnet/minecraft/class_9331;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(25, label3);
methodVisitor.visitLdcInsn("compass_placer");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$static$2", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "COMPASS_PLACER_UUID", "Lnet/minecraft/class_9331;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(26, label4);
methodVisitor.visitLdcInsn("last_player_death_location");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$static$3", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "LAST_PLAYER_DEATH_LOCATION", "Lnet/minecraft/class_9331;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(29, label5);
methodVisitor.visitLdcInsn("target");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$static$4", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "TARGET", "Lnet/minecraft/class_9331;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(34, label6);
methodVisitor.visitLdcInsn("bounciness");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "lambda$static$5", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "register", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "BOUNCINESS", "Lnet/minecraft/class_9331;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
