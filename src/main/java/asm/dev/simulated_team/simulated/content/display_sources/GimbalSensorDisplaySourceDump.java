package asm.dev.simulated_team.simulated.content.display_sources;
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
public class GimbalSensorDisplaySourceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource", null, "dev/simulated_team/simulated/content/display_sources/AbstractNumericDisplaysource", null);

classWriter.visitSource("GimbalSensorDisplaySource.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/AbstractNumericDisplaysource", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "getOptions", "()Ljava/util/List;", "()Ljava/util/List<Lnet/minecraft/class_2561;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitLdcInsn("display_source.gimbal_sensor");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("x_angle");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("z_angle");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "translatedOptions", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "getKey", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitLdcInsn("gimbal_sensor.data");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "getSelectionKey", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitLdcInsn("GimbalSensorSelection");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getWidth", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitIntInsn(BIPUSH, 50);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "provideLine", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;Lcom/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats;)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("displayLinkContext", 0);
methodVisitor.visitParameter("displayTargetStats", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "getSourceBlockEntity", "()Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(34, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "sourceConfig", "()Lnet/minecraft/class_2487;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource", "getSelectionKey", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10550", "(Ljava/lang/String;)I", false);
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
methodVisitor.visitLookupSwitchInsn(label5, new int[] { 0, 1 }, new Label[] { label3, label4 });
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity", "getXAngle", "()D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toDegrees", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "number", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(38, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity", "getZAngle", "()D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toDegrees", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "number", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(40, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource", "ZERO", "Lnet/minecraft/class_2561;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_2561", "method_27661", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(43, label1);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource", "ZERO", "Lnet/minecraft/class_2561;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_2561", "method_27661", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/gimbal_sensor/GimbalSensorBlockEntity;", null, label2, label1, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("displayLinkContext", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("displayTargetStats", "Lcom/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats;", null, label0, label6, 2);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
