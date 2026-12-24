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
public class PhysicsStaffDragSessionsPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", null, "java/lang/Record", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("PhysicsStaffDragSessionsPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("dimension", "Lnet/minecraft/class_5321;", "Lnet/minecraft/class_5321<Lnet/minecraft/class_1937;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("sessions", "Ljava/util/List;", "Ljava/util/List<Lnet/createmod/catnip/data/Pair<Ljava/util/UUID;Lorg/joml/Vector3d;>;>;");
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "dimension", "Lnet/minecraft/class_5321;", "Lnet/minecraft/class_5321<Lnet/minecraft/class_1937;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "sessions", "Ljava/util/List;", "Ljava/util/List<Lnet/createmod/catnip/data/Pair<Ljava/util/UUID;Lorg/joml/Vector3d;>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5321;Ljava/util/List;)V", "(Lnet/minecraft/class_5321<Lnet/minecraft/class_1937;>;Ljava/util/List<Lnet/createmod/catnip/data/Pair<Ljava/util/UUID;Lorg/joml/Vector3d;>;>;)V", null);
methodVisitor.visitParameter("dimension", 0);
methodVisitor.visitParameter("sessions", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dimension", "Lnet/minecraft/class_5321;", "Lnet/minecraft/class_5321<Lnet/minecraft/class_1937;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("sessions", "Ljava/util/List;", "Ljava/util/List<Lnet/createmod/catnip/data/Pair<Ljava/util/UUID;Lorg/joml/Vector3d;>;>;", label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/PacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/SimulatedClient", "PHYSICS_STAFF_CLIENT_HANDLER", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffClientHandler", "setServerDragSessions", "(Lnet/minecraft/class_5321;Ljava/util/List;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/PacketContext;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;"), "dimension;sessions", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;"), "dimension;sessions", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;"), "dimension;sessions", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "dimension", "()Lnet/minecraft/class_5321;", "()Lnet/minecraft/class_5321<Lnet/minecraft/class_1937;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "sessions", "()Ljava/util/List;", "()Ljava/util/List<Lnet/createmod/catnip/data/Pair<Ljava/util/UUID;Lorg/joml/Vector3d;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Ljava/util/List;", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "sessions", "Ljava/util/List;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("i", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Lnet/minecraft/class_5321;", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "dimension", "Lnet/minecraft/class_5321;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("i", "Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("physics_staff_drag_sessions");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41223", "Lnet/minecraft/class_5321;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_5321", "method_56038", "(Lnet/minecraft/class_5321;)Lnet/minecraft/class_9139;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "lambda$static$0", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Lnet/minecraft/class_5321;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Lnet/minecraft/class_5321;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4844", "field_48453", "Lnet/minecraft/class_9139;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimCodecUtil", "STREAM_VECTOR3D", "Lnet/minecraft/class_9139;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/data/Pair", "streamCodec", "(Lnet/minecraft/class_9139;Lnet/minecraft/class_9139;)Lnet/minecraft/class_9139;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/codecs/stream/CatnipStreamCodecBuilders", "list", "(Lnet/minecraft/class_9139;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "lambda$static$1", "(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Ljava/util/List;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;)Ljava/util/List;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "<init>", "(Lnet/minecraft/class_5321;Ljava/util/List;)V", false), Type.getType("(Lnet/minecraft/class_5321;Ljava/util/List;)Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;")});
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56435", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Ljava/util/function/BiFunction;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
