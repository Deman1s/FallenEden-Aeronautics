package asm.dev.simulated_team.simulated.content.blocks.nav_table;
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
public class NavTableBlockDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "Lnet/minecraft/class_2318;Lcom/simibubi/create/foundation/block/IBE<Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;>;Lcom/simibubi/create/content/equipment/wrench/IWrenchable;Ldev/simulated_team/simulated/multiloader/CommonRedstoneBlock;Lcom/simibubi/create/api/schematic/requirement/SpecialBlockItemRequirement;", "net/minecraft/class_2318", new String[] { "com/simibubi/create/foundation/block/IBE", "com/simibubi/create/content/equipment/wrench/IWrenchable", "dev/simulated_team/simulated/multiloader/CommonRedstoneBlock", "com/simibubi/create/api/schematic/requirement/SpecialBlockItemRequirement" });

classWriter.visitSource("NavTableBlock.java", null);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2689$class_2690", "net/minecraft/class_2689", "class_2690", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("com/simibubi/create/content/schematics/requirement/ItemRequirement$StackRequirement", "com/simibubi/create/content/schematics/requirement/ItemRequirement", "StackRequirement", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType", "com/simibubi/create/content/schematics/requirement/ItemRequirement", "ItemUseType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/simibubi/create/content/schematics/requirement/ItemRequirement$StrictNbtStackRequirement", "com/simibubi/create/content/schematics/requirement/ItemRequirement", "StrictNbtStackRequirement", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/MapCodec;", "Lcom/mojang/serialization/MapCodec<Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;>;", null);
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
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", null, null);
methodVisitor.visitParameter("pProperties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2318", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(49, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("pProperties", "Lnet/minecraft/class_4970$class_2251;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_53969", "()Lcom/mojang/serialization/MapCodec;", "()Lcom/mojang/serialization/MapCodec<+Lnet/minecraft/class_2318;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "CODEC", "Lcom/mojang/serialization/MapCodec;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", "(Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;)V", null);
methodVisitor.visitParameter("pBuilder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_2769");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2689$class_2690", "method_11667", "([Lnet/minecraft/class_2769;)Lnet/minecraft/class_2689$class_2690;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2318", "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("pBuilder", "Lnet/minecraft/class_2689$class_2690;", "Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;", label0, label2, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8038", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(61, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2318", "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("clickedFace", "Lnet/minecraft/class_2350;", null, label1, label2, 2);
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
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", null, null);
methodVisitor.visitParameter("itemStack", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("blockPos", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("interactionHand", 0);
methodVisitor.visitParameter("blockHitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8608", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "canSwitchStacks", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(68, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9062", "field_47728", "Lnet/minecraft/class_9062;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(70, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "switchStacks", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(71, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9062", "field_47729", "Lnet/minecraft/class_9062;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(72, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2318", "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(70, label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_9062"});
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("itemStack", "Lnet/minecraft/class_1799;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("blockPos", "Lnet/minecraft/class_2338;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label6, 5);
methodVisitor.visitLocalVariable("interactionHand", "Lnet/minecraft/class_1268;", null, label0, label6, 6);
methodVisitor.visitLocalVariable("blockHitResult", "Lnet/minecraft/class_3965;", null, label0, label6, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "canSwitchStacks", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Z", null, null);
methodVisitor.visitParameter("heldStack", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(78, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ICONST_0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimDataComponents", "TARGET", "Lnet/minecraft/class_9331;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57826", "(Lnet/minecraft/class_9331;)Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "getHeldItem", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("heldStack", "Lnet/minecraft/class_1799;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("blockEntity", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label1, label6, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "switchStacks", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Z", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(83, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5998", "(Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(84, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget", "ofStack", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(85, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
methodVisitor.visitVarInsn(ALOAD, 7);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(86, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {Opcodes.INTEGER, "net/minecraft/class_1799", "dev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1657;Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "lambda$switchStacks$0", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1657;Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;)V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(123, label6);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ISTORE, 5);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(126, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(IRETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label7, 4);
methodVisitor.visitLocalVariable("passed", "Z", null, label1, label7, 5);
methodVisitor.visitLocalVariable("heldItem", "Lnet/minecraft/class_1799;", null, label2, label7, 6);
methodVisitor.visitLocalVariable("newTarget", "Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;", null, label3, label7, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9524", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)I", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "getBlockEntity", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(131, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitJumpInsn(IF_ACMPEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "getRedstoneStrength", "(Lnet/minecraft/class_2350;)I", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label4, 4);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label1, label4, 5);
methodVisitor.visitMaxs(3, 6);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9603", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)I", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(135, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(136, label2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(138, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350$class_2351", "method_10179", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitJumpInsn(IF_ACMPNE, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "method_9524", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)I", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label5, 4);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "commonCheckWeakPower", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_8235;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("side", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(144, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_8235;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("side", "Lnet/minecraft/class_2350;", null, label0, label1, 4);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "commonConnectRedstone", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("direction", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitInsn(ICONST_0);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label4, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9506", "(Lnet/minecraft/class_2680;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9536", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("newState", 0);
methodVisitor.visitParameter("movedByPiston", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(157, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "dropHeldItem", "()V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(158, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/block/IBE", "onRemove", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(159, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label0, label3, 4);
methodVisitor.visitLocalVariable("movedByPiston", "Z", null, label0, label3, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9530", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_3726;)Lnet/minecraft/class_265;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(162, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockShapes", "NAV_TABLE", "Lnet/createmod/catnip/math/VoxelShaper;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/math/VoxelShaper", "get", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_265;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_3726;", null, label0, label1, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityType", "()Lnet/minecraft/class_2591;", "()Lnet/minecraft/class_2591<+Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(170, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockEntityTypes", "NAVIGATION_TABLE", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRequiredItems", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_2586;)Lcom/simibubi/create/content/schematics/requirement/ItemRequirement;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("blockEntity", 0);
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
methodVisitor.visitLineNumber(174, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "NAVIGATION_TABLE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "asStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(175, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(176, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "getHeldItem", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(177, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(178, label5);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/schematics/requirement/ItemRequirement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/schematics/requirement/ItemRequirement$StackRequirement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType", "CONSUME", "Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/schematics/requirement/ItemRequirement$StackRequirement", "<init>", "(Lnet/minecraft/class_1799;Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;)V", false);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/schematics/requirement/ItemRequirement$StrictNbtStackRequirement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType", "CONSUME", "Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/schematics/requirement/ItemRequirement$StrictNbtStackRequirement", "<init>", "(Lnet/minecraft/class_1799;Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(179, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/List", "of", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/schematics/requirement/ItemRequirement", "<init>", "(Ljava/util/List;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(178, label7);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(184, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1799"}, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/schematics/requirement/ItemRequirement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType", "CONSUME", "Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/schematics/requirement/ItemRequirement", "<init>", "(Lcom/simibubi/create/content/schematics/requirement/ItemRequirement$ItemUseType;Lnet/minecraft/class_1799;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("heldItem", "Lnet/minecraft/class_1799;", null, label4, label2, 5);
methodVisitor.visitLocalVariable("ntbe", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label3, label2, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("blockEntity", "Lnet/minecraft/class_2586;", null, label0, label8, 2);
methodVisitor.visitLocalVariable("tableStack", "Lnet/minecraft/class_1799;", null, label1, label8, 3);
methodVisitor.visitMaxs(7, 6);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$switchStacks$0", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1657;Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;)V", null, null);
methodVisitor.visitParameter("heldItem", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("newTarget", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("nav", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "inventory", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableInventory;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableInventory", "slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(88, label1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "getStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7972", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(89, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_46651", "(I)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(90, label3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(91, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "getNavTableItem", "()Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(92, label6);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitJumpInsn(IFNULL, label4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(93, label7);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget", "onExtract", "(Lnet/minecraft/class_1799;Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;Lnet/minecraft/class_1657;)V", true);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(97, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "net/minecraft/class_1799", "net/minecraft/class_1799"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(98, label9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget", "onInsert", "(Lnet/minecraft/class_1799;Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;Lnet/minecraft/class_1657;)V", true);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(101, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "setStack", "(Lnet/minecraft/class_1799;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(102, label10);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_56992", "()Z", false);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFNE, label11);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(103, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7934", "(I)V", false);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(106, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFNE, label13);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(107, label14);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_31548", "()Lnet/minecraft/class_1661;", false);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7972", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1661", "method_7398", "(Lnet/minecraft/class_1799;)V", false);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(110, label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/multiloader/inventory/ContainerSlot", "getStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(111, label15);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "method_5431", "()V", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(112, label16);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity", "sendData", "()V", false);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(113, label17);
methodVisitor.visitLdcInsn(Float.valueOf("0.8"));
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9229", "Lnet/minecraft/class_5819;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_5819", "method_43057", "()F", true);
methodVisitor.visitLdcInsn(Float.valueOf("0.4"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(FSTORE, 10);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(114, label18);
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitVarInsn(FSTORE, 11);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(115, label19);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label20 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label20);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label20);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(116, label21);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_14667", "Lnet/minecraft/class_3414;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8396", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_3414;Lnet/minecraft/class_3419;FF)V", false);
Label label22 = new Label();
methodVisitor.visitJumpInsn(GOTO, label22);
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(117, label20);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"net/minecraft/class_1799", Opcodes.FLOAT, Opcodes.FLOAT}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label23 = new Label();
methodVisitor.visitJumpInsn(IFNE, label23);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label23);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(118, label24);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15197", "Lnet/minecraft/class_3414;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8396", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_3414;Lnet/minecraft/class_3419;FF)V", false);
methodVisitor.visitJumpInsn(GOTO, label22);
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(119, label23);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label22);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(120, label25);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_14667", "Lnet/minecraft/class_3414;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitLdcInsn(Float.valueOf("0.75"));
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8396", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;Lnet/minecraft/class_3414;Lnet/minecraft/class_3419;FF)V", false);
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(122, label22);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLocalVariable("oldTarget", "Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;", null, label6, label4, 9);
methodVisitor.visitLocalVariable("heldItem", "Lnet/minecraft/class_1799;", null, label0, label26, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label26, 1);
methodVisitor.visitLocalVariable("newTarget", "Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;", null, label0, label26, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label26, 3);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label26, 4);
methodVisitor.visitLocalVariable("nav", "Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlockEntity;", null, label0, label26, 5);
methodVisitor.visitLocalVariable("slot", "Ldev/simulated_team/simulated/multiloader/inventory/ContainerSlot;", null, label1, label26, 6);
methodVisitor.visitLocalVariable("extract", "Lnet/minecraft/class_1799;", null, label2, label26, 7);
methodVisitor.visitLocalVariable("insert", "Lnet/minecraft/class_1799;", null, label3, label26, 8);
methodVisitor.visitLocalVariable("newSlotItem", "Lnet/minecraft/class_1799;", null, label15, label26, 9);
methodVisitor.visitLocalVariable("pitch", "F", null, label18, label26, 10);
methodVisitor.visitLocalVariable("volume", "F", null, label19, label26, 11);
methodVisitor.visitMaxs(7, 12);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "method_54094", "(Ljava/util/function/Function;)Lcom/mojang/serialization/MapCodec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/nav_table/NavTableBlock", "CODEC", "Lcom/mojang/serialization/MapCodec;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}
}
