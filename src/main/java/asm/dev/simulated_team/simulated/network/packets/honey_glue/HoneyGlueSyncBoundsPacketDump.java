package asm.dev.simulated_team.simulated.network.packets.honey_glue;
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
public class HoneyGlueSyncBoundsPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", null, "java/lang/Record", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("HoneyGlueSyncBoundsPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("bounds", "Lnet/minecraft/class_238;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("honeyGlueId", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("uuid", "Ljava/util/UUID;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "bounds", "Lnet/minecraft/class_238;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "honeyGlueId", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "uuid", "Ljava/util/UUID;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_238;ILjava/util/UUID;)V", null, null);
methodVisitor.visitParameter("bounds", 0);
methodVisitor.visitParameter("honeyGlueId", 0);
methodVisitor.visitParameter("uuid", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("bounds", "Lnet/minecraft/class_238;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("honeyGlueId", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label0, label1, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "writeToBuf", "(Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;)V", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitParameter("packet", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "writeAABB", "(Lnet/minecraft/class_9129;Lnet/minecraft/class_238;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(22, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_53002", "(I)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(23, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_9129"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"net/minecraft/class_9129", "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket"}, 2, new Object[] {"net/minecraft/class_9129", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52964", "(Z)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(24, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(25, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10797", "(Ljava/util/UUID;)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(27, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_9129;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("packet", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label8, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "readFromBuf", "(Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_238");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readDouble", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readDouble", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readDouble", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readDouble", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readDouble", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readDouble", "()D", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_238", "<init>", "(DDDDDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readInt", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(32, label2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(33, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readBoolean", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(34, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10790", "()Ljava/util/UUID;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(37, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"net/minecraft/class_238", Opcodes.INTEGER, "java/util/UUID"}, 0, null);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "<init>", "(Lnet/minecraft/class_238;ILjava/util/UUID;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_9129;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("serializedBounds", "Lnet/minecraft/class_238;", null, label1, label6, 1);
methodVisitor.visitLocalVariable("honeyGlueId", "I", null, label2, label6, 2);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label3, label6, 3);
methodVisitor.visitMaxs(14, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "writeAABB", "(Lnet/minecraft/class_9129;Lnet/minecraft/class_238;)V", null, null);
methodVisitor.visitParameter("byteBuf", 0);
methodVisitor.visitParameter("bb", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1323", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52940", "(D)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1322", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52940", "(D)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1321", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52940", "(D)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(44, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1320", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52940", "(D)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(45, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1325", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52940", "(D)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(46, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1324", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52940", "(D)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(47, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("byteBuf", "Lnet/minecraft/class_9129;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label0, label7, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ClientPacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(56, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(59, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1937"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "player", "()Lnet/minecraft/class_746;", true);
methodVisitor.visitJumpInsn(IFNULL, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "player", "()Lnet/minecraft/class_746;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_746", "method_5667", "()Ljava/util/UUID;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/UUID", "equals", "(Ljava/lang/Object;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(60, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8469", "(I)Lnet/minecraft/class_1297;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity");
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(61, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBounds", "(Lnet/minecraft/class_238;)V", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(64, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("honeyGlue", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label6, label5, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/ClientPacketContext;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label7, 2);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;"), "bounds;honeyGlueId;uuid", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;"), "bounds;honeyGlueId;uuid", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;"), "bounds;honeyGlueId;uuid", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "bounds", "()Lnet/minecraft/class_238;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "bounds", "Lnet/minecraft/class_238;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "honeyGlueId", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "honeyGlueId", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "uuid", "()Ljava/util/UUID;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("honey_glue_sync");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitInvokeDynamicInsn("encode", "()Lnet/minecraft/class_9142;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "writeToBuf", "(Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;)V", false), Type.getType("(Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;)V")});
methodVisitor.visitInvokeDynamicInsn("decode", "()Lnet/minecraft/class_9141;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "readFromBuf", "(Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;", false), Type.getType("(Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56437", "(Lnet/minecraft/class_9142;Lnet/minecraft/class_9141;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
