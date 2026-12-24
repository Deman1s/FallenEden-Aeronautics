package asm.dev.simulated_team.simulated.content.worldgen;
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
public class AirshipReadyPresetDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/worldgen/AirshipReadyPreset", null, "dev/simulated_team/simulated/content/worldgen/SimulatedWorldPreset", null);

classWriter.visitSource("AirshipReadyPreset.java", null);

classWriter.visitInnerClass("net/minecraft/class_1928$class_4313", "net/minecraft/class_1928", "class_4313", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1928$class_4315", "net/minecraft/class_1928", "class_4315", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("net/minecraft/class_1928$class_4310", "net/minecraft/class_1928", "class_4310", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2960;Lnet/minecraft/class_2561;)V", null, null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("description", 0);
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
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/worldgen/SimulatedWorldPreset", "<init>", "(Lnet/minecraft/class_2960;Lnet/minecraft/class_2561;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/worldgen/AirshipReadyPreset;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("description", "Lnet/minecraft/class_2561;", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "modifyGameRules", "(Lnet/minecraft/class_1928;)V", null, null);
methodVisitor.visitParameter("gameRules", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1928", "field_19390", "Lnet/minecraft/class_1928$class_4313;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928", "method_20746", "(Lnet/minecraft/class_1928$class_4313;)Lnet/minecraft/class_1928$class_4315;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1928$class_4310");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928$class_4310", "method_20758", "(ZLnet/minecraft/server/MinecraftServer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1928", "field_21832", "Lnet/minecraft/class_1928$class_4313;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928", "method_20746", "(Lnet/minecraft/class_1928$class_4313;)Lnet/minecraft/class_1928$class_4315;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1928$class_4310");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928$class_4310", "method_20758", "(ZLnet/minecraft/server/MinecraftServer;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(18, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1928", "field_19406", "Lnet/minecraft/class_1928$class_4313;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928", "method_20746", "(Lnet/minecraft/class_1928$class_4313;)Lnet/minecraft/class_1928$class_4315;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1928$class_4310");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928$class_4310", "method_20758", "(ZLnet/minecraft/server/MinecraftServer;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(19, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1928", "field_19396", "Lnet/minecraft/class_1928$class_4313;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928", "method_20746", "(Lnet/minecraft/class_1928$class_4313;)Lnet/minecraft/class_1928$class_4315;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1928$class_4310");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1928$class_4310", "method_20758", "(ZLnet/minecraft/server/MinecraftServer;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(20, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/worldgen/AirshipReadyPreset;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("gameRules", "Lnet/minecraft/class_1928;", null, label0, label5, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
