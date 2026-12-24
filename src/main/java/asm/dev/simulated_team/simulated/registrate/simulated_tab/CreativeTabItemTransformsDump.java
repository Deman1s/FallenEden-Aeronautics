package asm.dev.simulated_team.simulated.registrate.simulated_tab;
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
public class CreativeTabItemTransformsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", null, "java/lang/Object", null);

classWriter.visitSource("CreativeTabItemTransforms.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType");

classWriter.visitInnerClass("dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType", "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "VisibilityType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "ITEM_VISIBILITY", "Ljava/util/HashMap;", "Ljava/util/HashMap<Lnet/minecraft/class_1792;Ldev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms$VisibilityType;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "STACK_TRANSFORM", "Ljava/util/HashMap;", "Ljava/util/HashMap<Lnet/minecraft/class_1792;Ljava/util/function/Function<Lnet/minecraft/class_1792;Lnet/minecraft/class_1799;>;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "applyTransform", "(Lnet/minecraft/class_1799;)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "STACK_TRANSFORM", "Ljava/util/HashMap;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/HashMap", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/function/Function");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/function/Function"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1799");
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_1799"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1799;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("transform", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/minecraft/class_1792;Lnet/minecraft/class_1799;>;", label1, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "transformItem", "(Ljava/util/function/Function;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "<B:Lnet/minecraft/class_1792;R:Ljava/lang/Object;>(Ljava/util/function/Function<Lnet/minecraft/class_1792;Lnet/minecraft/class_1799;>;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lcom/tterrag/registrate/builders/ItemBuilder<TB;TR;>;>;", null);
methodVisitor.visitParameter("func", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ljava/util/function/Function;)Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "lambda$transformItem$1", "(Ljava/util/function/Function;Lcom/tterrag/registrate/builders/ItemBuilder;)Lcom/tterrag/registrate/builders/ItemBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/ItemBuilder;)Lcom/tterrag/registrate/builders/ItemBuilder;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("func", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/minecraft/class_1792;Lnet/minecraft/class_1799;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$transformItem$1", "(Ljava/util/function/Function;Lcom/tterrag/registrate/builders/ItemBuilder;)Lcom/tterrag/registrate/builders/ItemBuilder;", null, null);
methodVisitor.visitParameter("func", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41197", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/util/function/Function;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "lambda$transformItem$0", "(Ljava/util/function/Function;Lnet/minecraft/class_1792;)V", false), Type.getType("(Lnet/minecraft/class_1792;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "onRegisterAfter", "(Lnet/minecraft/class_5321;Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/ItemBuilder");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("func", "Ljava/util/function/Function;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/ItemBuilder;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$transformItem$0", "(Ljava/util/function/Function;Lnet/minecraft/class_1792;)V", null, null);
methodVisitor.visitParameter("func", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "STACK_TRANSFORM", "Ljava/util/HashMap;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792", "method_8389", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/HashMap", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("func", "Ljava/util/function/Function;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("i", "Lnet/minecraft/class_1792;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitTypeInsn(NEW, "java/util/HashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "ITEM_VISIBILITY", "Ljava/util/HashMap;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitTypeInsn(NEW, "java/util/HashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/CreativeTabItemTransforms", "STACK_TRANSFORM", "Ljava/util/HashMap;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
