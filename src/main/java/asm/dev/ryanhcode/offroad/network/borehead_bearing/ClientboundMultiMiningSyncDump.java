package asm.dev.ryanhcode.offroad.network.borehead_bearing;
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
public class ClientboundMultiMiningSyncDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", null, "java/lang/Object", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("ClientboundMultiMiningSync.java", null);

classWriter.visitNestMember("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress");

classWriter.visitInnerClass("java/util/Map$Entry", "java/util/Map", "Entry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData", "dev/ryanhcode/offroad/handlers/server/MultiMiningServerManager", "BlockBreakingData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "InboundProgress", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("org/jetbrains/annotations/ApiStatus$Internal", "org/jetbrains/annotations/ApiStatus", "Internal", ACC_PUBLIC | ACC_STATIC | ACC_ANNOTATION | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_2540;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "breakingID", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "inData", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientInData", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "(Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData;>;Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;>;)V", null);
methodVisitor.visitParameter("inData", 0);
methodVisitor.visitParameter("outData", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "inData", "Ljava/util/Map;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(30, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "clientInData", "Ljava/util/Map;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("inData", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData;>;", label0, label4, 1);
methodVisitor.visitLocalVariable("outData", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;>;", label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "serverOutboundData", "(I)Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "<init>", "()V", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "breakingID", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("id", "I", null, label0, label3, 0);
methodVisitor.visitLocalVariable("syncPacket", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label1, label3, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "clientInboundData", "()Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/ApiStatus$Internal;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "write", "(Lnet/minecraft/class_2540;)V", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "breakingID", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2540", "method_53002", "(I)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "inData", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "size", "()I", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2540", "method_53002", "(I)Lnet/minecraft/class_2540;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(48, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "inData", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "entrySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Map$Entry");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(49, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getKey", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2338");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_9139", "encode", "(Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(50, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getValue", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData", "clientAimedSerialization", "(Lio/netty/buffer/ByteBuf;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(51, label7);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(52, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("set", "Ljava/util/Map$Entry;", "Ljava/util/Map$Entry<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/handlers/server/MultiMiningServerManager$BlockBreakingData;>;", label5, label7, 3);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_2540;", null, label0, label8, 1);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "read", "(Lnet/minecraft/class_2540;)Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "clientInboundData", "()Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(56, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2540", "readInt", "()I", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "breakingID", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(57, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2540", "readInt", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(58, label3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFLT, label4);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn(Integer.valueOf(65536));
Label label5 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPLE, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(59, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", Opcodes.INTEGER}, 0, null);
methodVisitor.visitTypeInsn(NEW, "io/netty/handler/codec/DecoderException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(I)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"Invalid multi-mining entry count: \u0001"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "io/netty/handler/codec/DecoderException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(62, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(63, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_9139", "decode", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2338");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(64, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2540", "readBoolean", "()Z", false);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(65, label10);
methodVisitor.visitVarInsn(ILOAD, 5);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label11);
methodVisitor.visitInsn(ICONST_0);
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_2338", Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2540", "readByte", "()B", false);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 6);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(66, label13);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "clientInData", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "<init>", "(ZB)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(62, label14);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(69, label7);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label9, label14, 4);
methodVisitor.visitLocalVariable("invalid", "Z", null, label10, label14, 5);
methodVisitor.visitLocalVariable("destroyProgress", "B", null, label13, label14, 6);
methodVisitor.visitLocalVariable("i", "I", null, label6, label7, 3);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_2540;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("clientSidePacket", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label1, label15, 1);
methodVisitor.visitLocalVariable("size", "I", null, label3, label15, 2);
methodVisitor.visitMaxs(6, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ClientPacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "player", "()Lnet/minecraft/class_746;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "clientInData", "Ljava/util/Map;");
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(84, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ClientPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "clientInData", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "breakingID", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "handleInbound", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/ClientPacketContext;", null, label0, label3, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_2540;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;)V", null, null);
methodVisitor.visitParameter("buf", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "write", "(Lnet/minecraft/class_2540;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("buf", "Lnet/minecraft/class_2540;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("p", "Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("borehead_sync_blocks");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitInvokeDynamicInsn("encode", "()Lnet/minecraft/class_9142;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "lambda$static$0", "(Lnet/minecraft/class_2540;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;)V", false), Type.getType("(Lnet/minecraft/class_2540;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;)V")});
methodVisitor.visitInvokeDynamicInsn("decode", "()Lnet/minecraft/class_9141;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "read", "(Lnet/minecraft/class_2540;)Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;", false), Type.getType("(Lnet/minecraft/class_2540;)Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56437", "(Lnet/minecraft/class_9142;Lnet/minecraft/class_9141;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
