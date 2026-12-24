package asm.dev.simulated_team.simulated.content.entities.diagram.screen;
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
public class DiagramButtonDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", null, "net/minecraft/class_339", null);

classWriter.visitSource("DiagramButton.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "texture", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "onClick", "Ljava/lang/Runnable;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "diagramTooltip", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_2561;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "iconSwitch", "Ljava/util/function/BooleanSupplier;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/index/SimGUITextures;IILnet/minecraft/class_2561;Ljava/lang/Runnable;)V", null, null);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("message", 0);
methodVisitor.visitParameter("onClick", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "width", "I");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimGUITextures", "height", "I");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_339", "<init>", "(IIIILnet/minecraft/class_2561;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "texture", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "onClick", "Ljava/lang/Runnable;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("getAsBoolean", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;)Ljava/util/function/BooleanSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Z"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_339", "method_49606", "()Z", false), Type.getType("()Z")});
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "iconSwitch", "Ljava/util/function/BooleanSupplier;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(27, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("texture", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("x", "I", null, label0, label5, 2);
methodVisitor.visitLocalVariable("y", "I", null, label0, label5, 3);
methodVisitor.visitLocalVariable("message", "Lnet/minecraft/class_2561;", null, label0, label5, 4);
methodVisitor.visitLocalVariable("onClick", "Ljava/lang/Runnable;", null, label0, label5, 5);
methodVisitor.visitMaxs(6, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_25348", "(DD)V", null, null);
methodVisitor.visitParameter("mouseX", 0);
methodVisitor.visitParameter("mouseY", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_339", "method_25348", "(DD)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "onClick", "Ljava/lang/Runnable;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Runnable", "run", "()V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(32, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("mouseX", "D", null, label0, label3, 1);
methodVisitor.visitLocalVariable("mouseY", "D", null, label0, label3, 3);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setTexture", "(Ldev/simulated_team/simulated/index/SimGUITextures;)V", null, null);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "texture", "Ldev/simulated_team/simulated/index/SimGUITextures;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(36, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("texture", "Ldev/simulated_team/simulated/index/SimGUITextures;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getTexture", "()Ldev/simulated_team/simulated/index/SimGUITextures;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "texture", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_48579", "(Lnet/minecraft/class_332;IIF)V", null, null);
methodVisitor.visitParameter("guiGraphics", 0);
methodVisitor.visitParameter("mouseX", 0);
methodVisitor.visitParameter("mouseY", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "texture", "Ldev/simulated_team/simulated/index/SimGUITextures;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "method_46426", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(47, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "method_46427", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "method_49606", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "iconSwitch", "Ljava/util/function/BooleanSupplier;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BooleanSupplier", "getAsBoolean", "()Z", true);
methodVisitor.visitJumpInsn(IFNE, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen", "DULL_BUTTON_COLOR", "Lnet/createmod/catnip/theme/Color;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "net/minecraft/class_332", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.FLOAT}, 4, new Object[] {"dev/simulated_team/simulated/index/SimGUITextures", "net/minecraft/class_332", Opcodes.INTEGER, Opcodes.INTEGER});
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen", "BUTTON_COLOR", "Lnet/createmod/catnip/theme/Color;");
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(44, label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "net/minecraft/class_332", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.FLOAT}, 5, new Object[] {"dev/simulated_team/simulated/index/SimGUITextures", "net/minecraft/class_332", Opcodes.INTEGER, Opcodes.INTEGER, "net/createmod/catnip/theme/Color"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimGUITextures", "render", "(Lnet/minecraft/class_332;IILnet/createmod/catnip/theme/Color;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(50, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "diagramTooltip", "Ljava/util/function/Supplier;");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "method_49606", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(51, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "diagramTooltip", "Ljava/util/function/Supplier;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_5348");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/List", "of", "(Ljava/lang/Object;)Ljava/util/List;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(52, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen", "renderTooltip", "(Lnet/minecraft/class_332;IILjava/util/List;)V", false);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(54, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("lines", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_5348;>;", label9, label7, 5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("guiGraphics", "Lnet/minecraft/class_332;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("mouseX", "I", null, label0, label10, 2);
methodVisitor.visitLocalVariable("mouseY", "I", null, label0, label10, 3);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label10, 4);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_25354", "(Lnet/minecraft/class_1144;)V", null, null);
methodVisitor.visitParameter("handler", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimSoundEvents", "DIAGRAM_TAP", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1109", "method_4758", "(Lnet/minecraft/class_3414;F)Lnet/minecraft/class_1109;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1144", "method_4873", "(Lnet/minecraft/class_1113;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("handler", "Lnet/minecraft/class_1144;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_47399", "(Lnet/minecraft/class_6382;)V", null, null);
methodVisitor.visitParameter("narrationElementOutput", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("narrationElementOutput", "Lnet/minecraft/class_6382;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setDiagramTooltip", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", "(Ljava/util/function/Supplier<Lnet/minecraft/class_2561;>;)Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null);
methodVisitor.visitParameter("diagramTooltip", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "diagramTooltip", "Ljava/util/function/Supplier;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("diagramTooltip", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_2561;>;", label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setIconSwitch", "(Ljava/util/function/BooleanSupplier;)Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, null);
methodVisitor.visitParameter("switcher", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton", "iconSwitch", "Ljava/util/function/BooleanSupplier;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(70, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramButton;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("switcher", "Ljava/util/function/BooleanSupplier;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
