package asm.falleneden.aero.compat.event.common;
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
public class AddPackFindersCallbackDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "falleneden/aero/compat/event/common/AddPackFindersCallback", null, "java/lang/Object", null);

classWriter.visitSource("AddPackFindersCallback.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "EVENT", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/common/AddPackFindersCallback;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "addPack", "(Ljava/util/function/Consumer;)V", "(Ljava/util/function/Consumer<Lnet/minecraft/class_3285;>;)V", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "([Lfalleneden/aero/compat/event/common/AddPackFindersCallback;)Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("addPack", "([Lfalleneden/aero/compat/event/common/AddPackFindersCallback;)Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/util/function/Consumer;)V"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/common/AddPackFindersCallback", "lambda$static$0", "([Lfalleneden/aero/compat/event/common/AddPackFindersCallback;Ljava/util/function/Consumer;)V", true), Type.getType("(Ljava/util/function/Consumer;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "([Lfalleneden/aero/compat/event/common/AddPackFindersCallback;Ljava/util/function/Consumer;)V", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("sources", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(12, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/common/AddPackFindersCallback", "addPack", "(Ljava/util/function/Consumer;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(11, label4);
methodVisitor.visitIincInsn(4, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(14, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("e", "Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", null, label3, label4, 5);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("sources", "Ljava/util/function/Consumer;", null, label0, label5, 1);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/common/AddPackFindersCallback;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/common/AddPackFindersCallback", "lambda$static$1", "([Lfalleneden/aero/compat/event/common/AddPackFindersCallback;)Lfalleneden/aero/compat/event/common/AddPackFindersCallback;", true), Type.getType("([Lfalleneden/aero/compat/event/common/AddPackFindersCallback;)Lfalleneden/aero/compat/event/common/AddPackFindersCallback;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/common/AddPackFindersCallback", "EVENT", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
