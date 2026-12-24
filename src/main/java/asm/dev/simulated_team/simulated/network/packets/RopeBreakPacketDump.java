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
public class RopeBreakPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", null, "java/lang/Record", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("RopeBreakPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("uuid", "Ljava/util/UUID;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "uuid", "Ljava/util/UUID;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/UUID;)V", null, null);
methodVisitor.visitParameter("uuid", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ServerPacketContext;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "player", "()Lnet/minecraft/class_3222;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(33, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(37, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_3222"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(38, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager", "getOrCreate", "(Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(39, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager", "getStrand", "(Ljava/util/UUID;)Ldev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(40, label6);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(41, label8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachmentPoint", "START", "Ldev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachmentPoint;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand", "getAttachment", "(Ldev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachmentPoint;)Ldev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachment;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(42, label9);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(43, label11);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(46, label10);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"dev/simulated_team/simulated/network/packets/RopeBreakPacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1937", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand", "dev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachment"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachment", "blockAttachment", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(47, label12);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity");
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label13);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
Label label15 = new Label();
methodVisitor.visitJumpInsn(GOTO, label15);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(48, label13);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2338"}, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(51, label15);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/simibubi/create/foundation/blockEntity/SmartBlockEntity"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior", "TYPE", "Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity", "getBehaviour", "(Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;)Lcom/simibubi/create/foundation/blockEntity/behaviour/BlockEntityBehaviour;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior");
methodVisitor.visitVarInsn(ASTORE, 9);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(52, label16);
methodVisitor.visitVarInsn(ALOAD, 9);
Label label17 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(53, label18);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(56, label17);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_56992", "()Z", false);
Label label19 = new Label();
methodVisitor.visitJumpInsn(IFNE, label19);
methodVisitor.visitInsn(ICONST_1);
Label label20 = new Label();
methodVisitor.visitJumpInsn(GOTO, label20);
methodVisitor.visitLabel(label19);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"dev/simulated_team/simulated/network/packets/RopeBreakPacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1937", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand", "dev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachment", "net/minecraft/class_2338", "com/simibubi/create/foundation/blockEntity/SmartBlockEntity", "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior"}, 3, new Object[] {"dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior", "net/minecraft/class_3222", Opcodes.NULL});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label20);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"dev/simulated_team/simulated/network/packets/RopeBreakPacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1937", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand", "dev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachment", "net/minecraft/class_2338", "com/simibubi/create/foundation/blockEntity/SmartBlockEntity", "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior"}, 4, new Object[] {"dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior", "net/minecraft/class_3222", Opcodes.NULL, Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior", "destroyRope", "(Lnet/minecraft/class_3222;Lnet/minecraft/class_243;Z)V", false);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(58, label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 6, new Object[] {"dev/simulated_team/simulated/network/packets/RopeBreakPacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1937", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager", "dev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand"}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLocalVariable("smartBlockEntity", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label14, label13, 8);
methodVisitor.visitLocalVariable("startAttachment", "Ldev/simulated_team/simulated/content/blocks/rope/strand/server/RopeAttachment;", null, label9, label7, 6);
methodVisitor.visitLocalVariable("blockAttachment", "Lnet/minecraft/class_2338;", null, label12, label7, 7);
methodVisitor.visitLocalVariable("smartBlockEntity", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label15, label7, 8);
methodVisitor.visitLocalVariable("holder", "Ldev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior;", null, label16, label7, 9);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label21, 0);
methodVisitor.visitLocalVariable("ctx", "Lfoundry/veil/api/network/handler/ServerPacketContext;", null, label0, label21, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label1, label21, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label4, label21, 3);
methodVisitor.visitLocalVariable("manager", "Ldev/simulated_team/simulated/content/blocks/rope/strand/server/ServerLevelRopeManager;", null, label5, label21, 4);
methodVisitor.visitLocalVariable("strand", "Ldev/simulated_team/simulated/content/blocks/rope/strand/server/ServerRopeStrand;", null, label6, label21, 5);
methodVisitor.visitMaxs(4, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;"), "uuid", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "Ljava/util/UUID;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label1, 0);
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
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;"), "uuid", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "Ljava/util/UUID;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label1, 0);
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
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;"), "uuid", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "Ljava/util/UUID;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "uuid", "()Ljava/util/UUID;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;", null, label0, label1, 0);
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
methodVisitor.visitLdcInsn("break_rope");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4844", "field_48453", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "uuid", "()Ljava/util/UUID;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;)Ljava/util/UUID;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "<init>", "(Ljava/util/UUID;)V", false), Type.getType("(Ljava/util/UUID;)Ldev/simulated_team/simulated/network/packets/RopeBreakPacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56434", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Ljava/util/function/Function;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/RopeBreakPacket", "CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
