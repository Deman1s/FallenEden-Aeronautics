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
public class DockingConnectorDisplaySourceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource", null, "com/simibubi/create/content/redstone/displayLink/source/SingleLineDisplaySource", null);

classWriter.visitSource("DockingConnectorDisplaySource.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/displayLink/source/SingleLineDisplaySource", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "provideLine", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;Lcom/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats;)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitParameter("stats", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "getSourceBlockEntity", "()Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(16, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "getOtherConnector", "()Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(17, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(18, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/Sable", "HELPER", "Ldev/ryanhcode/sable/ActiveSableCompanion;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/ActiveSableCompanion", "getContaining", "(Lnet/minecraft/class_2586;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(19, label6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNULL, label4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(20, label7);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/SubLevel", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(21, label8);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label9);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43470", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource", "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "com/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats", "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "dev/ryanhcode/sable/sublevel/SubLevel", "java/lang/String"}, 0, new Object[] {});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource", "EMPTY_LINE", "Lnet/minecraft/class_5250;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27661", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_5250"});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(25, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource", "EMPTY_LINE", "Lnet/minecraft/class_5250;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27661", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource", "EMPTY_LINE", "Lnet/minecraft/class_5250;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27661", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label8, label4, 6);
methodVisitor.visitLocalVariable("otherSubLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label6, label4, 5);
methodVisitor.visitLocalVariable("otherConnector", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label3, label1, 4);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label2, label1, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("stats", "Lcom/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats;", null, label0, label11, 2);
methodVisitor.visitMaxs(2, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "initConfigurationWidgets", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;Lcom/simibubi/create/foundation/gui/ModularGuiLineBuilder;Z)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("isFirstLine", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/displayLink/source/SingleLineDisplaySource", "initConfigurationWidgets", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;Lcom/simibubi/create/foundation/gui/ModularGuiLineBuilder;Z)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(33, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("builder", "Lcom/simibubi/create/foundation/gui/ModularGuiLineBuilder;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("isFirstLine", "Z", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getTranslationKey", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitLdcInsn("sublevel_name");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "allowsLabeling", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)Z", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
