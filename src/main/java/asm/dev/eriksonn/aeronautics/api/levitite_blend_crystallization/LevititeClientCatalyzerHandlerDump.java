package asm.dev.eriksonn.aeronautics.api.levitite_blend_crystallization;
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
public class LevititeClientCatalyzerHandlerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeClientCatalyzerHandler", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/util/click_interactions/InteractCallback" });

classWriter.visitSource("LevititeClientCatalyzerHandler.java", null);

classWriter.visitInnerClass("net/minecraft/class_3959$class_3960", "net/minecraft/class_3959", "class_3960", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_3959$class_242", "net/minecraft/class_3959", "class_242", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "Result", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_239$class_240", "net/minecraft/class_239", "class_240", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("foundry/veil/api/network/VeilPacketManager$PacketSink", "foundry/veil/api/network/VeilPacketManager", "PacketSink", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeClientCatalyzerHandler;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "gatherContext", "(Lnet/minecraft/class_1657;)Lnet/minecraft/class_3959;", null, null);
methodVisitor.visitParameter("player", 0);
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
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_33571", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_5134", "field_47758", "Lnet/minecraft/class_6880;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_45325", "(Lnet/minecraft/class_6880;)D", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/RaycastHelper", "getTraceTarget", "(Lnet/minecraft/class_1657;DLnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(31, label2);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_3959");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3959$class_3960", "field_17558", "Lnet/minecraft/class_3959$class_3960;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3959$class_242", "field_1345", "Lnet/minecraft/class_3959$class_242;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_3959", "<init>", "(Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("origin", "Lnet/minecraft/class_243;", null, label1, label3, 1);
methodVisitor.visitLocalVariable("target", "Lnet/minecraft/class_243;", null, label2, label3, 2);
methodVisitor.visitMaxs(7, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onUse", "(IILnet/minecraft/class_304;)Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", null, null);
methodVisitor.visitParameter("modifiers", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("rightKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ICONST_1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_746");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(37, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_746", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(38, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1268", "field_5808", "Lnet/minecraft/class_1268;");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(39, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_746", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(40, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/util/CatalyzerHelper", "isCatalyzer", "(Lnet/minecraft/class_1799;)Z", false);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNE, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(41, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(44, label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeClientCatalyzerHandler", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_304", "net/minecraft/class_746", "net/minecraft/class_1937", "net/minecraft/class_1268", "net/minecraft/class_1799"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeClientCatalyzerHandler", "gatherContext", "(Lnet/minecraft/class_1657;)Lnet/minecraft/class_3959;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(45, label9);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_17742", "(Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(46, label10);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17783", "()Lnet/minecraft/class_239$class_240;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_239$class_240", "field_1333", "Lnet/minecraft/class_239$class_240;");
methodVisitor.visitJumpInsn(IF_ACMPEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17777", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8316", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_3610;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3610", "method_15772", "()Lnet/minecraft/class_3611;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeBlendHelper", "getFluid", "()Lnet/minecraft/class_3611;", false);
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(47, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "server", "()Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", true);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_8710");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17777", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/network/packets/LevititeCatalystCrystallizationPacket", "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_1268;)V", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager$PacketSink", "sendPacket", "([Lnet/minecraft/class_8710;)V", true);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(48, label12);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_746", "method_6104", "(Lnet/minecraft/class_1268;)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(49, label13);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "<init>", "(Z)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeClientCatalyzerHandler", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_304"}, 0, new Object[] {});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$Result", "empty", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$Result;", false);
methodVisitor.visitInsn(ARETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_746;", null, label3, label1, 4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label4, label1, 5);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label5, label1, 6);
methodVisitor.visitLocalVariable("catalyzer", "Lnet/minecraft/class_1799;", null, label6, label1, 7);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_3959;", null, label9, label1, 8);
methodVisitor.visitLocalVariable("ray", "Lnet/minecraft/class_3965;", null, label10, label1, 9);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeClientCatalyzerHandler;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("modifiers", "I", null, label0, label14, 1);
methodVisitor.visitLocalVariable("action", "I", null, label0, label14, 2);
methodVisitor.visitLocalVariable("rightKey", "Lnet/minecraft/class_304;", null, label0, label14, 3);
methodVisitor.visitMaxs(8, 10);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
