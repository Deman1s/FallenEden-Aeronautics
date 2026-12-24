package asm.dev.simulated_team.simulated.network.packets;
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
public class ConfigureAltitudeSensorPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket<Ldev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity;>;", "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", null);

classWriter.visitSource("ConfigureAltitudeSensorPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lio/netty/buffer/ByteBuf;Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "highSignal", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "lowSignal", "F", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2338;FF)V", null, null);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("highSignal", 0);
methodVisitor.visitParameter("lowSignal", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "<init>", "(Lnet/minecraft/class_2338;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15363", "(FFF)F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "highSignal", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15363", "(FFF)F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "lowSignal", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("highSignal", "F", null, label0, label4, 2);
methodVisitor.visitLocalVariable("lowSignal", "F", null, label0, label4, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "lowSignal", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "lowSignal", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "highSignal", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "highSignal", "F");
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "applySettings", "(Lnet/minecraft/class_3222;Ldev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity;)V", null, null);
methodVisitor.visitParameter("serverPlayer", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(51, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "highSignal", "F");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity", "highSignal", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(52, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "lowSignal", "F");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity", "lowSignal", "F");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(53, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity", "notifyUpdate", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("abe", "Ldev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity;", null, label2, label1, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("serverPlayer", "Lnet/minecraft/class_3222;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity;", null, label0, label5, 2);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "applySettings", "(Lnet/minecraft/class_3222;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;)V", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "applySettings", "(Lnet/minecraft/class_3222;Ldev/simulated_team/simulated/content/blocks/altitude_sensor/AltitudeSensorBlockEntity;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("configure_altitude_sensor");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "getPos", "()Lnet/minecraft/class_2338;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;)Lnet/minecraft/class_2338;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_48552", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "highSignal", "()F", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;)Ljava/lang/Float;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_48552", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "lowSignal", "()F", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;)Ljava/lang/Float;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function3;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "<init>", "(Lnet/minecraft/class_2338;FF)V", false), Type.getType("(Lnet/minecraft/class_2338;Ljava/lang/Float;Ljava/lang/Float;)Ldev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56436", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lcom/mojang/datafixers/util/Function3;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/ConfigureAltitudeSensorPacket", "CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
