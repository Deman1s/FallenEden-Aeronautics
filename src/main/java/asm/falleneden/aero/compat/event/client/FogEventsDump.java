package asm.falleneden.aero.compat.event.client;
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
public class FogEventsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "falleneden/aero/compat/event/client/FogEvents", null, "java/lang/Object", null);

classWriter.visitSource("FogEvents.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lnet/fabricmc/api/Environment;", false);
annotationVisitor0.visitEnum("value", "Lnet/fabricmc/api/EnvType;", "CLIENT");
annotationVisitor0.visitEnd();
}
classWriter.visitNestMember("falleneden/aero/compat/event/client/FogEvents$ColorData");

classWriter.visitNestMember("falleneden/aero/compat/event/client/FogEvents$FogData");

classWriter.visitNestMember("falleneden/aero/compat/event/client/FogEvents$RenderFog");

classWriter.visitNestMember("falleneden/aero/compat/event/client/FogEvents$SetColor");

classWriter.visitNestMember("falleneden/aero/compat/event/client/FogEvents$SetDensity");

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$RenderFog", "falleneden/aero/compat/event/client/FogEvents", "RenderFog", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_758$class_4596", "net/minecraft/class_758", "class_4596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$FogData", "falleneden/aero/compat/event/client/FogEvents", "FogData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$SetColor", "falleneden/aero/compat/event/client/FogEvents", "SetColor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$ColorData", "falleneden/aero/compat/event/client/FogEvents", "ColorData", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$SetDensity", "falleneden/aero/compat/event/client/FogEvents", "SetDensity", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SET_DENSITY", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SET_COLOR", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/client/FogEvents$SetColor;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "RENDER_FOG", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/FogEvents;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "([Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;)Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("onFogRender", "([Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;)Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/FogEvents", "lambda$static$4", "([Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", false), Type.getType("(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "([Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("mode", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("camera", 0);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitParameter("renderDistance", 0);
methodVisitor.visitParameter("nearDistance", 0);
methodVisitor.visitParameter("farDistance", 0);
methodVisitor.visitParameter("shape", 0);
methodVisitor.visitParameter("fogData", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 10);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 11);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 12);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 12);
methodVisitor.visitVarInsn(ILOAD, 11);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitVarInsn(ILOAD, 12);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/FogEvents$RenderFog", "onFogRender", "(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(31, label5);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(29, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(12, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("callback", "Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", null, label3, label4, 13);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("mode", "Lnet/minecraft/class_758$class_4596;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_5636;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("camera", "Lnet/minecraft/class_4184;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label6, 4);
methodVisitor.visitLocalVariable("renderDistance", "F", null, label0, label6, 5);
methodVisitor.visitLocalVariable("nearDistance", "F", null, label0, label6, 6);
methodVisitor.visitLocalVariable("farDistance", "F", null, label0, label6, 7);
methodVisitor.visitLocalVariable("shape", "Lnet/minecraft/class_6854;", null, label0, label6, 8);
methodVisitor.visitLocalVariable("fogData", "Lfalleneden/aero/compat/event/client/FogEvents$FogData;", null, label0, label6, 9);
methodVisitor.visitMaxs(10, 14);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "([Lfalleneden/aero/compat/event/client/FogEvents$SetColor;)Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("setColor", "([Lfalleneden/aero/compat/event/client/FogEvents$SetColor;)Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/FogEvents", "lambda$static$2", "([Lfalleneden/aero/compat/event/client/FogEvents$SetColor;Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V", false), Type.getType("(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "([Lfalleneden/aero/compat/event/client/FogEvents$SetColor;Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(24, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/FogEvents$SetColor", "setColor", "(Lfalleneden/aero/compat/event/client/FogEvents$ColorData;F)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitIincInsn(5, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(26, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("callback", "Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", null, label3, label4, 6);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("data", "Lfalleneden/aero/compat/event/client/FogEvents$ColorData;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label5, 2);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "([Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;)Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("setDensity", "([Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;)Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_4184;F)F"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/FogEvents", "lambda$static$0", "([Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;Lnet/minecraft/class_4184;F)F", false), Type.getType("(Lnet/minecraft/class_4184;F)F")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "([Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;Lnet/minecraft/class_4184;F)F", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("info", 0);
methodVisitor.visitParameter("density", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(17, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/FogEvents$SetDensity", "setDensity", "(Lnet/minecraft/class_4184;F)F", true);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(19, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInsn(FRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("callback", "Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", null, label3, label2, 6);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("info", "Lnet/minecraft/class_4184;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("density", "F", null, label0, label4, 2);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/FogEvents", "lambda$static$1", "([Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;)Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;", false), Type.getType("([Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;)Lfalleneden/aero/compat/event/client/FogEvents$SetDensity;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/client/FogEvents", "SET_DENSITY", "Lnet/fabricmc/fabric/api/event/Event;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(22, label1);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/client/FogEvents$SetColor;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/FogEvents", "lambda$static$3", "([Lfalleneden/aero/compat/event/client/FogEvents$SetColor;)Lfalleneden/aero/compat/event/client/FogEvents$SetColor;", false), Type.getType("([Lfalleneden/aero/compat/event/client/FogEvents$SetColor;)Lfalleneden/aero/compat/event/client/FogEvents$SetColor;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/client/FogEvents", "SET_COLOR", "Lnet/fabricmc/fabric/api/event/Event;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/FogEvents", "lambda$static$5", "([Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;)Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;", false), Type.getType("([Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;)Lfalleneden/aero/compat/event/client/FogEvents$RenderFog;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/client/FogEvents", "RENDER_FOG", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
