package asm.dev.simulated_team.simulated.mixin.conditional_display_target;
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
public class DisplayLinkScreenMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/conditional_display_target/DisplayLinkScreenMixin", null, "java/lang/Object", null);

classWriter.visitSource("DisplayLinkScreenMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkScreen;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "blockEntity", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkBlockEntity;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "targetLineLabel", "Lcom/simibubi/create/foundation/gui/widget/Label;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/conditional_display_target/DisplayLinkScreenMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$displayConditionalError", "(Lcom/simibubi/create/api/behaviour/display/DisplayTarget;ILcom/llamalad7/mixinextras/injector/wrapoperation/Operation;Lnet/minecraft/class_638;)Lnet/minecraft/class_2561;", "(Lcom/simibubi/create/api/behaviour/display/DisplayTarget;ILcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Lnet/minecraft/class_2561;>;Lnet/minecraft/class_638;)Lnet/minecraft/class_2561;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("line", 0);
methodVisitor.visitParameter("original", 0);
methodVisitor.visitParameter("level", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "initGathererOptions()V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/api/behaviour/display/DisplayTarget;getLineOptionText(I)Lnet/minecraft/class_2561;");
annotationVisitor2.visit("remap", Boolean.TRUE);
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("name");
annotationVisitor1.visit(null, "level");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/mixin/conditional_display_target/DisplayLinkScreenMixin", "blockEntity", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkBlockEntity;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "<init>", "(Lnet/minecraft/class_1937;Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkBlockEntity;)V", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/api/ConditionalDisplayTarget");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/api/ConditionalDisplayTarget");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/ConditionalDisplayTarget", "allowsWriting", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(40, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/mixin/conditional_display_target/DisplayLinkScreenMixin", "targetLineLabel", "Lcom/simibubi/create/foundation/gui/widget/Label;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_124", "method_532", "()Ljava/lang/Integer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/gui/widget/Label", "colored", "(I)Lcom/simibubi/create/foundation/gui/widget/Label;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(41, label5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/ConditionalDisplayTarget", "getErrorMessage", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)Lnet/minecraft/class_2561;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/simibubi/create/content/redstone/displayLink/DisplayLinkContext"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2561");
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("cdt", "Ldev/simulated_team/simulated/api/ConditionalDisplayTarget;", null, label3, label2, 6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/conditional_display_target/DisplayLinkScreenMixin;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("instance", "Lcom/simibubi/create/api/behaviour/display/DisplayTarget;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("line", "I", null, label0, label6, 2);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Lnet/minecraft/class_2561;>;", label0, label6, 3);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label1, label6, 5);
methodVisitor.visitMaxs(5, 7);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
