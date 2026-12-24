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
public class AeroDataComponentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroDataComponents", null, "java/lang/Object", null);

classWriter.visitSource("AeroDataComponents.java", null);

classWriter.visitInnerClass("net/minecraft/class_9331$class_9332", "net/minecraft/class_9331", "class_9332", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRY", "Lfoundry/veil/platform/registry/RegistrationProvider;", "Lfoundry/veil/platform/registry/RegistrationProvider<Lnet/minecraft/class_9331<*>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITATING", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Ldev/eriksonn/aeronautics/content/components/Levitating;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONVERTER", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<Ldev/eriksonn/aeronautics/content/components/Converter;>;", null);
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
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroDataComponents;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", "<T:Ljava/lang/Object;>(Ljava/lang/String;Ljava/util/function/UnaryOperator<Lnet/minecraft/class_9331$class_9332<TT;>;>;)Lnet/minecraft/class_9331<TT;>;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9331", "method_57873", "()Lnet/minecraft/class_9331$class_9332;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/UnaryOperator", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_9331$class_9332");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57880", "()Lnet/minecraft/class_9331;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "REGISTRY", "Lfoundry/veil/platform/registry/RegistrationProvider;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("get", "(Lnet/minecraft/class_9331;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "lambda$create$2", "(Lnet/minecraft/class_9331;)Lnet/minecraft/class_9331;", false), Type.getType("()Lnet/minecraft/class_9331;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistrationProvider", "register", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", true);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(19, label2);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$create$2", "(Lnet/minecraft/class_9331;)Lnet/minecraft/class_9331;", null, null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_9331;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Converter", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9331$class_9332;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Levitating", "CODEC", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9331$class_9332", "method_57881", "(Lcom/mojang/serialization/Codec;)Lnet/minecraft/class_9331$class_9332;", false);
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
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_49659", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/platform/registry/RegistrationProvider", "get", "(Lnet/minecraft/class_5321;Ljava/lang/String;)Lfoundry/veil/platform/registry/RegistrationProvider;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "REGISTRY", "Lfoundry/veil/platform/registry/RegistrationProvider;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitLdcInsn("levitating");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "lambda$static$0", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "LEVITATING", "Lnet/minecraft/class_9331;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(14, label2);
methodVisitor.visitLdcInsn("converter");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "lambda$static$1", "(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;", false), Type.getType("(Lnet/minecraft/class_9331$class_9332;)Lnet/minecraft/class_9331$class_9332;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Lnet/minecraft/class_9331;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "CONVERTER", "Lnet/minecraft/class_9331;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
