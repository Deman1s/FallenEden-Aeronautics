package asm.dev.simulated_team.simulated.network.packets.helpers;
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
public class SimBlockEntityConfigurationPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "<T:Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;>Ljava/lang/Object;Lnet/minecraft/class_8710;", "java/lang/Object", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("SimBlockEntityConfigurationPacket.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "pos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2338;)V", null, null);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "pos", "Lnet/minecraft/class_2338;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(18, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket;", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket<TT;>;", label0, label3, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket;", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ServerPacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "player", "()Lnet/minecraft/class_3222;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(27, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(30, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_3222"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8477", "(Lnet/minecraft/class_2338;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24955", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_5707", "(Lnet/minecraft/class_243;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "maxRangeSqr", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DCMPG);
methodVisitor.visitJumpInsn(IFGT, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(32, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(33, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/simibubi/create/foundation/blockEntity/SyncedBlockEntity");
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(34, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "applySettings", "(Lnet/minecraft/class_3222;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(35, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket", "causeUpdate", "()Z", false);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFNE, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(36, label11);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(39, label10);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_1937", "net/minecraft/class_2586"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/blockEntity/SyncedBlockEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/blockEntity/SyncedBlockEntity", "sendData", "()V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(40, label12);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_5431", "()V", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLocalVariable("blockEntity", "Lnet/minecraft/class_2586;", null, label7, label5, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket;", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket<TT;>;", label0, label13, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/ServerPacketContext;", null, label0, label13, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label1, label13, 2);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label4, label13, 3);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "maxRangeSqr", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitIntInsn(BIPUSH, 20);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket;", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "causeUpdate", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket;", "Ldev/simulated_team/simulated/network/packets/helpers/SimBlockEntityConfigurationPacket<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "applySettings", "(Lnet/minecraft/class_3222;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;)V", "(Lnet/minecraft/class_3222;TT;)V", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
