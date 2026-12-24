package asm.dev.eriksonn.aeronautics.network.packets;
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
public class LevititeCatalystCrystallizationPacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", null, "java/lang/Record", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("LevititeCatalystCrystallizationPacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "dev/eriksonn/aeronautics/index/AeroTags", "ItemTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("pos", "Lnet/minecraft/class_2338;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("hand", "Lnet/minecraft/class_1268;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "pos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "hand", "Lnet/minecraft/class_1268;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STREAM_CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_1268;)V", null, null);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ServerPacketContext;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "player", "()Lnet/minecraft/class_3222;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(38, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_3222"}, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/util/CatalyzerHelper", "isCatalyzer", "(Lnet/minecraft/class_1799;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(43, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "LEVITITE_CATALYZER_NO_CONSUME", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31573", "(Lnet/minecraft/class_6862;)Z", false);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNE, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(44, label8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7963", "()Z", false);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(45, label10);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1268", "field_5808", "Lnet/minecraft/class_1268;");
Label label11 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label11);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1304", "field_6173", "Lnet/minecraft/class_1304;");
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1799"}, 3, new Object[] {"net/minecraft/class_1799", Opcodes.INTEGER, "net/minecraft/class_3222"});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1304", "field_6171", "Lnet/minecraft/class_1304;");
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1799"}, 4, new Object[] {"net/minecraft/class_1799", Opcodes.INTEGER, "net/minecraft/class_3222", "net/minecraft/class_1304"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7970", "(ILnet/minecraft/class_1309;Lnet/minecraft/class_1304;)V", false);
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(46, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7946", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "player", "()Lnet/minecraft/class_3222;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_56992", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label7);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(47, label13);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7934", "(I)V", false);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(51, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_6104", "(Lnet/minecraft/class_1268;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(52, label14);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "LEVITITE_SOUL_CATALYZER", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31573", "(Lnet/minecraft/class_6862;)Z", false);
Label label15 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label15);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(53, label16);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", "SOUL_CONTEXT", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext");
Label label17 = new Label();
methodVisitor.visitJumpInsn(GOTO, label17);
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(54, label15);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", "STANDARD_CONTEXT", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext");
methodVisitor.visitLabel(label17);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"dev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext"});
methodVisitor.visitVarInsn(ASTORE, 4);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(55, label18);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext", "getContextForSpread", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeBlendHelper", "addLevititeBlendTicker", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;ZZLdev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;)V", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(57, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLocalVariable("itemContext", "Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;", null, label18, label5, 4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label19, 0);
methodVisitor.visitLocalVariable("context", "Lfoundry/veil/api/network/handler/ServerPacketContext;", null, label0, label19, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label1, label19, 2);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1799;", null, label4, label19, 3);
methodVisitor.visitMaxs(7, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;"), "pos;hand", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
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
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;"), "pos;hand", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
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
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;"), "pos;hand", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hand", "()Lnet/minecraft/class_1268;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;", null, label0, label1, 0);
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
methodVisitor.visitLdcInsn("levitite_blend_crystallize");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "pos", "()Lnet/minecraft/class_2338;", false), Type.getType("(Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;)Lnet/minecraft/class_2338;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/codecs/stream/CatnipStreamCodecs", "HAND", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "hand", "()Lnet/minecraft/class_1268;", false), Type.getType("(Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;)Lnet/minecraft/class_1268;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_1268;)V", false), Type.getType("(Lnet/minecraft/class_2338;Lnet/minecraft/class_1268;)Ldev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56435", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Ljava/util/function/BiFunction;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
