package asm.dev.eriksonn.aeronautics.network;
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
public class AeroPacketManagerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/network/AeroPacketManager", null, "java/lang/Object", null);

classWriter.visitSource("AeroPacketManager.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("foundry/veil/api/network/VeilPacketManager$PacketHandler", "foundry/veil/api/network/VeilPacketManager", "PacketHandler", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "INSTANCE", "Lfoundry/veil/api/network/VeilPacketManager;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/AeroPacketManager;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/network/AeroPacketManager", "INSTANCE", "Lfoundry/veil/api/network/VeilPacketManager;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("handlePacket", "()Lfoundry/veil/api/network/VeilPacketManager$PacketHandler;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_8710;Lfoundry/veil/api/network/handler/PacketContext;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "handle", "(Lfoundry/veil/api/network/handler/ServerPacketContext;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;Lfoundry/veil/api/network/handler/ServerPacketContext;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager", "registerServerbound", "(Lnet/minecraft/class_8710$class_9154;Lnet/minecraft/class_9139;Lfoundry/veil/api/network/VeilPacketManager$PacketHandler;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(7, label0);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitLdcInsn("0.1");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "create", "(Ljava/lang/String;Ljava/lang/String;)Lfoundry/veil/api/network/VeilPacketManager;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/network/AeroPacketManager", "INSTANCE", "Lfoundry/veil/api/network/VeilPacketManager;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
