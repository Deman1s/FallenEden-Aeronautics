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
public class InteractEventsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "falleneden/aero/compat/event/client/InteractEvents", null, "java/lang/Object", null);

classWriter.visitSource("InteractEvents.java", null);

classWriter.visitNestMember("falleneden/aero/compat/event/client/InteractEvents$Pick");

classWriter.visitNestMember("falleneden/aero/compat/event/client/InteractEvents$Attack");

classWriter.visitNestMember("falleneden/aero/compat/event/client/InteractEvents$Use");

classWriter.visitInnerClass("falleneden/aero/compat/event/client/InteractEvents$Pick", "falleneden/aero/compat/event/client/InteractEvents", "Pick", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/InteractEvents$Attack", "falleneden/aero/compat/event/client/InteractEvents", "Attack", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/InteractEvents$Use", "falleneden/aero/compat/event/client/InteractEvents", "Use", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "USE", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/client/InteractEvents$Use;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ATTACK", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/client/InteractEvents$Attack;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PICK", "Lnet/fabricmc/fabric/api/event/Event;", "Lnet/fabricmc/fabric/api/event/Event<Lfalleneden/aero/compat/event/client/InteractEvents$Pick;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lfalleneden/aero/compat/event/client/InteractEvents;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "([Lfalleneden/aero/compat/event/client/InteractEvents$Pick;)Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("onPick", "([Lfalleneden/aero/compat/event/client/InteractEvents$Pick;)Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/InteractEvents", "lambda$static$4", "([Lfalleneden/aero/compat/event/client/InteractEvents$Pick;Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Z", false), Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Z")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "([Lfalleneden/aero/compat/event/client/InteractEvents$Pick;Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Z", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("mc", 0);
methodVisitor.visitParameter("hit", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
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
methodVisitor.visitLineNumber(47, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/InteractEvents$Pick", "onPick", "(Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(48, label5);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(46, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(5, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(51, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("callback", "Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", null, label3, label4, 6);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("mc", "Lnet/minecraft/class_310;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("hit", "Lnet/minecraft/class_239;", null, label0, label6, 2);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "([Lfalleneden/aero/compat/event/client/InteractEvents$Attack;)Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("onAttack", "([Lfalleneden/aero/compat/event/client/InteractEvents$Attack;)Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Lnet/minecraft/class_1269;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/InteractEvents", "lambda$static$2", "([Lfalleneden/aero/compat/event/client/InteractEvents$Attack;Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Lnet/minecraft/class_1269;", false), Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Lnet/minecraft/class_1269;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "([Lfalleneden/aero/compat/event/client/InteractEvents$Attack;Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("mc", 0);
methodVisitor.visitParameter("hit", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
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
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/InteractEvents$Attack", "onAttack", "(Lnet/minecraft/class_310;Lnet/minecraft/class_239;)Lnet/minecraft/class_1269;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(35, label4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(36, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(33, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(5, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(39, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("result", "Lnet/minecraft/class_1269;", null, label4, label5, 7);
methodVisitor.visitLocalVariable("callback", "Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", null, label3, label5, 6);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("mc", "Lnet/minecraft/class_310;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("hit", "Lnet/minecraft/class_239;", null, label0, label7, 2);
methodVisitor.visitMaxs(3, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "([Lfalleneden/aero/compat/event/client/InteractEvents$Use;)Lfalleneden/aero/compat/event/client/InteractEvents$Use;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("onUse", "([Lfalleneden/aero/compat/event/client/InteractEvents$Use;)Lfalleneden/aero/compat/event/client/InteractEvents$Use;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/InteractEvents", "lambda$static$0", "([Lfalleneden/aero/compat/event/client/InteractEvents$Use;Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", false), Type.getType("(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/InteractEvents$Use;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "([Lfalleneden/aero/compat/event/client/InteractEvents$Use;Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitParameter("callbacks", 0);
methodVisitor.visitParameter("mc", 0);
methodVisitor.visitParameter("hit", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 5);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lfalleneden/aero/compat/event/client/InteractEvents$Use;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 5);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(21, label3);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "falleneden/aero/compat/event/client/InteractEvents$Use", "onUse", "(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", true);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(22, label4);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(23, label6);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(20, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(6, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(26, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1269", "field_5811", "Lnet/minecraft/class_1269;");
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("result", "Lnet/minecraft/class_1269;", null, label4, label5, 8);
methodVisitor.visitLocalVariable("callback", "Lfalleneden/aero/compat/event/client/InteractEvents$Use;", null, label3, label5, 7);
methodVisitor.visitLocalVariable("callbacks", "[Lfalleneden/aero/compat/event/client/InteractEvents$Use;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("mc", "Lnet/minecraft/class_310;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("hit", "Lnet/minecraft/class_239;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label7, 3);
methodVisitor.visitMaxs(4, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/client/InteractEvents$Use;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/InteractEvents", "lambda$static$1", "([Lfalleneden/aero/compat/event/client/InteractEvents$Use;)Lfalleneden/aero/compat/event/client/InteractEvents$Use;", false), Type.getType("([Lfalleneden/aero/compat/event/client/InteractEvents$Use;)Lfalleneden/aero/compat/event/client/InteractEvents$Use;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/client/InteractEvents", "USE", "Lnet/fabricmc/fabric/api/event/Event;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/client/InteractEvents$Attack;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/InteractEvents", "lambda$static$3", "([Lfalleneden/aero/compat/event/client/InteractEvents$Attack;)Lfalleneden/aero/compat/event/client/InteractEvents$Attack;", false), Type.getType("([Lfalleneden/aero/compat/event/client/InteractEvents$Attack;)Lfalleneden/aero/compat/event/client/InteractEvents$Attack;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/client/InteractEvents", "ATTACK", "Lnet/fabricmc/fabric/api/event/Event;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(45, label2);
methodVisitor.visitLdcInsn(Type.getType("Lfalleneden/aero/compat/event/client/InteractEvents$Pick;"));
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "falleneden/aero/compat/event/client/InteractEvents", "lambda$static$5", "([Lfalleneden/aero/compat/event/client/InteractEvents$Pick;)Lfalleneden/aero/compat/event/client/InteractEvents$Pick;", false), Type.getType("([Lfalleneden/aero/compat/event/client/InteractEvents$Pick;)Lfalleneden/aero/compat/event/client/InteractEvents$Pick;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/fabricmc/fabric/api/event/EventFactory", "createArrayBacked", "(Ljava/lang/Class;Ljava/util/function/Function;)Lnet/fabricmc/fabric/api/event/Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "falleneden/aero/compat/event/client/InteractEvents", "PICK", "Lnet/fabricmc/fabric/api/event/Event;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
