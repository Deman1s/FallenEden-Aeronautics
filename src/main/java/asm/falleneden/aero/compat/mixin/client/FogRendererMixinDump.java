package asm.falleneden.aero.compat.mixin.client;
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
public class FogRendererMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "falleneden/aero/compat/mixin/client/FogRendererMixin", null, "java/lang/Object", null);

classWriter.visitSource("FogRendererMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lnet/fabricmc/api/Environment;", false);
annotationVisitor0.visitEnum("value", "Lnet/fabricmc/api/EnvType;", "CLIENT");
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_758;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$ColorData", "falleneden/aero/compat/event/client/FogEvents", "ColorData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$SetColor", "falleneden/aero/compat/event/client/FogEvents", "SetColor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$SetDensity", "falleneden/aero/compat/event/client/FogEvents", "SetDensity", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$FogData", "falleneden/aero/compat/event/client/FogEvents", "FogData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_758$class_7285", "net/minecraft/class_758", "class_7285", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$RenderFog", "falleneden/aero/compat/event/client/FogEvents", "RenderFog", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_758$class_4596", "net/minecraft/class_758", "class_4596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "field_4034", "F", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "field_4033", "F", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "field_4032", "F", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/mixin/client/FogRendererMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "modifyFogColors", "(Lorg/spongepowered/asm/mixin/injection/invoke/arg/Args;Lnet/minecraft/class_4184;FLnet/minecraft/class_638;IF)V", null, null);
methodVisitor.visitParameter("args", 0);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("renderDistanceChunks", 0);
methodVisitor.visitParameter("bossColorModifier", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/ModifyArgs;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "setupColor");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitAnnotation("at", "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor1.visit("value", "INVOKE");
annotationVisitor1.visit("target", "Lcom/mojang/blaze3d/systems/RenderSystem;clearColor(FFFF)V");
annotationVisitor1.visit("remap", Boolean.FALSE);
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitTypeInsn(NEW, "falleneden/aero/compat/event/client/FogEvents$ColorData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/mixin/client/FogRendererMixin", "field_4034", "F");
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/mixin/client/FogRendererMixin", "field_4033", "F");
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/mixin/client/FogRendererMixin", "field_4032", "F");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "<init>", "(Lnet/minecraft/class_4184;FFF)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/FogEvents", "SET_COLOR", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "invoker", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "falleneden/aero/compat/event/client/FogEvents$SetColor");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/FogEvents$SetColor", "setColor", "(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "getRed", "()F", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/mixin/client/FogRendererMixin", "field_4034", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "getGreen", "()F", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/mixin/client/FogRendererMixin", "field_4033", "F");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$ColorData", "getBlue", "()F", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/mixin/client/FogRendererMixin", "field_4032", "F");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("args", "Lorg/spongepowered/asm/mixin/injection/invoke/arg/Args;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label6, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("renderDistanceChunks", "I", null, label0, label6, 4);
methodVisitor.visitLocalVariable("bossColorModifier", "F", null, label0, label6, 5);
methodVisitor.visitLocalVariable("data", "Lfalleneden/aero/compat/event/client/FogEvents$ColorData;", null, label1, label6, 6);
methodVisitor.visitMaxs(6, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "setupFog", "(Lnet/minecraft/class_4184;Lnet/minecraft/class_758$class_4596;FZFLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("fogType", 0);
methodVisitor.visitParameter("viewDistance", 0);
methodVisitor.visitParameter("thickFog", 0);
methodVisitor.visitParameter("tickDelta", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "setupFog");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "HEAD");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("cancellable", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/FogEvents", "SET_DENSITY", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "invoker", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "falleneden/aero/compat/event/client/FogEvents$SetDensity");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/FogEvents$SetDensity", "setDensity", "(Lnet/minecraft/class_4184;F)F", true);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitInsn(FCMPL);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(49, label3);
methodVisitor.visitLdcInsn(Float.valueOf("-8.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderFogStart", "(F)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(50, label4);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitLdcInsn(Float.valueOf("0.5"));
methodVisitor.visitInsn(FMUL);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderFogEnd", "(F)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(51, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/spongepowered/asm/mixin/injection/callback/CallbackInfo", "cancel", "()V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.FLOAT}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("fogType", "Lnet/minecraft/class_758$class_4596;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("viewDistance", "F", null, label0, label6, 2);
methodVisitor.visitLocalVariable("thickFog", "Z", null, label0, label6, 3);
methodVisitor.visitLocalVariable("tickDelta", "F", null, label0, label6, 4);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label6, 5);
methodVisitor.visitLocalVariable("density", "F", null, label1, label6, 6);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "fogRenderEvent", "(Lnet/minecraft/class_4184;Lnet/minecraft/class_758$class_4596;FZFLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lnet/minecraft/class_5636;Lnet/minecraft/class_1297;Lnet/minecraft/class_758$class_7285;)V", null, null);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("fogMode", 0);
methodVisitor.visitParameter("viewDistance", 0);
methodVisitor.visitParameter("thickFog", 0);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("fogType", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("fogData", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "setupFog");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "TAIL");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnum("locals", "Lorg/spongepowered/asm/mixin/injection/callback/LocalCapture;", "CAPTURE_FAILHARD");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitTypeInsn(NEW, "falleneden/aero/compat/event/client/FogEvents$FogData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_758$class_7285", "field_38340", "F");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_758$class_7285", "field_38341", "F");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_758$class_7285", "field_38342", "Lnet/minecraft/class_6854;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "<init>", "(FFLnet/minecraft/class_6854;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/FogEvents", "RENDER_FOG", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "invoker", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "falleneden/aero/compat/event/client/FogEvents$RenderFog");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_758$class_7285", "field_38340", "F");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_758$class_7285", "field_38341", "F");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_758$class_7285", "field_38342", "Lnet/minecraft/class_6854;");
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/FogEvents$RenderFog", "onFogRender", "(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(59, label3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "getNearPlaneDistance", "()F", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderFogStart", "(F)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(60, label4);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "getFarPlaneDistance", "()F", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderFogEnd", "(F)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(61, label5);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "falleneden/aero/compat/event/client/FogEvents$FogData", "getFogShape", "()Lnet/minecraft/class_6854;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "setShaderFogShape", "(Lnet/minecraft/class_6854;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(63, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"falleneden/aero/compat/event/client/FogEvents$FogData"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("fogMode", "Lnet/minecraft/class_758$class_4596;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("viewDistance", "F", null, label0, label6, 2);
methodVisitor.visitLocalVariable("thickFog", "Z", null, label0, label6, 3);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label6, 4);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label6, 5);
methodVisitor.visitLocalVariable("fogType", "Lnet/minecraft/class_5636;", null, label0, label6, 6);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label6, 7);
methodVisitor.visitLocalVariable("fogData", "Lnet/minecraft/class_758$class_7285;", null, label0, label6, 8);
methodVisitor.visitLocalVariable("data", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label1, label6, 9);
methodVisitor.visitMaxs(10, 10);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
