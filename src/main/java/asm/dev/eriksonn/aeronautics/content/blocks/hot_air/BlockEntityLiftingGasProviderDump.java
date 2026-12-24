package asm.dev.eriksonn.aeronautics.content.blocks.hot_air;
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
public class BlockEntityLiftingGasProviderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", null, "java/lang/Object", null);

classWriter.visitSource("BlockEntityLiftingGasProvider.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$1");

classWriter.visitNestMember("dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "ClientBalloonInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_3959$class_3960", "net/minecraft/class_3959", "class_3960", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_3959$class_242", "net/minecraft/class_3959", "class_242", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_239$class_240", "net/minecraft/class_239", "class_240", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "dev/eriksonn/aeronautics/index/AeroTags", "BlockTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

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
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getPredictedVolume", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;I)D", null, null);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("ticksSinceSync", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D");
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(DSTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "abs", "(D)D", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.01"));
methodVisitor.visitInsn(DCMPL);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFLE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(42, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(DSTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(43, label4);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(I2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "pow", "(DD)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DSUB);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(DSTORE, 2);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitInsn(DRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("r", "D", null, label4, label2, 4);
methodVisitor.visitLocalVariable("info", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("ticksSinceSync", "I", null, label0, label5, 1);
methodVisitor.visitLocalVariable("volumeInterp", "D", null, label1, label5, 2);
methodVisitor.visitMaxs(6, 6);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "barComponent", "(III)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("amount", 0);
methodVisitor.visitParameter("target", 0);
methodVisitor.visitParameter("total", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "min", "(II)I", false);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(51, label1);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(52, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43473", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(53, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1062", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "bars", "(ILnet/minecraft/class_124;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(54, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "bars", "(ILnet/minecraft/class_124;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(55, label5);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNE, label6);
methodVisitor.visitInsn(ICONST_0);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER}, 1, new Object[] {"net/minecraft/class_5250"});
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER}, 2, new Object[] {"net/minecraft/class_5250", Opcodes.INTEGER});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1065", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "bars", "(ILnet/minecraft/class_124;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1062", "Lnet/minecraft/class_124;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(56, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "bars", "(ILnet/minecraft/class_124;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(ISUB);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(57, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "bars", "(ILnet/minecraft/class_124;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(52, label10);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("amount", "I", null, label0, label11, 0);
methodVisitor.visitLocalVariable("target", "I", null, label0, label11, 1);
methodVisitor.visitLocalVariable("total", "I", null, label0, label11, 2);
methodVisitor.visitLocalVariable("lower", "I", null, label1, label11, 3);
methodVisitor.visitLocalVariable("upper", "I", null, label2, label11, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "bars", "(ILnet/minecraft/class_124;)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("count", 0);
methodVisitor.visitParameter("format", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitIntInsn(BIPUSH, 124);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "joptsimple/internal/Strings", "repeat", "(CI)Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43470", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("count", "I", null, label0, label1, 0);
methodVisitor.visitLocalVariable("format", "Lnet/minecraft/class_124;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRaycastedPosition", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("rayStart", 0);
methodVisitor.visitParameter("rayEnd", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(65, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_3959");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3959$class_3960", "field_17558", "Lnet/minecraft/class_3959$class_3960;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3959$class_242", "field_1348", "Lnet/minecraft/class_3959$class_242;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3726", "method_16194", "()Lnet/minecraft/class_3726;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_3959", "<init>", "(Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_3726;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_17742", "(Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(66, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17777", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(67, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17783", "()Lnet/minecraft/class_239$class_240;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_239$class_240", "field_1333", "Lnet/minecraft/class_239$class_240;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8320", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$BlockTags", "AIRTIGHT", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26164", "(Lnet/minecraft/class_6862;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3965", "method_17780", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_3965", "net/minecraft/class_2338"}, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2338"});
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("rayStart", "Lnet/minecraft/class_243;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("rayEnd", "Lnet/minecraft/class_243;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("clip", "Lnet/minecraft/class_3965;", null, label1, label5, 4);
methodVisitor.visitLocalVariable("hitBlockPos", "Lnet/minecraft/class_2338;", null, label2, label5, 5);
methodVisitor.visitMaxs(8, 6);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", null, null);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "setBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;)V", null, null);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tryJoinBalloon", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(76, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getCastPosition", "()Lnet/minecraft/class_2338;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(77, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(78, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getLevel", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "getBalloon", "(Lnet/minecraft/class_2338;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(79, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(80, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "addHeater", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(81, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "setBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;)V", true);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(85, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("existingBalloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", null, label5, label1, 2);
methodVisitor.visitLocalVariable("castPos", "Lnet/minecraft/class_2338;", null, label3, label1, 1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label8, 0);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tryCreateBalloon", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(89, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getLevel", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(90, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getCastPosition", "()Lnet/minecraft/class_2338;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(91, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(92, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(93, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/graph/BalloonBuilder", "attemptBuildBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;Lnet/minecraft/class_2338;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(94, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(95, label8);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label9);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(96, label10);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "getUnloadedBalloons", "()Ljava/util/Collection;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(97, label11);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Iterable", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(99, label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "net/minecraft/class_1937", "net/minecraft/class_2338", "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "java/lang/Iterable", "java/util/Iterator"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label9);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(100, label13);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(101, label14);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "getGraph", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/graph/BalloonLayerGraph;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(102, label15);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon", "controllerPos", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/graph/BalloonLayerGraph", "hasBlockAt", "(Lnet/minecraft/class_2338;)Z", false);
Label label16 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(103, label17);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "loadFrom", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;)V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(104, label18);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "markDirty", "()V", false);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(105, label19);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "remove", "()V", true);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(106, label20);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(108, label16);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(111, label9);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "setBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;)V", true);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(112, label21);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "addBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(116, label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 1, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider"}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLocalVariable("unloaded", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;", null, label14, label16, 8);
methodVisitor.visitLocalVariable("graph", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/graph/BalloonLayerGraph;", null, label15, label16, 9);
methodVisitor.visitLocalVariable("unloadedBalloons", "Ljava/lang/Iterable;", "Ljava/lang/Iterable<Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;>;", label11, label9, 6);
methodVisitor.visitLocalVariable("iter", "Ljava/util/Iterator;", "Ljava/util/Iterator<Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/SavedBalloon;>;", label12, label9, 7);
methodVisitor.visitLocalVariable("serverBalloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;", null, label10, label9, 5);
methodVisitor.visitLocalVariable("newBalloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", null, label7, label1, 4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label3, label1, 1);
methodVisitor.visitLocalVariable("castPos", "Lnet/minecraft/class_2338;", null, label4, label1, 2);
methodVisitor.visitLocalVariable("balloonMap", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap;", null, label5, label1, 3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label22, 0);
methodVisitor.visitMaxs(2, 10);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "removeFromBalloon", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(119, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(120, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(121, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "removeHeater", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(122, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "isChunkUnloaded", "()Z", true);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "getHeaters", "()Ljava/util/Collection;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Collection", "isEmpty", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(123, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getLevel", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(124, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$1", "$assertionsDisabled", "Z");
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFNE, label8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IFNONNULL, label8);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(125, label8);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon", "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "net/minecraft/class_1937"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "unloadBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;)V", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(128, label5);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "setBalloon", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;)V", true);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(130, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label7, label5, 3);
methodVisitor.visitLocalVariable("serverBalloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;", null, label3, label2, 2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("balloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", null, label1, label9, 1);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "addBalloonGoggleInformation", "(Ljava/util/List;Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;ID)V", "(Ljava/util/List<Lnet/minecraft/class_2561;>;Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;ID)V", null);
methodVisitor.visitParameter("tooltip", 0);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("ticksSinceSync", 0);
methodVisitor.visitParameter("airPressure", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(135, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(136, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonVolume", "I");
methodVisitor.visitVarInsn(ISTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(137, label3);
methodVisitor.visitVarInsn(ILOAD, 6);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(138, label5);
methodVisitor.visitLdcInsn("lifting_gas.no_suitable_balloon");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1061", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(139, label6);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(142, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitLdcInsn("unit.meter_cubed");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("%.2f");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getGasOutput", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "format", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(143, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(144, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(145, label9);
methodVisitor.visitLdcInsn("lifting_gas.gas_output");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getLiftingGasType", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/lifting_gas/LiftingGasType;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/lifting_gas/LiftingGasType", "getName", "()Lnet/minecraft/class_2561;", true);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(146, label10);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "emptyLine", "(Ljava/util/List;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(147, label11);
methodVisitor.visitLdcInsn("lifting_gas.balloon");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(148, label12);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitVarInsn(ISTORE, 8);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(149, label13);
methodVisitor.visitLdcInsn(Double.valueOf("30.0"));
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "ceil", "(D)D", false);
methodVisitor.visitInsn(D2I);
methodVisitor.visitVarInsn(ISTORE, 9);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(150, label14);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getPredictedVolume", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;I)D", true);
methodVisitor.visitVarInsn(DSTORE, 10);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(151, label15);
methodVisitor.visitLdcInsn(Double.valueOf("30.0"));
methodVisitor.visitVarInsn(DLOAD, 10);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "ceil", "(D)D", false);
methodVisitor.visitInsn(D2I);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3532", "method_15340", "(III)I", false);
methodVisitor.visitVarInsn(ISTORE, 12);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(152, label16);
methodVisitor.visitVarInsn(ILOAD, 12);
methodVisitor.visitVarInsn(ILOAD, 9);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "barComponent", "(III)Lnet/minecraft/class_5250;", true);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(153, label17);
methodVisitor.visitLdcInsn("lifting_gas.fill");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(154, label18);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonLift", "D");
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(DSTORE, 14);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(155, label19);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitLdcInsn(Double.valueOf("0.01"));
methodVisitor.visitInsn(DCMPL);
Label label20 = new Label();
methodVisitor.visitJumpInsn(IFLE, label20);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(156, label21);
methodVisitor.visitVarInsn(DLOAD, 14);
methodVisitor.visitVarInsn(DLOAD, 10);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitInsn(DDIV);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(DSTORE, 14);
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(159, label20);
methodVisitor.visitFrame(Opcodes.F_FULL, 13, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "java/util/List", "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", Opcodes.INTEGER, Opcodes.DOUBLE, Opcodes.INTEGER, "net/minecraft/class_5250", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.DOUBLE, Opcodes.INTEGER, "net/minecraft/class_5250", Opcodes.DOUBLE}, 0, new Object[] {});
methodVisitor.visitVarInsn(DLOAD, 14);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "kilopixelGram", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitVarInsn(ASTORE, 16);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(160, label22);
methodVisitor.visitLdcInsn("lifting_gas.total_lift");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(161, label23);
methodVisitor.visitLdcInsn("unit.meter_cubed");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitVarInsn(ASTORE, 17);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(162, label24);
methodVisitor.visitLdcInsn("lifting_gas.balloon_volume");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(164, label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "java/util/List", "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", Opcodes.INTEGER, Opcodes.DOUBLE}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLocalVariable("totalVolume", "I", null, label3, label1, 6);
methodVisitor.visitLocalVariable("gasOutputComponent", "Lnet/minecraft/class_5250;", null, label9, label1, 7);
methodVisitor.visitLocalVariable("totalBar", "I", null, label13, label1, 8);
methodVisitor.visitLocalVariable("targetBar", "I", null, label14, label1, 9);
methodVisitor.visitLocalVariable("volumeInterp", "D", null, label15, label1, 10);
methodVisitor.visitLocalVariable("volumeBar", "I", null, label16, label1, 12);
methodVisitor.visitLocalVariable("base", "Lnet/minecraft/class_5250;", null, label17, label1, 13);
methodVisitor.visitLocalVariable("lift", "D", null, label19, label1, 14);
methodVisitor.visitLocalVariable("liftComponent", "Lnet/minecraft/class_5250;", null, label22, label1, 16);
methodVisitor.visitLocalVariable("balloonVolumeComponent", "Lnet/minecraft/class_5250;", null, label24, label1, 17);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label25, 0);
methodVisitor.visitLocalVariable("tooltip", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label25, 1);
methodVisitor.visitLocalVariable("info", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label25, 2);
methodVisitor.visitLocalVariable("ticksSinceSync", "I", null, label0, label25, 3);
methodVisitor.visitLocalVariable("airPressure", "D", null, label0, label25, 4);
methodVisitor.visitMaxs(10, 18);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAirPressure", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;Lnet/minecraft/class_1937;)D", null, null);
methodVisitor.visitParameter("balloonInfo", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "gasCenter", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/companion/math/JOMLConversion", "toJOML", "(Lnet/minecraft/class_2374;)Lorg/joml/Vector3d;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "projectOutOfSubLevel", "(Lnet/minecraft/class_1937;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(168, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/physics/config/dimension_physics/DimensionPhysicsData", "getAirPressure", "(Lnet/minecraft/class_1937;Lorg/joml/Vector3dc;)D", false);
methodVisitor.visitInsn(DRETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("balloonInfo", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("globalPosition", "Lorg/joml/Vector3dc;", null, label1, label2, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getCastPosition", "()Lnet/minecraft/class_2338;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Ljavax/annotation/Nullable;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "doRaycast", "()V", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Ljavax/annotation/Nullable;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getGasOutput", "()D", null, null);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getLiftingGasType", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/lifting_gas/LiftingGasType;", null, null);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "canOutputGas", "()Z", null, null);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getClientPredictedVolume", "()D", null, null);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(190, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_2586");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2586");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_11016", "()Lnet/minecraft/class_2338;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2338", "field_10980", "Lnet/minecraft/class_2338;");
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2338"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label2, label1, 1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label4, 0);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLevel", "()Lnet/minecraft/class_1937;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(194, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_2586");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2586");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_10997", "()Lnet/minecraft/class_1937;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_1937"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label2, label1, 1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label4, 0);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "isChunkUnloaded", "()Z", null, null);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tickBalloonLogic", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(202, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getLevel", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/createmod/ponder/api/level/PonderLevel");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(203, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(206, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "doRaycast", "()V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(207, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(208, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "tryJoinBalloon", "()V", true);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(211, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", true);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(212, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "tryCreateBalloon", "()V", true);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(215, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBalloon", "()Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/Balloon;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getTotalFilledVolume", "()D", false);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLE, label8);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(216, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAD_IN_THE_CLOUDS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getBlockPos", "()Lnet/minecraft/class_2338;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "getLevel", "()Lnet/minecraft/class_1937;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "awardToNearby", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_1937;)V", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(218, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("balloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;", null, label9, label8, 1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider;", null, label0, label11, 0);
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
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$1", "$assertionsDisabled", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}
}
