package asm.dev.simulated_team.simulated.content.entities.honey_glue;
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
public class HoneyGlueEntityDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", null, "net/minecraft/class_1297", new String[] { "com/simibubi/create/api/schematic/requirement/SpecialEntityItemRequirement" });

classWriter.visitSource("HoneyGlueEntity.java", null);

classWriter.visitInnerClass("foundry/veil/api/network/VeilPacketManager$PacketSink", "foundry/veil/api/network/VeilPacketManager", "PacketSink", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2352", "net/minecraft/class_2350", "class_2352", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType", "com/simibubi/create/content/schematics/requirement/ItemRequirement", "ItemUseType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_2945$class_9222", "net/minecraft/class_2945", "class_9222", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "blockMin", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "blockMax", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
part15(classWriter);
part16(classWriter);
part17(classWriter);
part18(classWriter);
part19(classWriter);
part20(classWriter);
part21(classWriter);
part22(classWriter);
part23(classWriter);
part24(classWriter);
part25(classWriter);
part26(classWriter);
part27(classWriter);
part28(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "create", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", "(Lnet/minecraft/class_1299<*>;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null);
methodVisitor.visitParameter("entityType", 0);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "<init>", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("entityType", "Lnet/minecraft/class_1299;", "Lnet/minecraft/class_1299<*>;", label0, label1, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)V", "(Lnet/minecraft/class_1299<*>;Lnet/minecraft/class_1937;)V", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1297", "<init>", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMin", "Lnet/minecraft/class_2338;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(48, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMax", "Lnet/minecraft/class_2338;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(56, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_5960", "Z");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(57, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_1299;", "Lnet/minecraft/class_1299<*>;", label0, label5, 1);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label5, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_5693", "(Lnet/minecraft/class_2945$class_9222;)V", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_2945$class_9222;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_238;)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("boundingBox", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(63, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/EntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/EntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1299");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "<init>", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(64, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5857", "(Lnet/minecraft/class_238;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(65, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "resetPositionToBounds", "()V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(66, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBoundsAndSync", "(Lnet/minecraft/class_238;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(67, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("boundingBox", "Lnet/minecraft/class_238;", null, label0, label5, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5773", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_36455", "()F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_6004", "F");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(71, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_36454", "()F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_5982", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(72, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_5973", "F");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_6039", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(73, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_23317", "()D", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_6014", "D");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(74, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_23318", "()D", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_6036", "D");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(75, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_23321", "()D", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "field_5969", "D");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(76, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(77, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "updateClientBounds", "()V", false);
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(78, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_17939", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.8999999761581421"));
methodVisitor.visitInsn(DCMPG);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFLT, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_17940", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.8999999761581421"));
methodVisitor.visitInsn(DCMPG);
methodVisitor.visitJumpInsn(IFLT, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_17941", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.8999999761581421"));
methodVisitor.visitInsn(DCMPG);
methodVisitor.visitJumpInsn(IFGE, label9);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(79, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/Simulated", "LOGGER", "Lorg/slf4j/Logger;");
methodVisitor.visitLdcInsn("Removing {} ({}) due to invalid bounds!");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5667", "()Ljava/util/UUID;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "builder", "()Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5477", "()Lnet/minecraft/class_2561;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "add", "(Lnet/minecraft/class_2561;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "string", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/slf4j/Logger", "warn", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", true);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(80, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_31472", "()V", false);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(82, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label12, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5837", "(Lnet/minecraft/class_3222;)V", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1297", "method_5837", "(Lnet/minecraft/class_3222;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(91, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "player", "(Lnet/minecraft/class_3222;)Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", true);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_8710");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(92, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5628", "()I", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "<init>", "(Lnet/minecraft/class_238;ILjava/util/UUID;)V", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager$PacketSink", "sendPacket", "([Lnet/minecraft/class_8710;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(93, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label0, label4, 1);
methodVisitor.visitMaxs(9, 2);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "updateClientBounds", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMin", "Lnet/minecraft/class_2338;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMax", "Lnet/minecraft/class_2338;");
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(97, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_238");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMin", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMax", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_238", "<init>", "(Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5857", "(Lnet/minecraft/class_238;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(99, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label3, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "resetPositionToBounds", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(103, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_1005", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1322", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_1005", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_23327", "(DDD)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(104, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label1, label3, 1);
methodVisitor.visitMaxs(7, 2);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "spawnParticles", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1323", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1322", "D");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1321", "D");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(109, label2);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_17939", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_17940", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_17941", "()D", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(110, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_3218");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3218");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(112, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/data/Iterate", "axes", "[Lnet/minecraft/class_2350$class_2351;");
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 6);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 7);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitJumpInsn(IF_ICMPGE, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(113, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2352", "field_11056", "Lnet/minecraft/class_2350$class_2352;");
methodVisitor.visitVarInsn(ASTORE, 9);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(114, label8);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350$class_2351", "method_10172", "(DDD)D", false);
methodVisitor.visitVarInsn(DSTORE, 10);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(115, label9);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2350", "method_10169", "(Lnet/minecraft/class_2350$class_2351;Lnet/minecraft/class_2350$class_2352;)Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(117, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/data/Iterate", "axes", "[Lnet/minecraft/class_2350$class_2351;");
methodVisitor.visitVarInsn(ASTORE, 13);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 14);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 15);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 15, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", "net/minecraft/class_2350$class_2352", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 14);
Label label12 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label12);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 16);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(118, label13);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitVarInsn(ALOAD, 8);
Label label14 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label14);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(119, label15);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350$class_2351", "method_10172", "(DDD)D", false);
methodVisitor.visitVarInsn(DSTORE, 17);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(120, label16);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2350", "method_10169", "(Lnet/minecraft/class_2350$class_2351;Lnet/minecraft/class_2350$class_2352;)Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 19);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(122, label17);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/data/Iterate", "axes", "[Lnet/minecraft/class_2350$class_2351;");
methodVisitor.visitVarInsn(ASTORE, 20);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 21);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 22);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitFrame(Opcodes.F_FULL, 21, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", "net/minecraft/class_2350$class_2352", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 22);
methodVisitor.visitVarInsn(ILOAD, 21);
Label label19 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label19);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitVarInsn(ILOAD, 22);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 23);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(123, label20);
methodVisitor.visitVarInsn(ALOAD, 23);
methodVisitor.visitVarInsn(ALOAD, 16);
Label label21 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label21);
methodVisitor.visitVarInsn(ALOAD, 23);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitJumpInsn(IF_ACMPEQ, label21);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(124, label22);
methodVisitor.visitVarInsn(ALOAD, 23);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350$class_2351", "method_10172", "(DDD)D", false);
methodVisitor.visitVarInsn(DSTORE, 24);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(125, label23);
methodVisitor.visitVarInsn(ALOAD, 23);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2350", "method_10169", "(Lnet/minecraft/class_2350$class_2351;Lnet/minecraft/class_2350$class_2352;)Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 26);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(127, label24);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 27);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitFrame(Opcodes.F_FULL, 25, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", "net/minecraft/class_2350$class_2352", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 27);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(DLOAD, 10);
methodVisitor.visitLdcInsn(Double.valueOf("2.0"));
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DCMPG);
Label label26 = new Label();
methodVisitor.visitJumpInsn(IFGT, label26);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(128, label27);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/data/Iterate", "zeroAndOne", "[I");
methodVisitor.visitVarInsn(ASTORE, 28);
methodVisitor.visitVarInsn(ALOAD, 28);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 29);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 30);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[I", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 30);
methodVisitor.visitVarInsn(ILOAD, 29);
Label label29 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label29);
methodVisitor.visitVarInsn(ALOAD, 28);
methodVisitor.visitVarInsn(ILOAD, 30);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ISTORE, 31);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(129, label30);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/data/Iterate", "zeroAndOne", "[I");
methodVisitor.visitVarInsn(ASTORE, 32);
methodVisitor.visitVarInsn(ALOAD, 32);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 33);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 34);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitFrame(Opcodes.F_FULL, 32, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", "net/minecraft/class_2350$class_2352", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", Opcodes.INTEGER, "[I", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, "[I", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 34);
methodVisitor.visitVarInsn(ILOAD, 33);
Label label32 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label32);
methodVisitor.visitVarInsn(ALOAD, 32);
methodVisitor.visitVarInsn(ILOAD, 34);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ISTORE, 35);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(130, label33);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitVarInsn(ILOAD, 27);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1019", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 19);
methodVisitor.visitVarInsn(DLOAD, 17);
methodVisitor.visitVarInsn(ILOAD, 31);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1019", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 26);
methodVisitor.visitVarInsn(DLOAD, 24);
methodVisitor.visitVarInsn(ILOAD, 35);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1019", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 36);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(131, label34);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_2392");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2398", "field_11218", "Lnet/minecraft/class_2396;");
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_1799");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_21211", "Lnet/minecraft/class_2248;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1799", "<init>", "(Lnet/minecraft/class_1935;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2392", "<init>", "(Lnet/minecraft/class_2396;Lnet/minecraft/class_1799;)V", false);
methodVisitor.visitVarInsn(ALOAD, 36);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 36);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitVarInsn(ALOAD, 36);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_14199", "(Lnet/minecraft/class_2394;DDDIDDDD)I", false);
methodVisitor.visitInsn(POP);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(129, label35);
methodVisitor.visitIincInsn(34, 1);
methodVisitor.visitJumpInsn(GOTO, label31);
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(128, label32);
methodVisitor.visitFrame(Opcodes.F_FULL, 28, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", "net/minecraft/class_2350$class_2352", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2350$class_2351", Opcodes.DOUBLE, "net/minecraft/class_243", Opcodes.INTEGER, "[I", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitIincInsn(30, 1);
methodVisitor.visitJumpInsn(GOTO, label28);
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(127, label29);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitIincInsn(27, 1);
methodVisitor.visitJumpInsn(GOTO, label25);
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(137, label26);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(122, label21);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitIincInsn(22, 1);
methodVisitor.visitJumpInsn(GOTO, label18);
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(140, label19);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(117, label14);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitIincInsn(15, 1);
methodVisitor.visitJumpInsn(GOTO, label11);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(112, label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_3218", "[Lnet/minecraft/class_2350$class_2351;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitIincInsn(7, 1);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(145, label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_238", "net/minecraft/class_243", "net/minecraft/class_243"}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLocalVariable("v", "Lnet/minecraft/class_243;", null, label34, label35, 36);
methodVisitor.visitLocalVariable("o2", "I", null, label33, label35, 35);
methodVisitor.visitLocalVariable("o1", "I", null, label30, label32, 31);
methodVisitor.visitLocalVariable("i", "I", null, label25, label26, 27);
methodVisitor.visitLocalVariable("max3", "D", null, label23, label21, 24);
methodVisitor.visitLocalVariable("normal3", "Lnet/minecraft/class_243;", null, label24, label21, 26);
methodVisitor.visitLocalVariable("axis3", "Lnet/minecraft/class_2350$class_2351;", null, label20, label21, 23);
methodVisitor.visitLocalVariable("max2", "D", null, label16, label14, 17);
methodVisitor.visitLocalVariable("normal2", "Lnet/minecraft/class_243;", null, label17, label14, 19);
methodVisitor.visitLocalVariable("axis2", "Lnet/minecraft/class_2350$class_2351;", null, label13, label14, 16);
methodVisitor.visitLocalVariable("positive", "Lnet/minecraft/class_2350$class_2352;", null, label8, label12, 9);
methodVisitor.visitLocalVariable("max", "D", null, label9, label12, 10);
methodVisitor.visitLocalVariable("normal", "Lnet/minecraft/class_243;", null, label10, label12, 12);
methodVisitor.visitLocalVariable("axis", "Lnet/minecraft/class_2350$class_2351;", null, label7, label12, 8);
methodVisitor.visitLocalVariable("serverLevel", "Lnet/minecraft/class_3218;", null, label5, label4, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label36, 0);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label1, label36, 1);
methodVisitor.visitLocalVariable("origin", "Lnet/minecraft/class_243;", null, label2, label36, 2);
methodVisitor.visitLocalVariable("extents", "Lnet/minecraft/class_243;", null, label3, label36, 3);
methodVisitor.visitMaxs(17, 37);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_5638", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(148, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5832", "(Lnet/minecraft/class_2470;)F", null, null);
methodVisitor.visitParameter("transformRotation", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(152, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_19538", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("-1.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_997", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(153, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2470", "field_11463", "Lnet/minecraft/class_2470;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2470", "field_11465", "Lnet/minecraft/class_2470;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(154, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_238"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_238");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1321", "D");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1322", "D");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1323", "D");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1324", "D");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1325", "D");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1320", "D");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_238", "<init>", "(DDDDDD)V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_19538", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_997", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_238;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBoundsAndSync", "(Lnet/minecraft/class_238;)V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(157, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1297", "method_5832", "(Lnet/minecraft/class_2470;)F", false);
methodVisitor.visitInsn(FRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("transformRotation", "Lnet/minecraft/class_2470;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label1, label4, 2);
methodVisitor.visitMaxs(15, 3);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5814", "(DDD)V", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(161, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(162, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_23327", "(DDD)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(163, label2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_1005", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(164, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitInsn(DNEG);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1322", "D");
methodVisitor.visitInsn(DNEG);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitInsn(DNEG);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_989", "(DDD)Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_989", "(DDD)Lnet/minecraft/class_238;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5857", "(Lnet/minecraft/class_238;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(165, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("x", "D", null, label0, label5, 1);
methodVisitor.visitLocalVariable("y", "D", null, label0, label5, 3);
methodVisitor.visitLocalVariable("z", "D", null, label0, label5, 5);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label1, label5, 7);
methodVisitor.visitLocalVariable("center", "Lnet/minecraft/class_243;", null, label3, label5, 8);
methodVisitor.visitMaxs(8, 9);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5652", "(Lnet/minecraft/class_2487;)V", null, null);
methodVisitor.visitParameter("compound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(168, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_19538", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(169, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn(Double.valueOf("-1.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_997", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(170, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("From");
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1323", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1322", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1321", "D");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "writeNBT", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10566", "(Ljava/lang/String;Lnet/minecraft/class_2520;)Lnet/minecraft/class_2520;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(171, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("To");
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1320", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1325", "D");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_238", "field_1324", "D");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "writeNBT", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10566", "(Ljava/lang/String;Lnet/minecraft/class_2520;)Lnet/minecraft/class_2520;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(172, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("Pos");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10545", "(Ljava/lang/String;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(173, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("Pos");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "writeNBT", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10566", "(Ljava/lang/String;Lnet/minecraft/class_2520;)Lnet/minecraft/class_2520;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(175, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_243", "net/minecraft/class_238"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("compound", "Lnet/minecraft/class_2487;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("position", "Lnet/minecraft/class_243;", null, label1, label7, 2);
methodVisitor.visitLocalVariable("savedBounds", "Lnet/minecraft/class_238;", null, label2, label7, 3);
methodVisitor.visitMaxs(10, 4);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5749", "(Lnet/minecraft/class_2487;)V", null, null);
methodVisitor.visitParameter("compound", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(178, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("Pos");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10554", "(Ljava/lang/String;I)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "readNBT", "(Lnet/minecraft/class_2499;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(179, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("From");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10554", "(Ljava/lang/String;I)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "readNBT", "(Lnet/minecraft/class_2499;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(180, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("To");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10554", "(Ljava/lang/String;I)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "readNBT", "(Lnet/minecraft/class_2499;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(181, label3);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_238");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_238", "<init>", "(Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_997", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(182, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(183, label5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(184, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBounds", "(Lnet/minecraft/class_238;)V", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(186, label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_2487", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_243", "net/minecraft/class_238", "net/minecraft/class_1937"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBoundsAndSync", "(Lnet/minecraft/class_238;)V", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(188, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("compound", "Lnet/minecraft/class_2487;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_243;", null, label1, label9, 2);
methodVisitor.visitLocalVariable("from", "Lnet/minecraft/class_243;", null, label2, label9, 3);
methodVisitor.visitLocalVariable("to", "Lnet/minecraft/class_243;", null, label3, label9, 4);
methodVisitor.visitLocalVariable("bb", "Lnet/minecraft/class_238;", null, label4, label9, 5);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label5, label9, 6);
methodVisitor.visitMaxs(4, 7);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5800", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_1538;)V", null, null);
methodVisitor.visitParameter("serverLevel", 0);
methodVisitor.visitParameter("lightningBolt", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(191, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("serverLevel", "Lnet/minecraft/class_3218;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("lightningBolt", "Lnet/minecraft/class_1538;", null, label0, label1, 2);
methodVisitor.visitMaxs(0, 3);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_23320", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(194, label0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setBoundsAndSync", "(Lnet/minecraft/class_238;)V", null, null);
methodVisitor.visitParameter("bounds", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(198, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(199, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(200, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBounds", "(Lnet/minecraft/class_238;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(201, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "syncBounds", "(Lnet/minecraft/class_1657;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(203, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1937"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("bounds", "Lnet/minecraft/class_238;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label5, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setBoundsAndSync", "(Lnet/minecraft/class_238;Lnet/minecraft/class_1657;)V", null, null);
methodVisitor.visitParameter("bounds", 0);
methodVisitor.visitParameter("player", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(206, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(207, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(208, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "setBounds", "(Lnet/minecraft/class_238;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(209, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "syncBounds", "(Lnet/minecraft/class_1657;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(211, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1937"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("bounds", "Lnet/minecraft/class_238;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label5, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "syncBounds", "(Lnet/minecraft/class_1657;)V", null, null);
methodVisitor.visitParameter("player", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(214, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "tracking", "(Lnet/minecraft/class_1297;)Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", true);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_8710");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(215, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5628", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5667", "()Ljava/util/UUID;", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_1657"}, 8, new Object[] {"foundry/veil/api/network/VeilPacketManager$PacketSink", "[Lnet/minecraft/class_8710;", "[Lnet/minecraft/class_8710;", Opcodes.INTEGER, label1, label1, "net/minecraft/class_238", Opcodes.INTEGER});
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "net/minecraft/class_1657"}, 9, new Object[] {"foundry/veil/api/network/VeilPacketManager$PacketSink", "[Lnet/minecraft/class_8710;", "[Lnet/minecraft/class_8710;", Opcodes.INTEGER, label1, label1, "net/minecraft/class_238", Opcodes.INTEGER, "java/util/UUID"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/honey_glue/HoneyGlueSyncBoundsPacket", "<init>", "(Lnet/minecraft/class_238;ILjava/util/UUID;)V", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager$PacketSink", "sendPacket", "([Lnet/minecraft/class_8710;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(216, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label6, 1);
methodVisitor.visitMaxs(9, 2);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setBounds", "(Lnet/minecraft/class_238;)V", null, null);
methodVisitor.visitParameter("bounds", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(219, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5857", "(Lnet/minecraft/class_238;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(220, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "resetPositionToBounds", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(221, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_61125", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2338", "method_49638", "(Lnet/minecraft/class_2374;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMin", "Lnet/minecraft/class_2338;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(222, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_61126", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2338", "method_49638", "(Lnet/minecraft/class_2374;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "blockMax", "Lnet/minecraft/class_2338;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(223, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("bounds", "Lnet/minecraft/class_238;", null, label0, label5, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5784", "(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V", null, null);
methodVisitor.visitParameter("typeIn", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(226, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5805", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1027", "()D", false);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(227, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_31472", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(229, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("typeIn", "Lnet/minecraft/class_1313;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_243;", null, label0, label3, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5688", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(232, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_18382", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(236, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(0, 1);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5643", "(Lnet/minecraft/class_1282;F)Z", null, null);
methodVisitor.visitParameter("source", 0);
methodVisitor.visitParameter("amount", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(239, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("source", "Lnet/minecraft/class_1282;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("amount", "F", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part24(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRequiredItems", "()Lcom/simibubi/create/content/schematics/requirement/ItemRequirement;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(243, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/schematics/requirement/ItemRequirement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType", "DAMAGE", "Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/schematics/requirement/ItemRequirement", "<init>", "(Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;Lnet/minecraft/class_1792;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5696", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(247, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part26(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "contains", "(Lnet/minecraft/class_2338;)Z", null, null);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(251, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "method_5829", "()Lnet/minecraft/class_238;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24953", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_1006", "(Lnet/minecraft/class_243;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part27(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_5657", "()Lnet/minecraft/class_3619;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(255, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3619", "field_15975", "Lnet/minecraft/class_3619;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part28(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_18377", "(Lnet/minecraft/class_4050;)Lnet/minecraft/class_4048;", null, null);
methodVisitor.visitParameter("pose", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(260, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1297", "method_18377", "(Lnet/minecraft/class_4050;)Lnet/minecraft/class_4048;", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4048", "method_55685", "(F)Lnet/minecraft/class_4048;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pose", "Lnet/minecraft/class_4050;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}
}
