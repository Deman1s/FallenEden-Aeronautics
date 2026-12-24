package asm.dev.ryanhcode.offroad.index;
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
public class OffroadBlocksDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/index/OffroadBlocks", null, "java/lang/Object", null);

classWriter.visitSource("OffroadBlocks.java", null);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4970$class_4973", "net/minecraft/class_4970", "class_4973", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_1792$class_1793", "net/minecraft/class_1792", "class_1793", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/AllTags$AllBlockTags", "com/simibubi/create/AllTags", "AllBlockTags", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BOREHEAD_BEARING_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROCK_CUTTER_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WHEEL_MOUNT", "Lcom/tterrag/registrate/util/entry/BlockEntry;", "Lcom/tterrag/registrate/util/entry/BlockEntry<Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlock;>;", null);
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
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/index/OffroadBlocks;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(114, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$12", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(101, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("C");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(102, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("S");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(103, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("P");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(104, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 67);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(105, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "ANDESITE_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(106, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "SPRING", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 80);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(107, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/data/recipe/CommonMetal", "IRON", "Lcom/simibubi/create/foundation/data/recipe/CommonMetal;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/foundation/data/recipe/CommonMetal", "plates", "Lnet/minecraft/class_1935;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "ANDESITE_CASING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(108, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(109, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(101, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$11", "()Ljava/util/function/Supplier;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/minecraft/class_1921", "method_23579", "()Lnet/minecraft/class_1921;", false), Type.getType("()Lnet/minecraft/class_1921;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$10", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3620", "field_15978", "Lnet/minecraft/class_3620;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_31710", "(Lnet/minecraft/class_3620;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInvokeDynamicInsn("test", "()Lnet/minecraft/class_4970$class_4973;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$9", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z", false), Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_26236", "(Lnet/minecraft/class_4970$class_4973;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$9", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(84, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadDataComponents", "TIRE", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/content/components/TireLike", "ROCKCUTTING_WHEEL", "Ldev/ryanhcode/offroad/content/components/TireLike;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_57349", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x", "Lnet/minecraft/class_1792$class_1793;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$7", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("C");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(74, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("G");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(75, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("S");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(76, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 67);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(77, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "CRUSHING_WHEEL", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 71);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(78, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "INDUSTRIAL_IRON_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(79, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/data/recipe/CommonMetal", "IRON", "Lcom/simibubi/create/foundation/data/recipe/CommonMetal;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/foundation/data/recipe/CommonMetal", "plates", "Lnet/minecraft/class_1935;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "INDUSTRIAL_IRON_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(80, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(81, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(73, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "()Ljava/util/function/Supplier;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/minecraft/class_1921", "method_23579", "()Lnet/minecraft/class_1921;", false), Type.getType("()Lnet/minecraft/class_1921;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3620", "field_15978", "Lnet/minecraft/class_3620;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_31710", "(Lnet/minecraft/class_3620;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_22150", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_29292", "()Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2447", "method_10436", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("S");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("G");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(51, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(52, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10439", "(Ljava/lang/String;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 83);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(53, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_15534", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10433", "(Ljava/lang/Character;Lnet/minecraft/class_6862;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 71);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(54, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "GEARBOX", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitIntInsn(BIPUSH, 73);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(55, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "INDUSTRIAL_IRON_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10434", "(Ljava/lang/Character;Lnet/minecraft/class_1935;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllBlocks", "INDUSTRIAL_IRON_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(56, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10429", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2447;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(57, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2447", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(49, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "()Ljava/util/function/Supplier;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/minecraft/class_1921", "method_23579", "()Lnet/minecraft/class_1921;", false), Type.getType("()Lnet/minecraft/class_1921;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3620", "field_15978", "Lnet/minecraft/class_3620;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_31710", "(Lnet/minecraft/class_3620;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInvokeDynamicInsn("test", "()Lnet/minecraft/class_4970$class_4973;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$1", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z", false), Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_26236", "(Lnet/minecraft/class_4970$class_4973;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3620", "field_15978", "Lnet/minecraft/class_3620;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_31710", "(Lnet/minecraft/class_3620;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2498", "field_22150", "Lnet/minecraft/class_2498;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_9626", "(Lnet/minecraft/class_2498;)Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_29292", "()Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_4970$class_2251;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("borehead_bearing");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/ryanhcode/offroad/content/blocks/borehead_bearing/BoreheadBearingBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "softMetal", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$0", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "pickaxeOnly", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$2", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(44, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "pickaxeOnly", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(45, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/config/server/OffroadStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$3", "()Ljava/util/function/Supplier;", false), Type.getType("()Ljava/util/function/Supplier;")});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(46, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "addLayer", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(47, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "directionalAxisBlockProvider", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$4", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(48, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(59, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(60, label12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(61, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "BOREHEAD_BEARING_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(62, label14);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("rockcutting_wheel");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "softMetal", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(65, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$5", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(66, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(67, label17);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "pickaxeOnly", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelMovementBehaviour");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/rock_cutting_wheel/RockCuttingWheelMovementBehaviour", "<init>", "()V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(68, label18);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/api/behaviour/movement/MovementBehaviour", "movementBehaviour", "(Lcom/simibubi/create/api/behaviour/movement/MovementBehaviour;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "onRegister", "(Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_4970$class_2251", "method_22488", "()Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(69, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$6", "()Ljava/util/function/Supplier;", false), Type.getType("()Ljava/util/function/Supplier;")});
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(70, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "addLayer", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(71, label21);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$7", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(72, label22);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(83, label23);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "()Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$8", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;")});
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(84, label24);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(85, label25);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitLdcInsn("Rock Cutting Wheel");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(86, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "lang", "(Ljava/lang/String;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(87, label27);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "ROCK_CUTTER_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(88, label28);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("wheel_mount");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlock;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "block", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/simibubi/create/foundation/data/SharedProperties", "stone", "()Lnet/minecraft/class_2248;", false), Type.getType("()Lnet/minecraft/class_2248;")});
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(91, label29);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "initialProperties", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$10", "(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Lnet/minecraft/class_4970$class_2251;")});
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(92, label30);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(93, label31);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/TagGen", "axeOrPickaxe", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$11", "()Ljava/util/function/Supplier;", false), Type.getType("()Ljava/util/function/Supplier;")});
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(94, label32);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "addLayer", "(Ljava/util/function/Supplier;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllTags$AllBlockTags", "SAFE_NBT", "Lcom/simibubi/create/AllTags$AllBlockTags;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/AllTags$AllBlockTags", "tag", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(95, label33);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(96, label34);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "horizontalBlockProvider", "(Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "blockstate", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(97, label35);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/config/server/OffroadStress", "setImpact", "(D)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullBiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "com/simibubi/create/content/contraptions/actors/roller/RollerBlockItem", "<init>", "(Lnet/minecraft/class_2248;Lnet/minecraft/class_1792$class_1793;)V", false), Type.getType("(Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlock;Lnet/minecraft/class_1792$class_1793;)Lcom/simibubi/create/content/contraptions/actors/roller/RollerBlockItem;")});
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(98, label36);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "item", "(Lcom/tterrag/registrate/util/nullness/NonNullBiFunction;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(99, label37);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/ModelGen", "customItemModel", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/BlockBuilder");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "lambda$static$12", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(100, label38);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/BlockBuilder;", false);
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(111, label39);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/BlockBuilder", "register", "()Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/index/OffroadBlocks", "WHEEL_MOUNT", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(88, label40);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
}
}
