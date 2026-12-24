package asm.dev.simulated_team.simulated.index;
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
public class SimSoundEventsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimSoundEvents", null, "java/lang/Object", null);

classWriter.visitSource("SimSoundEvents.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "DefinitionBuilder", ACC_PUBLIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BLOCK_PLACED", "Ljava/lang/String;", null, "subtitles.block.generic.place");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ABSORBER_EATS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PLUNGER_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ASSEMBLER_SHIFT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ASSEMBLER_TICK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ASSEMBLER_FAIL", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_DOCKS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_EXTENDS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_RETRACTS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE_WINCH_STRETCH", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER_TAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER_UNTAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER_DING", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SIMULATED_CONTRAPTION_MOVES", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SIMULATED_CONTRAPTION_STOPS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PORTABLE_ENGINE_AMBIENT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PORTABLE_ENGINE_PUFF", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PORTABLE_ENGINE_ROARS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AUGER_SHAFT_ENCASING", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PLUNGER_LAUNCH", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PLUNGER_RELEASE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HONEY_ADDED", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STAFF_IDLE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STAFF_IGNITE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STAFF_EXTINGUISH", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STAFF_LOCK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STAFF_UNLOCK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIAGRAM_CHECKMARK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIAGRAM_ERASE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIAGRAM_TAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, null);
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
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimSoundEvents;", null, label0, label1, 0);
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
methodVisitor.visitLineNumber(112, label0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$28", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(108, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("gui/contraption_diagram/tap");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$27", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(105, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("gui/contraption_diagram/erase");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$26", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("gui/contraption_diagram/check");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$25", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(99, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Physics Staff unlocks");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("item/physics_staff/lock");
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

private static void part6(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Physics Staff locks");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("item/physics_staff/lock");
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

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$23", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Physics Staff extinguishes");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("item/physics_staff/extinguish");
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

private static void part8(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Physics Staff ignites");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("item/physics_staff/ignite");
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

private static void part9(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("item/physics_staff/idle");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$20", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Honey squishes");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_21073", "Lnet/minecraft/class_3414;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Lnet/minecraft/class_3414;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$19", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Plunger Launcher releases");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/plunger/break");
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

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$18", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Plunger Launcher fwoomps");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("item/plunger_launcher/fwoomp");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$17", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(65, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Encasing Auger Shaft");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_21922", "Lnet/minecraft/class_3414;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Lnet/minecraft/class_3414;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$16", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Portable Engine roars");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_15013", "Lnet/minecraft/class_3414;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addEventVariant", "(Lnet/minecraft/class_3414;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$15", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/portable_engine/puff");
methodVisitor.visitInsn(ICONST_5);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$14", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Portable Engine crackles");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/portable_engine/ambient");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Simulated Contraption stops");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/physics_assembler/disassemble");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$12", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Simulated Contraption moves");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/physics_assembler/assemble");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$11", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/linked_typewriter/ding");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$10", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/linked_typewriter/untap");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Linked Typewriter taps");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/linked_typewriter/tap");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariants", "(Ljava/lang/String;I)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Rope Spool strains");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/rope_winch/rope_stretch");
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

private static void part23(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Docking Connector retracts");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/docking_connector/retract");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, null);
methodVisitor.visitParameter("definition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Docking Connector extends");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/docking_connector/retract");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Docking Connector docks");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/docking_connector/dock");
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

private static void part26(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Physics Assembler fails");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/physics_assembler/fail");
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

private static void part27(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Physics Assembler clunks");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/physics_assembler/tick");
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

private static void part28(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("block/physics_assembler/shift");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "addFileVariant", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("definition", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part29(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("subtitles.block.generic.place");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "defaultSubtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/plunger/place");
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

private static void part30(ClassWriter classWriter) {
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
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Foul beast consumes wretched meal");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "subtitle", "(Ljava/lang/String;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false);
methodVisitor.visitLdcInsn("block/absorber/foulbeast");
methodVisitor.visitInsn(ICONST_2);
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
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundEventRegistry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.absorber.eats");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$0", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "ABSORBER_EATS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(14, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.plunger.place");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$1", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "PLUNGER_PLACE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(17, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.physics_assembler.shift");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$2", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "ASSEMBLER_SHIFT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(20, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.physics_assembler.tick");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$3", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "ASSEMBLER_TICK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(23, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.physics_assembler.fail");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$4", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "ASSEMBLER_FAIL", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(26, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.docking_connector.dock");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$5", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DOCKING_CONNECTOR_DOCKS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(29, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.docking_connector.extend");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$6", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DOCKING_CONNECTOR_EXTENDS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(32, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.docking_connector.retract");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$7", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DOCKING_CONNECTOR_RETRACTS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(35, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.rope_winch.stretch");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$8", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "ROPE_WINCH_STRETCH", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(38, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.linked_typewriter.tap");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$9", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "LINKED_TYPEWRITER_TAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(41, label11);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.linked_typewriter.untap");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$10", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "LINKED_TYPEWRITER_UNTAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(44, label12);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.linked_typewriter.ding");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$11", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "LINKED_TYPEWRITER_DING", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(47, label13);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.physics_assembler.assemble");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$12", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "SIMULATED_CONTRAPTION_MOVES", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(51, label14);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.physics_assembler.disassemble");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$13", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "SIMULATED_CONTRAPTION_STOPS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(55, label15);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.portable_engine.ambient");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$14", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "PORTABLE_ENGINE_AMBIENT", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(58, label16);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.portable_engine.puff");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$15", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "PORTABLE_ENGINE_PUFF", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(61, label17);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.portable_engine.activate");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$16", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "PORTABLE_ENGINE_ROARS", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(64, label18);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("block.auger_shaft.encase");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$17", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "AUGER_SHAFT_ENCASING", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(67, label19);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.plunger_launcher.fwoomp");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$18", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "PLUNGER_LAUNCH", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(72, label20);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.plunger_launcher.release");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$19", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "PLUNGER_RELEASE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(77, label21);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.honey_glue.use");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$20", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "HONEY_ADDED", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(80, label22);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.physics_staff.idle");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$21", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "STAFF_IDLE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(83, label23);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.physics_staff.ignite");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$22", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "STAFF_IGNITE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(88, label24);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.physics_staff.extinguish");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$23", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "STAFF_EXTINGUISH", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(93, label25);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.physics_staff.lock");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$24", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "STAFF_LOCK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(96, label26);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("item.physics_staff.unlock");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$25", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "STAFF_UNLOCK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(101, label27);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("gui.contraption_diagram.check");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$26", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DIAGRAM_CHECKMARK", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(104, label28);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("gui.contraption_diagram.erase");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$27", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DIAGRAM_ERASE", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(107, label29);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "REGISTRY", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;");
methodVisitor.visitLdcInsn("gui.contraption_diagram.tap");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "lambda$static$28", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;", false), Type.getType("(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;)Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DIAGRAM_TAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
}
}
