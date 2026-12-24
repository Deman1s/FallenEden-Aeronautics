package asm.dev.simulated_team.simulated.content.blocks.redstone.linked_typewriter;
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
public class LinkedTypewriterEntries$KeyboardEntryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", null, "java/lang/Object", new String[] { "com/simibubi/create/content/redstone/link/IRedstoneLinkable" });

classWriter.visitSource("LinkedTypewriterEntries.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries");

classWriter.visitInnerClass("com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler", "Frequency", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries", "KeyboardEntry", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "com/mojang/serialization/codecs/RecordCodecBuilder", "Instance", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/mojang/datafixers/Products$P3", "com/mojang/datafixers/Products", "P3", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/Codec;", "Lcom/mojang/serialization/Codec<Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STREAM_CODEC", "Lnet/minecraft/class_9139;", "Lnet/minecraft/class_9139<Lnet/minecraft/class_9129;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "glfwKeyCode", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "currentlyActive", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "pos", "Lnet/minecraft/class_2338;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;ILnet/minecraft/class_2338;)V", null, null);
methodVisitor.visitParameter("first", 0);
methodVisitor.visitParameter("second", 0);
methodVisitor.visitParameter("constant", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(187, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(188, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(189, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "EMPTY", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(192, label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", Opcodes.INTEGER, "net/minecraft/class_2338"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(193, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "EMPTY", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(196, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(197, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(198, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "currentlyActive", "Z");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(199, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "pos", "Lnet/minecraft/class_2338;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(200, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "glfwKeyCode", "I");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(201, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label0, label11, 2);
methodVisitor.visitLocalVariable("constant", "I", null, label0, label11, 3);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label11, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;I)V", null, null);
methodVisitor.visitParameter("first", 0);
methodVisitor.visitParameter("second", 0);
methodVisitor.visitParameter("constant", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(204, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "<init>", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;ILnet/minecraft/class_2338;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(205, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("constant", "I", null, label0, label2, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "createFromCodec", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;I)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, null);
methodVisitor.visitParameter("first", 0);
methodVisitor.visitParameter("second", 0);
methodVisitor.visitParameter("glfwKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(208, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "of", "(Lnet/minecraft/class_1799;)Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(209, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "of", "(Lnet/minecraft/class_1799;)Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(210, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "<init>", "(Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;I)V", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("first", "Lnet/minecraft/class_1799;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("second", "Lnet/minecraft/class_1799;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("glfwKey", "I", null, label0, label3, 2);
methodVisitor.visitLocalVariable("firstFreq", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label1, label3, 3);
methodVisitor.visitLocalVariable("secondFreq", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, label2, label3, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "mapItem", "(Lnet/minecraft/class_1792;)Ljava/util/Optional;", "(Lnet/minecraft/class_1792;)Ljava/util/Optional<Lnet/minecraft/class_1792;>;", null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(214, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8162", "Lnet/minecraft/class_1792;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "empty", "()Ljava/util/Optional;", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "of", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/util/Optional"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1792;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "mapOptional", "(Ljava/util/Optional;)Lnet/minecraft/class_1792;", "(Ljava/util/Optional<Lnet/minecraft/class_1792;>;)Lnet/minecraft/class_1792;", null);
methodVisitor.visitParameter("optional", 0);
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
methodVisitor.visitLineNumber(219, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8162", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "orElse", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1792");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("optional", "Ljava/util/Optional;", "Ljava/util/Optional<Lnet/minecraft/class_1792;>;", label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "activate", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(223, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "currentlyActive", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(224, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "deactivate", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(227, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "currentlyActive", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(228, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAsCouple", "()Lnet/createmod/catnip/data/Couple;", "()Lnet/createmod/catnip/data/Couple<Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(231, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/data/Couple", "create", "(Ljava/lang/Object;Ljava/lang/Object;)Lnet/createmod/catnip/data/Couple;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getGLFWKeyCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(235, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "glfwKeyCode", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getFirst", "()Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(239, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "first", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getFirstAsItemStack", "()Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(243, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getFirst", "()Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "getStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "getFirstItem", "()Lnet/minecraft/class_1792;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(247, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getFirstAsItemStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSecond", "()Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(251, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "second", "Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSecondAsItemStack", "()Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(255, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getSecond", "()Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency", "getStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "getSecondItem", "()Lnet/minecraft/class_1792;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(259, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getSecondAsItemStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getTransmittedStrength", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(263, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "isAlive", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitIntInsn(BIPUSH, 15);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setReceivedStrength", "(I)V", null, null);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(267, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("i", "I", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isListening", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(270, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isAlive", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(274, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "currentlyActive", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getNetworkKey", "()Lnet/createmod/catnip/data/Couple;", "()Lnet/createmod/catnip/data/Couple<Lcom/simibubi/create/content/redstone/link/RedstoneLinkNetworkHandler$Frequency;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(278, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getAsCouple", "()Lnet/createmod/catnip/data/Couple;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLocation", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(282, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "pos", "Lnet/minecraft/class_2338;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setLocation", "(Lnet/minecraft/class_2338;)V", null, null);
methodVisitor.visitParameter("newPos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(286, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "pos", "Lnet/minecraft/class_2338;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(287, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("newPos", "Lnet/minecraft/class_2338;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", null, null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_49266", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("FirstItem");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(166, label1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "fieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getFirstAsItemStack", "()Lnet/minecraft/class_1799;", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;)Lnet/minecraft/class_1799;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_49266", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitLdcInsn("SecondItem");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(167, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/Codec", "fieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getSecondAsItemStack", "()Lnet/minecraft/class_1799;", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;)Lnet/minecraft/class_1799;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/mojang/serialization/Codec", "INT", "Lcom/mojang/serialization/codecs/PrimitiveCodec;");
methodVisitor.visitLdcInsn("GLFWKey");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(168, label3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/mojang/serialization/codecs/PrimitiveCodec", "fieldOf", "(Ljava/lang/String;)Lcom/mojang/serialization/MapCodec;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getGLFWKeyCode", "()I", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;)Ljava/lang/Integer;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/MapCodec", "forGetter", "(Ljava/util/function/Function;)Lcom/mojang/serialization/codecs/RecordCodecBuilder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(165, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/serialization/codecs/RecordCodecBuilder$Instance", "group", "(Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;Lcom/mojang/datafixers/kinds/App;)Lcom/mojang/datafixers/Products$P3;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function3;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "createFromCodec", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;I)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", false), Type.getType("(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;Ljava/lang/Integer;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(170, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/mojang/datafixers/Products$P3", "apply", "(Lcom/mojang/datafixers/kinds/Applicative;Lcom/mojang/datafixers/util/Function3;)Lcom/mojang/datafixers/kinds/App;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(165, label6);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("instance", "Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;", null, label0, label7, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(164, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "lambda$static$0", "(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;", false), Type.getType("(Lcom/mojang/serialization/codecs/RecordCodecBuilder$Instance;)Lcom/mojang/datafixers/kinds/App;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/serialization/codecs/RecordCodecBuilder", "create", "(Ljava/util/function/Function;)Lcom/mojang/serialization/Codec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "CODEC", "Lcom/mojang/serialization/Codec;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(172, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_49268", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getFirstAsItemStack", "()Lnet/minecraft/class_1799;", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;)Lnet/minecraft/class_1799;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1799", "field_49268", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getSecondAsItemStack", "()Lnet/minecraft/class_1799;", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;)Lnet/minecraft/class_1799;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9135", "field_49675", "Lnet/minecraft/class_9139;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "getGLFWKeyCode", "()I", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;)Ljava/lang/Integer;")});
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/mojang/datafixers/util/Function3;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "createFromCodec", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;I)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;", false), Type.getType("(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;Ljava/lang/Integer;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9139", "method_56436", "(Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lnet/minecraft/class_9139;Ljava/util/function/Function;Lcom/mojang/datafixers/util/Function3;)Lnet/minecraft/class_9139;", true);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterEntries$KeyboardEntry", "STREAM_CODEC", "Lnet/minecraft/class_9139;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
