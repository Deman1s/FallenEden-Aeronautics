package asm.dev.eriksonn.aeronautics.index;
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
public class AeroSoundEventsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroSoundEvents", null, "java/lang/Object", null);

classWriter.visitSource("AeroSoundEvents.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "DefinitionBuilder", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "SoundBuilder", ACC_PUBLIC);

classWriter.visitInnerClass("net/minecraft/class_6880$class_6883", "net/minecraft/class_6880", "class_6883", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BLOCK_BROKEN", "Ljava/lang/String;", null, "subtitles.block.generic.break");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BLOCK_PLACED", "Ljava/lang/String;", null, "subtitles.block.generic.place");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BLOCK_HIT", "Ljava/lang/String;", null, "subtitles.block.generic.hit");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BUCKET_FILLS", "Ljava/lang/String;", null, "subtitles.item.bucket.fill");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BUCKET_EMPTIES", "Ljava/lang/String;", null, "subtitles.item.bucket.empty");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENVELOPE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENVELOPE_HIT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENVELOPE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE_BLEND_CRYSTALLIZE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE_BLEND_EMPTY", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE_BLEND_FILL", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PROPELLER_LARGE_LOOP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PROPELLER_SMALL_LOOP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HOT_AIR_BURNER_HEAT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HOT_AIR_BURNER_IDLE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_HEAT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_IDLE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_OPEN", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_CLOSE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CLOUD_SKIPPER_TRANSFORM", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GUST", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_DISC_CLOUD_SKIPPER", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_WINDSTREAM", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_CIRRUS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_GLIDE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_MAMMATUS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_AIRSHIP_CLEAR", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUSIC_AIRSHIP_RAIN", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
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
part29(classWriter);
part30(classWriter);
part31(classWriter);
part32(classWriter);
part33(classWriter);
part34(classWriter);
part35(classWriter);
part36(classWriter);
part37(classWriter);
part38(classWriter);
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
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroSoundEvents;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(109, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60656", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "song", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(113, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15253", "Lnet/minecraft/class_3419;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ljava/lang/String;)Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$song$33", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("id", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(117, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$song$33", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(113, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$song$32", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$song$32", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(113, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$31", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(101, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_MAMMATUS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$29", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_WINDSTREAM", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$30", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(102, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/swamp/aerie");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(103, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/swamp/labyrinthine");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(104, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/water/axolotl");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(105, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(101, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label6, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$30", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setWeight", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$29", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(101, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setWeight", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$28", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_WINDSTREAM", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$25", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_CIRRUS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$26", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(88, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_GLIDE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$27", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(89, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/swamp/aerie");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(90, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/floating_dream");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(91, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/infinite_amethyst");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(92, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/echo_in_the_wind");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(93, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/clark");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(94, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/subwoofer_lullaby");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(95, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("music/game/watcher");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(96, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "mc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/function/UnaryOperator", "identity", "()Ljava/util/function/UnaryOperator;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Lnet/minecraft/class_2960;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(87, label10);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label11, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$27", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setWeight", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$26", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setWeight", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$25", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setWeight", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setStream", "(Z)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$24", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Balloon leaks");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_49044", "Lnet/minecraft/class_6880$class_6883;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(77, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_6880$class_6883", "comp_349", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$23", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Lnet/minecraft/class_3414;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(76, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label3, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$23", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitLdcInsn(Float.valueOf("0.3"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setPitch", "(F)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitLdcInsn(Float.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setVolume", "(F)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$22", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Music disc transforms");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("item/cloud_skipper_transform");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$21", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Steam Vent shuts");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$20", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Steam Vent whooshes");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/steam_vent/open");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$19", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/steam_vent/vent_idle");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$18", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$18", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$17", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/steam_vent/vent_heat");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$16", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$16", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$15", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/hot_air_burner/burner_idle");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$14", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$14", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part24(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$13", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/hot_air_burner/burner_heat");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$12", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$12", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part26(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$11", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/propeller_bearing/small_loop");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$10", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part27(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$10", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part28(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$9", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/propeller_bearing/large_loop");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$8", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part29(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "setAttenuationDistance", "(I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part30(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$7", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.block.generic.place");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/levitite/place");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part31(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.block.generic.break");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/levitite/break");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part32(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.item.bucket.fill");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("fluid/levitite_blend/fill");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part33(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.item.bucket.empty");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("fluid/levitite_blend/empty");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part34(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Levitite crystallizes");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("fluid/levitite_blend/crystallize");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part35(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.block.generic.place");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/envelope/place");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part36(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.block.generic.hit");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/envelope/place");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part37(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.block.generic.break");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/envelope/place");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part38(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundEventRegistry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.envelope.break");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$0", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.envelope.hit");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$1", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_HIT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(25, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.envelope.place");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$2", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "ENVELOPE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(28, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("fluid.levitite_blend.crystallize");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$3", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BLEND_CRYSTALLIZE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(31, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("fluid.levitite_blend.empty");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$4", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BLEND_EMPTY", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(34, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("fluid.levitite_blend.fill");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$5", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BLEND_FILL", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(37, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.levitite.break");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$6", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BREAK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(40, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.levitite.place");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$7", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(43, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.propeller_bearing.large_loop");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$9", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "PROPELLER_LARGE_LOOP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(47, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.propeller_bearing.small_loop");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$11", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "PROPELLER_SMALL_LOOP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(51, label11);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.hot_air_burner.head");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$13", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "HOT_AIR_BURNER_HEAT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(54, label12);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.hot_air_burner.idle");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$15", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "HOT_AIR_BURNER_IDLE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(57, label13);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.steam_vent.head");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$17", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "STEAM_VENT_HEAT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(60, label14);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.steam_vent.idle");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$19", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "STEAM_VENT_IDLE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(63, label15);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.steam_vent.open");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$20", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "STEAM_VENT_OPEN", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(66, label16);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.steam_vent.close");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$21", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "STEAM_VENT_CLOSE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(69, label17);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.cloud_skipper_transform");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15256", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$22", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "CLOUD_SKIPPER_TRANSFORM", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(74, label18);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("entity.gust");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$24", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "GUST", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(79, label19);
methodVisitor.visitLdcInsn("music_disc.cloud_skipper");
methodVisitor.visitLdcInsn("music/cloud_skipper");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "song", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_DISC_CLOUD_SKIPPER", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(80, label20);
methodVisitor.visitLdcInsn("music.adrift");
methodVisitor.visitLdcInsn("music/windstream");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "song", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_WINDSTREAM", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(81, label21);
methodVisitor.visitLdcInsn("music.cirrus");
methodVisitor.visitLdcInsn("music/cirrus");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "song", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_CIRRUS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(82, label22);
methodVisitor.visitLdcInsn("music.glide");
methodVisitor.visitLdcInsn("music/glide");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "song", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_GLIDE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(83, label23);
methodVisitor.visitLdcInsn("music.mammatus");
methodVisitor.visitLdcInsn("music/mammatus");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "song", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_MAMMATUS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(84, label24);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("music.clear");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15253", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$28", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_AIRSHIP_CLEAR", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(98, label25);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("music.rain");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15253", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "lambda$static$31", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_AIRSHIP_RAIN", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
}
}
