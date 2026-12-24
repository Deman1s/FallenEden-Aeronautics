package asm.dev.simulated_team.simulated.network.packets.rope;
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
public class ClientboundRopeDataPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", null, "java/lang/Record", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("ClientboundRopeDataPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("interpolationTick", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("ownerPos", "Lnet/minecraft/class_2338;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("uuid", "Ljava/util/UUID;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("points", "Ljava/util/List;", "Ljava/util/List<Lorg/joml/Vector3d;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("startAttachmentPos", "Lnet/minecraft/class_2338;", null);
{
annotationVisitor0 = recordComponentVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("endAttachmentPos", "Lnet/minecraft/class_2338;", null);
{
annotationVisitor0 = recordComponentVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "interpolationTick", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "ownerPos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "uuid", "Ljava/util/UUID;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "points", "Ljava/util/List;", "Ljava/util/List<Lorg/joml/Vector3d;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "startAttachmentPos", "Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "endAttachmentPos", "Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(ILnet/minecraft/class_2338;Ljava/util/UUID;Ljava/util/List;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)V", "(ILnet/minecraft/class_2338;Ljava/util/UUID;Ljava/util/List<Lorg/joml/Vector3d;>;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)V", null);
methodVisitor.visitParameter("interpolationTick", 0);
methodVisitor.visitParameter("ownerPos", 0);
methodVisitor.visitParameter("uuid", 0);
methodVisitor.visitParameter("points", 0);
methodVisitor.visitParameter("startAttachmentPos", 0);
methodVisitor.visitParameter("endAttachmentPos", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369426432, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("interpolationTick", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("ownerPos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("points", "Ljava/util/List;", "Ljava/util/List<Lorg/joml/Vector3d;>;", label0, label1, 4);
methodVisitor.visitLocalVariable("startAttachmentPos", "Lnet/minecraft/class_2338;", null, label0, label1, 5);
methodVisitor.visitLocalVariable("endAttachmentPos", "Lnet/minecraft/class_2338;", null, label0, label1, 6);
methodVisitor.visitMaxs(2, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "read", "(Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readInt", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10811", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(32, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10790", "()Ljava/util/UUID;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(33, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readInt", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(34, label4);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "<init>", "(I)V", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(36, label5);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 6);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"net/minecraft/class_9129", Opcodes.INTEGER, "net/minecraft/class_2338", "java/util/UUID", Opcodes.INTEGER, "java/util/List", Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(37, label8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "org/joml/Vector3d");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/joml/Vector3d", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/util/SableBufferUtils", "read", "(Lio/netty/buffer/ByteBuf;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(36, label9);
methodVisitor.visitIincInsn(6, 1);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(40, label7);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readBoolean", "()Z", false);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10811", "()Lnet/minecraft/class_2338;", false);
Label label11 = new Label();
methodVisitor.visitJumpInsn(GOTO, label11);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2338"});
methodVisitor.visitVarInsn(ASTORE, 6);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(41, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "readBoolean", "()Z", false);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10811", "()Lnet/minecraft/class_2338;", false);
Label label14 = new Label();
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label13);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2338"}, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2338"});
methodVisitor.visitVarInsn(ASTORE, 7);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(42, label15);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "<init>", "(ILnet/minecraft/class_2338;Ljava/util/UUID;Ljava/util/List;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLocalVariable("i", "I", null, label6, label7, 6);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_9129;", null, label0, label16, 0);
methodVisitor.visitLocalVariable("interpolationTick", "I", null, label1, label16, 1);
methodVisitor.visitLocalVariable("ownerPos", "Lnet/minecraft/class_2338;", null, label2, label16, 2);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label3, label16, 3);
methodVisitor.visitLocalVariable("size", "I", null, label4, label16, 4);
methodVisitor.visitLocalVariable("points", "Ljava/util/List;", "Ljava/util/List<Lorg/joml/Vector3d;>;", label5, label16, 5);
methodVisitor.visitLocalVariable("startAttachment", "Lnet/minecraft/class_2338;", null, label12, label16, 6);
methodVisitor.visitLocalVariable("endAttachment", "Lnet/minecraft/class_2338;", null, label15, label16, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "write", "(Lnet/minecraft/class_9129;)V", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_53002", "(I)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10807", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(48, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10797", "(Ljava/util/UUID;)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(49, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "size", "()I", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_53002", "(I)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(51, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "org/joml/Vector3dc");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(52, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/util/SableBufferUtils", "write", "(Lio/netty/buffer/ByteBuf;Lorg/joml/Vector3dc;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(53, label8);
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(55, label6);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;");
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label9);
methodVisitor.visitInsn(ICONST_1);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_9129"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "net/minecraft/class_9129"}, 2, new Object[] {"net/minecraft/class_9129", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52964", "(Z)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(56, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;");
Label label12 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label12);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(57, label13);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10807", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(60, label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;");
Label label14 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label14);
methodVisitor.visitInsn(ICONST_1);
Label label15 = new Label();
methodVisitor.visitJumpInsn(GOTO, label15);
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_9129"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label15);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "net/minecraft/class_9129"}, 2, new Object[] {"net/minecraft/class_9129", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_52964", "(Z)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(61, label16);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;");
Label label17 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(62, label18);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9129", "method_10807", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(64, label17);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLocalVariable("point", "Lorg/joml/Vector3dc;", null, label7, label8, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label19, 0);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_9129;", null, label0, label19, 1);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ClientPacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(68, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity");
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(69, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior", "TYPE", "Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity", "getBehaviour", "(Lcom/simibubi/create/foundation/blockEntity/behaviour/BehaviourType;)Lcom/simibubi/create/foundation/blockEntity/behaviour/BlockEntityBehaviour;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(70, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(71, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior", "receiveClientStrand", "(ILjava/util/List;Ljava/util/UUID;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(74, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1937"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("ropeHolder", "Ldev/simulated_team/simulated/content/blocks/rope/RopeStrandHolderBehavior;", null, label4, label2, 4);
methodVisitor.visitLocalVariable("smartBlockEntity", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label3, label2, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/ClientPacketContext;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label6, 2);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;"), "interpolationTick;ownerPos;uuid;points;startAttachmentPos;endAttachmentPos", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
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
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;"), "interpolationTick;ownerPos;uuid;points;startAttachmentPos;endAttachmentPos", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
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
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;"), "interpolationTick;ownerPos;uuid;points;startAttachmentPos;endAttachmentPos", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "interpolationTick", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "interpolationTick", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "ownerPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "ownerPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "uuid", "()Ljava/util/UUID;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "uuid", "Ljava/util/UUID;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "points", "()Ljava/util/List;", "()Ljava/util/List<Lorg/joml/Vector3d;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "points", "Ljava/util/List;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "startAttachmentPos", "()Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "startAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "endAttachmentPos", "()Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "endAttachmentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;)V", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "write", "(Lnet/minecraft/class_9129;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_9129;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("value", "Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitInvokeDynamicInsn("encode", "()Lnet/minecraft/class_9142;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "lambda$static$0", "(Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;)V", false), Type.getType("(Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;)V")});
methodVisitor.visitInvokeDynamicInsn("decode", "()Lnet/minecraft/class_9141;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "read", "(Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;", false), Type.getType("(Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56437", "(Lnet/minecraft/class_9142;Lnet/minecraft/class_9141;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "CODEC", "Lnet/minecraft/class_9139;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("rope_data");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/rope/ClientboundRopeDataPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
