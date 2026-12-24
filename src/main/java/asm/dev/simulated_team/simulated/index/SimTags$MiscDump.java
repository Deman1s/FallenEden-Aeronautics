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
public class SimTags$MiscDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimTags$Misc", null, "java/lang/Object", null);

classWriter.visitSource("SimTags.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimTags");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimTags$Misc", "dev/simulated_team/simulated/index/SimTags", "Misc", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAV_TABLE_FINDABLE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_9428;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ARMOR_STAND_IGNORE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1299<*>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LASER_BLACKLIST", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1299<*>;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(109, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimTags$Misc;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_50082", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("nav_table_findable");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Misc", "NAV_TABLE_FINDABLE", "Lnet/minecraft/class_6862;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(111, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41266", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("armor_stand_ignore");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Misc", "ARMOR_STAND_IGNORE", "Lnet/minecraft/class_6862;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(112, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41266", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("laser_entity_blacklist");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Misc", "LASER_BLACKLIST", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
