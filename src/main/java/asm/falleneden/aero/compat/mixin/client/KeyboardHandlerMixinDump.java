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
public class KeyboardHandlerMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "falleneden/aero/compat/mixin/client/KeyboardHandlerMixin", null, "java/lang/Object", null);

classWriter.visitSource("KeyboardHandlerMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lnet/fabricmc/api/Environment;", false);
annotationVisitor0.visitEnum("value", "Lnet/fabricmc/api/EnvType;", "CLIENT");
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_309;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/spongepowered/asm/mixin/injection/At$Shift", "org/spongepowered/asm/mixin/injection/At", "Shift", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/mixin/client/KeyboardHandlerMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "port_lib$onHandleKeyInput", "(JIIIILorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("window", 0);
methodVisitor.visitParameter("key", 0);
methodVisitor.visitParameter("scancode", 0);
methodVisitor.visitParameter("action", 0);
methodVisitor.visitParameter("mods", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "keyPress");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("slice");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/Slice;");
{
AnnotationVisitor annotationVisitor3 = annotationVisitor2.visitAnnotation("from", "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor3.visit("value", "RETURN");
annotationVisitor3.visit("ordinal", Integer.valueOf(0));
annotationVisitor3.visitEnum("shift", "Lorg/spongepowered/asm/mixin/injection/At$Shift;", "AFTER");
annotationVisitor3.visitEnd();
}
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "RETURN");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "falleneden/aero/compat/event/client/KeyInputCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/fabricmc/fabric/api/event/Event", "invoker", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "falleneden/aero/compat/event/client/KeyInputCallback");
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/KeyInputCallback", "onKeyInput", "(IIII)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/mixin/client/KeyboardHandlerMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("window", "J", null, label0, label2, 1);
methodVisitor.visitLocalVariable("key", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("scancode", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("action", "I", null, label0, label2, 5);
methodVisitor.visitLocalVariable("mods", "I", null, label0, label2, 6);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label2, 7);
methodVisitor.visitMaxs(5, 8);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
