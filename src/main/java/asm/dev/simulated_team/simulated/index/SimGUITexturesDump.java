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
public class SimGUITexturesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/index/SimGUITextures", "Ljava/lang/Enum<Ldev/simulated_team/simulated/index/SimGUITextures;>;Lnet/createmod/catnip/gui/element/ScreenElement;", "java/lang/Enum", new String[] { "net/createmod/catnip/gui/element/ScreenElement" });

classWriter.visitSource("SimGUITextures.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MODULATINGLINK", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MODULATINGLINK_MARKER", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MODULATINGLINK_POWERED_LANE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MODULATINGLINK_TARGET", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ALTITUDE_SENSOR", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ALTITUDE_SENSOR_BAR_LIT", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ALTITUDE_SENSOR_GRABBY_THING", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_PAPER", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_STICKY_NOTE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_TAB", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_MAGNIFYING_GLASS", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_FORCES", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_FORCES_SEPARATED", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_FORCES_MERGED", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_MASS", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_COM_TOGGLE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_COM", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_COM_TINY", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_COM_ARROW", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_ARROW_IN_PAGE_SHADOW", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_ARROW_OUT_PAGE_SHADOW", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_ARROW_IN_PAGE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_ARROW_OUT_PAGE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_TURN_LEFT", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_TURN_RIGHT", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_TURN_DOWN", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DIAGRAM_ICON_TURN_UP", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_REMOTE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_REMOTE_COLOR", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ASSEMBLER_TRACK_START", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ASSEMBLER_TRACK_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ASSEMBLER_TRACK_END", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_MAIN", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_KEYS_MENU", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_KEY_BINDING", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_KEY_ENTRY", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_KEY_MODIFICATION_MENU", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_FREQUENCY", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_TOOLTIP_ARROW", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_TOOLTIP_BACKGROUND", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "KEY_START", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "KEY_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "KEY_END", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "INACTIVE_KEY_START", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "INACTIVE_KEY_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "INACTIVE_KEY_END", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_BIND", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_ARROW_LEFT", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_ARROW_RIGHT", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LINKED_TYPEWRITER_TRASH_CONFIRM_HOVER", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "location", "Lnet/minecraft/class_2960;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "width", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "height", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "startX", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "startY", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "texWidth", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "texHeight", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$assertionsDisabled", "Z", null, null);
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
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "$VALUES", "[Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/index/SimGUITextures;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/index/SimGUITextures;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "(Ljava/lang/String;II)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("location", ACC_FINAL);
methodVisitor.visitParameter("width", ACC_FINAL);
methodVisitor.visitParameter("height", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(76, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("location", "Ljava/lang/String;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("width", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("height", "I", null, label0, label2, 5);
methodVisitor.visitMaxs(8, 6);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;III)V", "(II)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("startX", ACC_FINAL);
methodVisitor.visitParameter("startY", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn("icons");
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(80, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("startX", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("startY", "I", null, label0, label2, 4);
methodVisitor.visitMaxs(8, 5);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", "(Ljava/lang/String;IIII)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("location", ACC_FINAL);
methodVisitor.visitParameter("startX", ACC_FINAL);
methodVisitor.visitParameter("startY", ACC_FINAL);
methodVisitor.visitParameter("width", ACC_FINAL);
methodVisitor.visitParameter("height", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(84, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("location", "Ljava/lang/String;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("startX", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("startY", "I", null, label0, label2, 5);
methodVisitor.visitLocalVariable("width", "I", null, label0, label2, 6);
methodVisitor.visitLocalVariable("height", "I", null, label0, label2, 7);
methodVisitor.visitMaxs(9, 8);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", "(Ljava/lang/String;IIIIII)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("location", ACC_FINAL);
methodVisitor.visitParameter("startX", ACC_FINAL);
methodVisitor.visitParameter("startY", ACC_FINAL);
methodVisitor.visitParameter("width", ACC_FINAL);
methodVisitor.visitParameter("height", ACC_FINAL);
methodVisitor.visitParameter("texWidth", ACC_FINAL);
methodVisitor.visitParameter("texHeight", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitVarInsn(ILOAD, 9);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(88, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("location", "Ljava/lang/String;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("startX", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("startY", "I", null, label0, label2, 5);
methodVisitor.visitLocalVariable("width", "I", null, label0, label2, 6);
methodVisitor.visitLocalVariable("height", "I", null, label0, label2, 7);
methodVisitor.visitLocalVariable("texWidth", "I", null, label0, label2, 8);
methodVisitor.visitLocalVariable("texHeight", "I", null, label0, label2, 9);
methodVisitor.visitMaxs(11, 10);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIII)V", "(Ljava/lang/String;Ljava/lang/String;IIII)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("namespace", ACC_FINAL);
methodVisitor.visitParameter("location", ACC_FINAL);
methodVisitor.visitParameter("startX", ACC_FINAL);
methodVisitor.visitParameter("startY", ACC_FINAL);
methodVisitor.visitParameter("width", ACC_FINAL);
methodVisitor.visitParameter("height", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(92, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("namespace", "Ljava/lang/String;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("location", "Ljava/lang/String;", null, label0, label2, 4);
methodVisitor.visitLocalVariable("startX", "I", null, label0, label2, 5);
methodVisitor.visitLocalVariable("startY", "I", null, label0, label2, 6);
methodVisitor.visitLocalVariable("width", "I", null, label0, label2, 7);
methodVisitor.visitLocalVariable("height", "I", null, label0, label2, 8);
methodVisitor.visitMaxs(11, 9);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILnet/minecraft/class_2960;IIIIII)V", "(Lnet/minecraft/class_2960;IIIIII)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("location", ACC_FINAL);
methodVisitor.visitParameter("startX", ACC_FINAL);
methodVisitor.visitParameter("startY", ACC_FINAL);
methodVisitor.visitParameter("width", ACC_FINAL);
methodVisitor.visitParameter("height", ACC_FINAL);
methodVisitor.visitParameter("texWidth", ACC_FINAL);
methodVisitor.visitParameter("texHeight", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(97, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "location", "Lnet/minecraft/class_2960;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(98, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "width", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(99, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "height", "I");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(100, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startX", "I");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(101, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startY", "I");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(102, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texWidth", "I");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(103, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 9);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texHeight", "I");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(104, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2960;", null, label0, label9, 3);
methodVisitor.visitLocalVariable("startX", "I", null, label0, label9, 4);
methodVisitor.visitLocalVariable("startY", "I", null, label0, label9, 5);
methodVisitor.visitLocalVariable("width", "I", null, label0, label9, 6);
methodVisitor.visitLocalVariable("height", "I", null, label0, label9, 7);
methodVisitor.visitLocalVariable("texWidth", "I", null, label0, label9, 8);
methodVisitor.visitLocalVariable("texHeight", "I", null, label0, label9, 9);
methodVisitor.visitMaxs(3, 10);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIIII)V", "(Ljava/lang/String;Ljava/lang/String;IIIIII)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("namespace", ACC_FINAL);
methodVisitor.visitParameter("location", ACC_FINAL);
methodVisitor.visitParameter("startX", ACC_FINAL);
methodVisitor.visitParameter("startY", ACC_FINAL);
methodVisitor.visitParameter("width", ACC_FINAL);
methodVisitor.visitParameter("height", ACC_FINAL);
methodVisitor.visitParameter("texWidth", ACC_FINAL);
methodVisitor.visitParameter("texHeight", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(115, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(116, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"textures/gui/\u0001.png"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_43902", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(117, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "$assertionsDisabled", "Z");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNE, label3);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitJumpInsn(IFNONNULL, label3);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(118, label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 12, new Object[] {"dev/simulated_team/simulated/index/SimGUITextures", "java/lang/String", Opcodes.INTEGER, "java/lang/String", "java/lang/String", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, "net/minecraft/class_2960"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "location", "Lnet/minecraft/class_2960;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(119, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "width", "I");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(120, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "height", "I");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(121, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startX", "I");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(122, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startY", "I");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(123, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 9);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texWidth", "I");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(124, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 10);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texHeight", "I");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(125, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("namespace", "Ljava/lang/String;", null, label0, label11, 3);
methodVisitor.visitLocalVariable("location", "Ljava/lang/String;", null, label0, label11, 4);
methodVisitor.visitLocalVariable("startX", "I", null, label0, label11, 5);
methodVisitor.visitLocalVariable("startY", "I", null, label0, label11, 6);
methodVisitor.visitLocalVariable("width", "I", null, label0, label11, 7);
methodVisitor.visitLocalVariable("height", "I", null, label0, label11, 8);
methodVisitor.visitLocalVariable("texWidth", "I", null, label0, label11, 9);
methodVisitor.visitLocalVariable("texHeight", "I", null, label0, label11, 10);
methodVisitor.visitLocalVariable("loc", "Lnet/minecraft/class_2960;", null, label2, label11, 11);
methodVisitor.visitMaxs(3, 12);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "bind", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "location", "Lnet/minecraft/class_2960;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderTexture", "(ILnet/minecraft/class_2960;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(129, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Lnet/minecraft/class_332;II)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "location", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startX", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startY", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "width", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "height", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texWidth", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texHeight", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_332", "method_25290", "(Lnet/minecraft/class_2960;IIFFIIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(133, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("x", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("y", "I", null, label0, label2, 3);
methodVisitor.visitMaxs(10, 4);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Lnet/minecraft/class_332;IIII)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("width", 0);
methodVisitor.visitParameter("height", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "location", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startX", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startY", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texWidth", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texHeight", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_332", "method_25290", "(Lnet/minecraft/class_2960;IIFFIIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("x", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("y", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("width", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("height", "I", null, label0, label2, 5);
methodVisitor.visitMaxs(10, 6);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Lnet/minecraft/class_332;IILnet/createmod/catnip/theme/Color;)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(140, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimGUITextures", "bind", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(141, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startX", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "startY", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "width", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "height", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texWidth", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "texHeight", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/gui/UIRenderHelper", "drawColoredTexture", "(Lnet/minecraft/class_332;Lnet/createmod/catnip/theme/Color;IIIFFIIII)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(142, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("x", "I", null, label0, label3, 2);
methodVisitor.visitLocalVariable("y", "I", null, label0, label3, 3);
methodVisitor.visitLocalVariable("c", "Lnet/createmod/catnip/theme/Color;", null, label0, label3, 4);
methodVisitor.visitMaxs(11, 5);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitIntInsn(BIPUSH, 51);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK_MARKER", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK_POWERED_LANE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK_TARGET", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ALTITUDE_SENSOR", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ALTITUDE_SENSOR_BAR_LIT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ALTITUDE_SENSOR_GRABBY_THING", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_PAPER", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_STICKY_NOTE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_TAB", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_MAGNIFYING_GLASS", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 12);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_FORCES", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_FORCES_SEPARATED", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_FORCES_MERGED", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 15);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_MASS", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM_TOGGLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 17);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM_TINY", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 19);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM_ARROW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 20);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_IN_PAGE_SHADOW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 21);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_OUT_PAGE_SHADOW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 22);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_IN_PAGE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 23);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_OUT_PAGE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 24);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_LEFT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 25);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_RIGHT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 26);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_DOWN", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 27);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_UP", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 28);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_REMOTE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 29);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_REMOTE_COLOR", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ASSEMBLER_TRACK_START", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 31);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ASSEMBLER_TRACK_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ASSEMBLER_TRACK_END", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 33);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_MAIN", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 34);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEYS_MENU", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 35);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEY_BINDING", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 36);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEY_ENTRY", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 37);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEY_MODIFICATION_MENU", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 38);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_FREQUENCY", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 39);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_TOOLTIP_ARROW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 40);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_TOOLTIP_BACKGROUND", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 41);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "KEY_START", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 42);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "KEY_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 43);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "KEY_END", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 44);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "INACTIVE_KEY_START", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 45);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "INACTIVE_KEY_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 46);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "INACTIVE_KEY_END", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 47);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_BIND", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_ARROW_LEFT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 49);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_ARROW_RIGHT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 50);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_TRASH_CONFIRM_HOVER", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/index/SimGUITextures;"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "desiredAssertionStatus", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "$assertionsDisabled", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(13, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MODULATINGLINK");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("modulating_linked_receiver");
methodVisitor.visitIntInsn(SIPUSH, 182);
methodVisitor.visitIntInsn(BIPUSH, 99);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(14, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MODULATINGLINK_MARKER");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("modulating_linked_receiver");
methodVisitor.visitIntInsn(SIPUSH, 193);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitIntInsn(BIPUSH, 20);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK_MARKER", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(15, label5);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MODULATINGLINK_POWERED_LANE");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("modulating_linked_receiver");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 100);
methodVisitor.visitIntInsn(BIPUSH, 120);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK_POWERED_LANE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(16, label6);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MODULATINGLINK_TARGET");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitLdcInsn("modulating_linked_receiver");
methodVisitor.visitIntInsn(SIPUSH, 188);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "MODULATINGLINK_TARGET", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(17, label7);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ALTITUDE_SENSOR");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitLdcInsn("altitude_sensor");
methodVisitor.visitIntInsn(BIPUSH, 42);
methodVisitor.visitIntInsn(SIPUSH, 206);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ALTITUDE_SENSOR", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(18, label8);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ALTITUDE_SENSOR_BAR_LIT");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitLdcInsn("altitude_sensor");
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitIntInsn(SIPUSH, 200);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ALTITUDE_SENSOR_BAR_LIT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(19, label9);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ALTITUDE_SENSOR_GRABBY_THING");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitLdcInsn("altitude_sensor");
methodVisitor.visitIntInsn(BIPUSH, 64);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 26);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ALTITUDE_SENSOR_GRABBY_THING", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(20, label10);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM");
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 64);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitIntInsn(SIPUSH, 192);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(21, label11);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_PAPER");
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 96);
methodVisitor.visitIntInsn(SIPUSH, 128);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_PAPER", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(22, label12);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_STICKY_NOTE");
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitIntInsn(SIPUSH, 128);
methodVisitor.visitIntInsn(BIPUSH, 112);
methodVisitor.visitIntInsn(BIPUSH, 112);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_STICKY_NOTE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(23, label13);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_TAB");
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 240);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_TAB", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(24, label14);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_MAGNIFYING_GLASS");
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_MAGNIFYING_GLASS", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(25, label15);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_FORCES");
methodVisitor.visitIntInsn(BIPUSH, 12);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_FORCES", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(26, label16);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_FORCES_SEPARATED");
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_FORCES_SEPARATED", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(27, label17);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_FORCES_MERGED");
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_FORCES_MERGED", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(28, label18);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_MASS");
methodVisitor.visitIntInsn(BIPUSH, 15);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_MASS", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(29, label19);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_COM_TOGGLE");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM_TOGGLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(30, label20);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_COM");
methodVisitor.visitIntInsn(BIPUSH, 17);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(31, label21);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_COM_TINY");
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM_TINY", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(32, label22);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_COM_ARROW");
methodVisitor.visitIntInsn(BIPUSH, 19);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_COM_ARROW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(33, label23);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_ARROW_IN_PAGE_SHADOW");
methodVisitor.visitIntInsn(BIPUSH, 20);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_IN_PAGE_SHADOW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(34, label24);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_ARROW_OUT_PAGE_SHADOW");
methodVisitor.visitIntInsn(BIPUSH, 21);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_OUT_PAGE_SHADOW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(35, label25);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_ARROW_IN_PAGE");
methodVisitor.visitIntInsn(BIPUSH, 22);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_IN_PAGE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(36, label26);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_ARROW_OUT_PAGE");
methodVisitor.visitIntInsn(BIPUSH, 23);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_ARROW_OUT_PAGE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(37, label27);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_TURN_LEFT");
methodVisitor.visitIntInsn(BIPUSH, 24);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 192);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_LEFT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(38, label28);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_TURN_RIGHT");
methodVisitor.visitIntInsn(BIPUSH, 25);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 240);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_RIGHT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(39, label29);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_TURN_DOWN");
methodVisitor.visitIntInsn(BIPUSH, 26);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 208);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_DOWN", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(40, label30);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DIAGRAM_ICON_TURN_UP");
methodVisitor.visitIntInsn(BIPUSH, 27);
methodVisitor.visitLdcInsn("diagram");
methodVisitor.visitIntInsn(SIPUSH, 224);
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitIntInsn(SIPUSH, 512);
methodVisitor.visitIntInsn(SIPUSH, 256);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "DIAGRAM_ICON_TURN_UP", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(41, label31);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_REMOTE");
methodVisitor.visitIntInsn(BIPUSH, 28);
methodVisitor.visitLdcInsn("linked_remote");
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitIntInsn(BIPUSH, 108);
methodVisitor.visitIntInsn(BIPUSH, 109);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_REMOTE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(42, label32);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_REMOTE_COLOR");
methodVisitor.visitIntInsn(BIPUSH, 29);
methodVisitor.visitLdcInsn("linked_remote");
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitIntInsn(BIPUSH, 112);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitIntInsn(BIPUSH, 40);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_REMOTE_COLOR", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(43, label33);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ASSEMBLER_TRACK_START");
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitLdcInsn("assembler");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ASSEMBLER_TRACK_START", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(44, label34);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ASSEMBLER_TRACK_MIDDLE");
methodVisitor.visitIntInsn(BIPUSH, 31);
methodVisitor.visitLdcInsn("assembler");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ASSEMBLER_TRACK_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(45, label35);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ASSEMBLER_TRACK_END");
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitLdcInsn("assembler");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "ASSEMBLER_TRACK_END", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(46, label36);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_MAIN");
methodVisitor.visitIntInsn(BIPUSH, 33);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 246);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_MAIN", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(47, label37);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_KEYS_MENU");
methodVisitor.visitIntInsn(BIPUSH, 34);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter_keys");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 238);
methodVisitor.visitIntInsn(SIPUSH, 195);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEYS_MENU", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(48, label38);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_KEY_BINDING");
methodVisitor.visitIntInsn(BIPUSH, 35);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter_keys");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 195);
methodVisitor.visitIntInsn(SIPUSH, 191);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEY_BINDING", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(49, label39);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_KEY_ENTRY");
methodVisitor.visitIntInsn(BIPUSH, 36);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter_keys");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 225);
methodVisitor.visitIntInsn(SIPUSH, 214);
methodVisitor.visitIntInsn(BIPUSH, 30);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEY_ENTRY", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(50, label40);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_KEY_MODIFICATION_MENU");
methodVisitor.visitIntInsn(BIPUSH, 37);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 145);
methodVisitor.visitIntInsn(SIPUSH, 214);
methodVisitor.visitIntInsn(BIPUSH, 80);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_KEY_MODIFICATION_MENU", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(51, label41);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_FREQUENCY");
methodVisitor.visitIntInsn(BIPUSH, 38);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 36);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_FREQUENCY", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(52, label42);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_TOOLTIP_ARROW");
methodVisitor.visitIntInsn(BIPUSH, 39);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 36);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_TOOLTIP_ARROW", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(53, label43);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_TOOLTIP_BACKGROUND");
methodVisitor.visitIntInsn(BIPUSH, 40);
methodVisitor.visitLdcInsn("widgets/item_background");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILnet/minecraft/class_2960;IIIIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_TOOLTIP_BACKGROUND", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(54, label44);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("KEY_START");
methodVisitor.visitIntInsn(BIPUSH, 41);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 60);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "KEY_START", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label45 = new Label();
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(55, label45);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("KEY_MIDDLE");
methodVisitor.visitIntInsn(BIPUSH, 42);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 66);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "KEY_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLineNumber(56, label46);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("KEY_END");
methodVisitor.visitIntInsn(BIPUSH, 43);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 68);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "KEY_END", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label47 = new Label();
methodVisitor.visitLabel(label47);
methodVisitor.visitLineNumber(57, label47);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("INACTIVE_KEY_START");
methodVisitor.visitIntInsn(BIPUSH, 44);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 73);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "INACTIVE_KEY_START", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label48 = new Label();
methodVisitor.visitLabel(label48);
methodVisitor.visitLineNumber(58, label48);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("INACTIVE_KEY_MIDDLE");
methodVisitor.visitIntInsn(BIPUSH, 45);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 79);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "INACTIVE_KEY_MIDDLE", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label49 = new Label();
methodVisitor.visitLabel(label49);
methodVisitor.visitLineNumber(59, label49);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("INACTIVE_KEY_END");
methodVisitor.visitIntInsn(BIPUSH, 46);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 81);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "INACTIVE_KEY_END", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label50 = new Label();
methodVisitor.visitLabel(label50);
methodVisitor.visitLineNumber(60, label50);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_BIND");
methodVisitor.visitIntInsn(BIPUSH, 47);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 154);
methodVisitor.visitIntInsn(SIPUSH, 212);
methodVisitor.visitIntInsn(BIPUSH, 89);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_BIND", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label51 = new Label();
methodVisitor.visitLabel(label51);
methodVisitor.visitLineNumber(61, label51);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_ARROW_LEFT");
methodVisitor.visitIntInsn(BIPUSH, 48);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 244);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_ARROW_LEFT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label52 = new Label();
methodVisitor.visitLabel(label52);
methodVisitor.visitLineNumber(62, label52);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_ARROW_RIGHT");
methodVisitor.visitIntInsn(BIPUSH, 49);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitIntInsn(SIPUSH, 244);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_ARROW_RIGHT", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label53 = new Label();
methodVisitor.visitLabel(label53);
methodVisitor.visitLineNumber(63, label53);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimGUITextures");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LINKED_TYPEWRITER_TRASH_CONFIRM_HOVER");
methodVisitor.visitIntInsn(BIPUSH, 50);
methodVisitor.visitLdcInsn("linked_typewriter/linked_typewriter");
methodVisitor.visitIntInsn(BIPUSH, 113);
methodVisitor.visitIntInsn(BIPUSH, 127);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitIntInsn(BIPUSH, 18);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimGUITextures", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "LINKED_TYPEWRITER_TRASH_CONFIRM_HOVER", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label54 = new Label();
methodVisitor.visitLabel(label54);
methodVisitor.visitLineNumber(12, label54);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "$values", "()[Ldev/simulated_team/simulated/index/SimGUITextures;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimGUITextures", "$VALUES", "[Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(11, 0);
methodVisitor.visitEnd();
}
}
}
