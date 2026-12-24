package asm.dev.simulated_team.simulated.network.packets.physics_staff;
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
public class PhysicsStaffBeamPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", null, "java/lang/Object", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("PhysicsStaffBeamPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lio/netty/buffer/ByteBuf;Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "uuid", "Ljava/util/UUID;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "start", "Lorg/joml/Vector3d;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "end", "Lorg/joml/Vector3d;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/UUID;Lorg/joml/Vector3d;Lorg/joml/Vector3d;)V", null, null);
methodVisitor.visitParameter("uuid", 0);
methodVisitor.visitParameter("start", 0);
methodVisitor.visitParameter("end", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "uuid", "Ljava/util/UUID;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "start", "Lorg/joml/Vector3d;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "end", "Lorg/joml/Vector3d;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(37, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("start", "Lorg/joml/Vector3d;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("end", "Lorg/joml/Vector3d;", null, label0, label5, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/PacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/PacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/SimulatedClient", "PHYSICS_STAFF_CLIENT_HANDLER", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "start", "Lorg/joml/Vector3d;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/companion/math/JOMLConversion", "toMojang", "(Lorg/joml/Vector3dc;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "projectOutOfSubLevel", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "end", "Lorg/joml/Vector3d;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/companion/math/JOMLConversion", "toMojang", "(Lorg/joml/Vector3dc;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler", "updateBeam", "(Lnet/minecraft/class_1937;Ljava/util/UUID;Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(47, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/PacketContext;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label4, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Lorg/joml/Vector3d;", null, null);
methodVisitor.visitParameter("packet", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "end", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("packet", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Lorg/joml/Vector3d;", null, null);
methodVisitor.visitParameter("packet", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "start", "Lorg/joml/Vector3d;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("packet", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Ljava/util/UUID;", null, null);
methodVisitor.visitParameter("packet", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("packet", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4844", "field_48453", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "lambda$static$0", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Ljava/util/UUID;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Ljava/util/UUID;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimCodecUtil", "STREAM_VECTOR3D", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "lambda$static$1", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Lorg/joml/Vector3d;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Lorg/joml/Vector3d;")});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimCodecUtil", "STREAM_VECTOR3D", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "lambda$static$2", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Lorg/joml/Vector3d;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;)Lorg/joml/Vector3d;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function3;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "<init>", "(Ljava/util/UUID;Lorg/joml/Vector3d;Lorg/joml/Vector3d;)V", false), Type.getType("(Ljava/util/UUID;Lorg/joml/Vector3d;Lorg/joml/Vector3d;)Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56436", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lcom/mojang/datafixers/util/Function3;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "CODEC", "Lnet/minecraft/class_9139;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("physics_staff_beam");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffBeamPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
