package asm.dev.eriksonn.aeronautics.content.particle;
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
public class AirPoofParticleDataDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "Ljava/lang/Object;Lnet/minecraft/class_2394;Lcom/simibubi/create/foundation/particle/ICustomParticleDataWithSprite<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", "java/lang/Object", new String[] { "net/minecraft/class_2394", "com/simibubi/create/foundation/particle/ICustomParticleDataWithSprite" });

classWriter.visitSource("AirPoofParticleData.java", null);

classWriter.visitInnerClass("net/minecraft/class_702$class_4091", "net/minecraft/class_702", "class_4091", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/particle/AirPoofParticle$Factory", "dev/eriksonn/aeronautics/content/particle/AirPoofParticle", "Factory", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/MapCodec;", "Lcom/mojang/serialization/MapCodec<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "STREAM_CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_2540;Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getMetaFactory", "()Lnet/minecraft/class_702$class_4091;", "()Lnet/minecraft/class_702$class_4091<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitInvokeDynamicInsn("create", "()Lnet/minecraft/class_702$class_4091;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_4002;)Lnet/minecraft/class_707;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/AirPoofParticle$Factory", "<init>", "(Lnet/minecraft/class_4002;)V", false), Type.getType("(Lnet/minecraft/class_4002;)Lnet/minecraft/class_707;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getCodec", "(Lnet/minecraft/class_2396;)Lcom/mojang/serialization/MapCodec;", "(Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;)Lcom/mojang/serialization/MapCodec<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "CODEC", "Lcom/mojang/serialization/MapCodec;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2396;", "Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getStreamCodec", "(Lnet/minecraft/class_2396;)Lnet/minecraft/class_9139;", "(Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;)Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2396;", "Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10295", "()Lnet/minecraft/class_2396;", "()Lnet/minecraft/class_2396<*>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "AIR_POOF", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "get", "()Lnet/minecraft/class_2396;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "INSTANCE", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "INSTANCE", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/MapCodec", "unit", "(Ljava/lang/Object;)Lcom/mojang/serialization/MapCodec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "CODEC", "Lcom/mojang/serialization/MapCodec;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(16, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "INSTANCE", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56431", "(Ljava/lang/Object;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
