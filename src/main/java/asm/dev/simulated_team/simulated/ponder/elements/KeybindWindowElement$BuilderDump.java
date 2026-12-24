package asm.dev.simulated_team.simulated.ponder.elements;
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
public class KeybindWindowElement$BuilderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", null, "java/lang/Object", new String[] { "net/createmod/ponder/api/element/InputElementBuilder" });

classWriter.visitSource("KeybindWindowElement.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/ponder/elements/KeybindWindowElement");

classWriter.visitInnerClass("dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "Builder", ACC_PUBLIC);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;)V", null, null);
methodVisitor.visitParameter("this$0", ACC_FINAL | ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "withItem", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(105, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "item", "Lnet/minecraft/class_1799;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(106, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "leftClick", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/ponder/enums/PonderGuiTextures", "ICON_LMB", "Lnet/createmod/ponder/enums/PonderGuiTextures;");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "icon", "Lnet/createmod/catnip/gui/element/ScreenElement;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(111, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "scroll", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(115, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/ponder/enums/PonderGuiTextures", "ICON_SCROLL", "Lnet/createmod/ponder/enums/PonderGuiTextures;");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "icon", "Lnet/createmod/catnip/gui/element/ScreenElement;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(116, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "rightClick", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/ponder/enums/PonderGuiTextures", "ICON_RMB", "Lnet/createmod/ponder/enums/PonderGuiTextures;");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "icon", "Lnet/createmod/catnip/gui/element/ScreenElement;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(121, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "showing", "(Lnet/createmod/catnip/gui/element/ScreenElement;)Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitParameter("icon", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(125, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "icon", "Lnet/createmod/catnip/gui/element/ScreenElement;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(126, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("icon", "Lnet/createmod/catnip/gui/element/ScreenElement;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whileSneaking", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/UnsupportedOperationException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/UnsupportedOperationException", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whileCTRL", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(134, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/UnsupportedOperationException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/UnsupportedOperationException", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "keybind", "(Ljava/lang/String;)Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, null);
methodVisitor.visitParameter("keybind", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(138, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "this$0", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43472", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitLdcInsn(" +");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27693", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement", "keybind", "Lnet/minecraft/class_2561;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(139, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("keybind", "Ljava/lang/String;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "whileCTRL", "()Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "whileCTRL", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "whileSneaking", "()Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "whileSneaking", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "showing", "(Lnet/createmod/catnip/gui/element/ScreenElement;)Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "showing", "(Lnet/createmod/catnip/gui/element/ScreenElement;)Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "scroll", "()Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "scroll", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "rightClick", "()Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "rightClick", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "leftClick", "()Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "leftClick", "()Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "withItem", "(Lnet/minecraft/class_1799;)Lnet/createmod/ponder/api/element/InputElementBuilder;", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder", "withItem", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/elements/KeybindWindowElement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
