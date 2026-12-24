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
public class AeroParticleTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "Ljava/lang/Enum<Ldev/eriksonn/aeronautics/index/AeroParticleTypes;>;", "java/lang/Enum", null);

classWriter.visitSource("AeroParticleTypes.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry", "dev/eriksonn/aeronautics/index/AeroParticleTypes", "ParticleEntry", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "PROPELLER_AIR_FLOW", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "HOT_AIR_EMBER", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LEVITITE_SPARKLE", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "GUST", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "AIR_POOF", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "entry", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry;", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry<*>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "$VALUES", "[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/eriksonn/aeronautics/index/AeroParticleTypes;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/util/function/Supplier;)V", "<D::Lnet/minecraft/class_2394;>(Ljava/util/function/Supplier<+Lcom/simibubi/create/foundation/particle/ICustomParticleData<TD;>;>;)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("typeFactory", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry", "<init>", "(Ljava/util/function/Supplier;)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "entry", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("typeFactory", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<+Lcom/simibubi/create/foundation/particle/ICustomParticleData<TD;>;>;", label0, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "registerClientParticles", "(Ljava/util/function/Consumer;)V", "(Ljava/util/function/Consumer<Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry<*>;>;)V", null);
methodVisitor.visitParameter("consume", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "values", "()[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(32, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "entry", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Consumer", "accept", "(Ljava/lang/Object;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(34, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("value", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, label3, label4, 4);
methodVisitor.visitLocalVariable("consume", "Ljava/util/function/Consumer;", "Ljava/util/function/Consumer<Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry<*>;>;", label0, label5, 0);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "get", "()Lnet/minecraft/class_2396;", "()Lnet/minecraft/class_2396<*>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "entry", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/index/AeroParticleTypes$ParticleEntry", "object", "Lnet/minecraft/class_2396;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()Lcom/simibubi/create/foundation/particle/ICustomParticleData;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/particle/AirPoofParticleData", "INSTANCE", "Ldev/eriksonn/aeronautics/content/particle/AirPoofParticleData;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "PROPELLER_AIR_FLOW", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "HOT_AIR_EMBER", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "LEVITITE_SPARKLE", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "GUST", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "AIR_POOF", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("PROPELLER_AIR_FLOW");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/PropellerAirParticleData", "<init>", "()V", false), Type.getType("()Lcom/simibubi/create/foundation/particle/ICustomParticleData;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "<init>", "(Ljava/lang/String;ILjava/util/function/Supplier;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "PROPELLER_AIR_FLOW", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("HOT_AIR_EMBER");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/HotAirEmberParticleData", "<init>", "()V", false), Type.getType("()Lcom/simibubi/create/foundation/particle/ICustomParticleData;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "<init>", "(Ljava/lang/String;ILjava/util/function/Supplier;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "HOT_AIR_EMBER", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(17, label2);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LEVITITE_SPARKLE");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/LevititeSparkleParticleData", "<init>", "()V", false), Type.getType("()Lcom/simibubi/create/foundation/particle/ICustomParticleData;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "<init>", "(Ljava/lang/String;ILjava/util/function/Supplier;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "LEVITITE_SPARKLE", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(18, label3);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("GUST");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/particle/GustParticleData", "<init>", "()V", false), Type.getType("()Lcom/simibubi/create/foundation/particle/ICustomParticleData;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "<init>", "(Ljava/lang/String;ILjava/util/function/Supplier;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "GUST", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(19, label4);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/AeroParticleTypes");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("AIR_POOF");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "lambda$static$0", "()Lcom/simibubi/create/foundation/particle/ICustomParticleData;", false), Type.getType("()Lcom/simibubi/create/foundation/particle/ICustomParticleData;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "<init>", "(Ljava/lang/String;ILjava/util/function/Supplier;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "AIR_POOF", "Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(14, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "$values", "()[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroParticleTypes", "$VALUES", "[Ldev/eriksonn/aeronautics/index/AeroParticleTypes;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
