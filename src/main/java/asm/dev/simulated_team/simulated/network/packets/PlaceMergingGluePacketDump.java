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
public class PlaceMergingGluePacketDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", null, "java/lang/Record", new String[] { "net/minecraft/class_8710" });

classWriter.visitSource("PlaceMergingGluePacket.java", null);

classWriter.visitInnerClass("net/minecraft/class_8710$class_9154", "net/minecraft/class_8710", "class_9154", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimTags$Items", "dev/simulated_team/simulated/index/SimTags", "Items", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("parentPos", "Lnet/minecraft/class_2338;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("childPos", "Lnet/minecraft/class_2338;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("parentFacing", "Lnet/minecraft/class_2350;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("childFacing", "Lnet/minecraft/class_2350;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("hand", "Lnet/minecraft/class_1268;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parentPos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "childPos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parentFacing", "Lnet/minecraft/class_2350;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "childFacing", "Lnet/minecraft/class_2350;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "hand", "Lnet/minecraft/class_1268;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "TYPE", "Lnet/minecraft/class_8710$class_9154;", "Lnet/minecraft/class_8710$class_9154<Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2350;Lnet/minecraft/class_1268;)V", null, null);
methodVisitor.visitParameter("parentPos", 0);
methodVisitor.visitParameter("childPos", 0);
methodVisitor.visitParameter("parentFacing", 0);
methodVisitor.visitParameter("childFacing", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("parentPos", "Lnet/minecraft/class_2338;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("childPos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("parentFacing", "Lnet/minecraft/class_2350;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("childFacing", "Lnet/minecraft/class_2350;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label1, 5);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_56479", "()Lnet/minecraft/class_8710$class_9154;", "()Lnet/minecraft/class_8710$class_9154<+Lnet/minecraft/class_8710;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "handle", "(Lfoundry/veil/api/network/handler/ServerPacketContext;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "player", "()Lnet/minecraft/class_3222;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/handler/ServerPacketContext", "level", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(54, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_3222", "net/minecraft/class_1937"}, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(57, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(58, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_46558", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_46558", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "distanceSquaredWithSubLevels", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2374;Lnet/minecraft/class_2374;)D", false);
methodVisitor.visitVarInsn(DSTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(59, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimConfigService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimConfigService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimConfigService", "server", "()Ldev/simulated_team/simulated/config/server/SimServer;", true);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/config/server/SimServer", "assembly", "Ldev/simulated_team/simulated/config/server/blocks/SimAssembly;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/config/server/blocks/SimAssembly", "mergingGlueRange", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigFloat", "getF", "()F", false);
methodVisitor.visitVarInsn(FSTORE, 7);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(60, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "MERGING_GLUE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31573", "(Lnet/minecraft/class_6862;)Z", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFGT, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(61, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(62, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(63, label11);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "getContaining", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2382;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(64, label12);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "getContaining", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2382;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(65, label13);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitJumpInsn(IFNULL, label8);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitJumpInsn(IFNULL, label8);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(66, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "addMergingGlue", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;ZF)Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;", false);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(67, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitInsn(D2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "addMergingGlue", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;ZF)Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;", false);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(68, label16);
methodVisitor.visitVarInsn(ALOAD, 12);
Label label17 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label17);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitJumpInsn(IFNULL, label17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(69, label18);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3468", "field_15372", "Lnet/minecraft/class_3448;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3448", "method_14956", "(Ljava/lang/Object;)Lnet/minecraft/class_3445;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_7259", "(Lnet/minecraft/class_3445;)V", false);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(70, label19);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity", "startControlling", "(Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;)V", false);
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(72, label17);
methodVisitor.visitFrame(Opcodes.F_FULL, 13, new Object[] {"dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1937", "net/minecraft/class_1799", Opcodes.DOUBLE, Opcodes.FLOAT, "net/minecraft/class_2338", "net/minecraft/class_2338", "dev/ryanhcode/sable/sublevel/SubLevel", "dev/ryanhcode/sable/sublevel/SubLevel", "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity", "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_10124", "Lnet/minecraft/class_2248;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2248", "method_9564", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8501", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z", false);
methodVisitor.visitInsn(POP);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(73, label20);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_10124", "Lnet/minecraft/class_2248;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2248", "method_9564", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8501", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(77, label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "foundry/veil/api/network/handler/ServerPacketContext", "net/minecraft/class_3222", "net/minecraft/class_1937", "net/minecraft/class_1799", Opcodes.DOUBLE, Opcodes.FLOAT}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLocalVariable("controller", "Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;", null, label15, label8, 12);
methodVisitor.visitLocalVariable("partner", "Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;", null, label16, label8, 13);
methodVisitor.visitLocalVariable("parentRelative", "Lnet/minecraft/class_2338;", null, label10, label8, 8);
methodVisitor.visitLocalVariable("childRelative", "Lnet/minecraft/class_2338;", null, label11, label8, 9);
methodVisitor.visitLocalVariable("parentSubLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label12, label8, 10);
methodVisitor.visitLocalVariable("childSubLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label13, label8, 11);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label21, 0);
methodVisitor.visitLocalVariable("ctx", "Lfoundry/veil/api/network/handler/ServerPacketContext;", null, label0, label21, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label1, label21, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label2, label21, 3);
methodVisitor.visitLocalVariable("glue", "Lnet/minecraft/class_1799;", null, label5, label21, 4);
methodVisitor.visitLocalVariable("distanceSquared", "D", null, label6, label21, 5);
methodVisitor.visitLocalVariable("mergingGlueRange", "F", null, label7, label21, 7);
methodVisitor.visitMaxs(8, 14);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "addMergingGlue", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;ZF)Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("placedPos", 0);
methodVisitor.visitParameter("childPos", 0);
methodVisitor.visitParameter("facing", 0);
methodVisitor.visitParameter("controller", 0);
methodVisitor.visitParameter("distance", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "MERGING_GLUE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "getDefaultState", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(81, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8501", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(82, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(83, label4);
methodVisitor.visitVarInsn(ALOAD, 8);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(84, label6);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(87, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_2680", "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity", "setPartnerPos", "(Lnet/minecraft/class_2338;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(88, label7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity", "notifyUpdate", "()V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(89, label8);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(91, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("parentSpring", "Ldev/simulated_team/simulated/content/blocks/merging_glue/MergingGlueBlockEntity;", null, label4, label2, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("placedPos", "Lnet/minecraft/class_2338;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("childPos", "Lnet/minecraft/class_2338;", null, label0, label9, 3);
methodVisitor.visitLocalVariable("facing", "Lnet/minecraft/class_2350;", null, label0, label9, 4);
methodVisitor.visitLocalVariable("controller", "Z", null, label0, label9, 5);
methodVisitor.visitLocalVariable("distance", "F", null, label0, label9, 6);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label1, label9, 7);
methodVisitor.visitMaxs(5, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;"), "parentPos;childPos;parentFacing;childFacing;hand", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "Lnet/minecraft/class_1268;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;"), "parentPos;childPos;parentFacing;childFacing;hand", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "Lnet/minecraft/class_1268;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;"), "parentPos;childPos;parentFacing;childFacing;hand", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "Lnet/minecraft/class_2338;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "Lnet/minecraft/class_1268;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "parentPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "childPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "parentFacing", "()Lnet/minecraft/class_2350;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "Lnet/minecraft/class_2350;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "childFacing", "()Lnet/minecraft/class_2350;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "Lnet/minecraft/class_2350;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hand", "()Lnet/minecraft/class_1268;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "Lnet/minecraft/class_1268;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ljava/lang/Integer;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, null);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitParameter("parentPos", 0);
methodVisitor.visitParameter("childPos", 0);
methodVisitor.visitParameter("parentFacing", 0);
methodVisitor.visitParameter("childFacing", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1268", "field_5808", "Lnet/minecraft/class_1268;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"java/lang/Integer", "net/minecraft/class_2338", "net/minecraft/class_2338", "net/minecraft/class_2350", "net/minecraft/class_2350"}, 6, new Object[] {label0, label0, "net/minecraft/class_2338", "net/minecraft/class_2338", "net/minecraft/class_2350", "net/minecraft/class_2350"});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1268", "field_5810", "Lnet/minecraft/class_1268;");
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"java/lang/Integer", "net/minecraft/class_2338", "net/minecraft/class_2338", "net/minecraft/class_2350", "net/minecraft/class_2350"}, 7, new Object[] {label0, label0, "net/minecraft/class_2338", "net/minecraft/class_2338", "net/minecraft/class_2350", "net/minecraft/class_2350", "net/minecraft/class_1268"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "<init>", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2350;Lnet/minecraft/class_1268;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(41, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("hand", "Ljava/lang/Integer;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("parentPos", "Lnet/minecraft/class_2338;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("childPos", "Lnet/minecraft/class_2338;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("parentFacing", "Lnet/minecraft/class_2350;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("childFacing", "Lnet/minecraft/class_2350;", null, label0, label5, 4);
methodVisitor.visitMaxs(7, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Ljava/lang/Integer;", null, null);
methodVisitor.visitParameter("packet", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "hand", "()Lnet/minecraft/class_1268;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1268", "ordinal", "()I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("packet", "Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_8710$class_9154");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("place_merging_glue");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_8710$class_9154", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "TYPE", "Lnet/minecraft/class_8710$class_9154;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_49675", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "lambda$static$0", "(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Ljava/lang/Integer;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Ljava/lang/Integer;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentPos", "()Lnet/minecraft/class_2338;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Lnet/minecraft/class_2338;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_48404", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childPos", "()Lnet/minecraft/class_2338;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Lnet/minecraft/class_2338;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_48450", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "parentFacing", "()Lnet/minecraft/class_2350;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Lnet/minecraft/class_2350;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_48450", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "childFacing", "()Lnet/minecraft/class_2350;", false), Type.getType("(Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;)Lnet/minecraft/class_2350;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function5;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "lambda$static$1", "(Ljava/lang/Integer;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;", false), Type.getType("(Ljava/lang/Integer;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/network/packets/PlaceMergingGluePacket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56906", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lcom/mojang/datafixers/util/Function5;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/network/packets/PlaceMergingGluePacket", "CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(11, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
