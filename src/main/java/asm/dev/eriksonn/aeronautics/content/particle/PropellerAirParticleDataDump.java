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
public class PropellerAirParticleDataDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "Ljava/lang/Object;Lnet/minecraft/class_2394;Lcom/simibubi/create/foundation/particle/ICustomParticleDataWithSprite<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", "java/lang/Object", new String[] { "net/minecraft/class_2394", "com/simibubi/create/foundation/particle/ICustomParticleDataWithSprite" });

classWriter.visitSource("PropellerAirParticleData.java", null);

classWriter.visitInnerClass("net/minecraft/class_702$class_4091", "net/minecraft/class_702", "class_4091", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "com/mojang/serialization/codecs/RecordCodecBuilder", "Instance", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/mojang/datafixers/Products$P2", "com/mojang/datafixers/Products", "P2", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/particle/PropellerAirParticle$Factory", "dev/eriksonn/aeronautics/content/particle/PropellerAirParticle", "Factory", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/MapCodec;", "Lcom/mojang/serialization/MapCodec<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "STREAM_CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "enableCollision", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "isVirtual", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(ZZ)V", null, null);
methodVisitor.visitParameter("enableCollision", 0);
methodVisitor.visitParameter("isVirtual", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "enableCollision", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "isVirtual", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("enableCollision", "Z", null, label0, label4, 1);
methodVisitor.visitLocalVariable("isVirtual", "Z", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "<init>", "(ZZ)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(33, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label2, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10295", "()Lnet/minecraft/class_2396;", "()Lnet/minecraft/class_2396<*>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "PROPELLER_AIR_FLOW", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "get", "()Lnet/minecraft/class_2396;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getMetaFactory", "()Lnet/minecraft/class_702$class_4091;", "()Lnet/minecraft/class_702$class_4091<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitInvokeDynamicInsn("create", "()Lnet/minecraft/class_702$class_4091;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_4002;)Lnet/minecraft/class_707;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticle$Factory", "<init>", "(Lnet/minecraft/class_4002;)V", false), Type.getType("(Lnet/minecraft/class_4002;)Lnet/minecraft/class_707;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getCodec", "(Lnet/minecraft/class_2396;)Lcom/mojang/serialization/MapCodec;", "(Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;)Lcom/mojang/serialization/MapCodec<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", null);
methodVisitor.visitParameter("particleType", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "CODEC", "Lcom/mojang/serialization/MapCodec;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("particleType", "Lnet/minecraft/class_2396;", "Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getStreamCodec", "(Lnet/minecraft/class_2396;)Lnet/minecraft/class_9139;", "(Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;)Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2396;", "Lnet/minecraft/class_2396<Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;>;", label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "isVirtual", "Z");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "enableCollision", "Z");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "BOOL", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("collision");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "fieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "lambda$static$0", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", false), Type.getType("(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "BOOL", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("virtual");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "fieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "lambda$static$1", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", false), Type.getType("(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "group", "(Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;)Lcom/mojang/datafixers/Products$P2;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "<init>", "(ZZ)V", false), Type.getType("(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;")});
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/datafixers/Products$P2", "apply", "(Lcom/mojang/datafixers/kinds/Applicative;Ljava/util/function/BiFunction;)Lcom/mojang/datafixers/kinds/App;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(17, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("i", "Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;", null, label0, label3, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "isVirtual", "Z");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "enableCollision", "Z");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "lambda$static$2", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", false), Type.getType("(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/codecs/RecordCodecBuilder", "mapCodec", "(Ljava/util/function/Function;)Lcom/mojang/serialization/MapCodec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "CODEC", "Lcom/mojang/serialization/MapCodec;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_48547", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "lambda$static$3", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", false), Type.getType("(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_48547", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "lambda$static$4", "(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;", false), Type.getType("(Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;)Ljava/lang/Boolean;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "<init>", "(ZZ)V", false), Type.getType("(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ldev/eriksonn/aeronautics/content/particle/PropellerAirParticleData;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56435", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Ljava/util/function/BiFunction;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
