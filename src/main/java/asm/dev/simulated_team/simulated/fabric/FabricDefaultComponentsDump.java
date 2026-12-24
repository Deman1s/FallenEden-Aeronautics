package asm.dev.simulated_team.simulated.fabric;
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
public class FabricDefaultComponentsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/fabric/FabricDefaultComponents", null, "java/lang/Object", null);

classWriter.visitSource("FabricDefaultComponents.java", null);

classWriter.visitInnerClass("net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext", "net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents", "ModifyContext", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_9323$class_9324", "net/minecraft/class_9323", "class_9324", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_9326$class_9327", "net/minecraft/class_9326", "class_9327", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/util/Map$Entry", "java/util/Map", "Entry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/FabricDefaultComponents;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "adapter", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)Ljava/util/function/BiConsumer;", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)Ljava/util/function/BiConsumer<Lnet/minecraft/class_1935;Ljava/util/function/Consumer<Lnet/minecraft/class_9326$class_9327;>;>;", null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;)Ljava/util/function/BiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricDefaultComponents", "lambda$adapter$1", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;Lnet/minecraft/class_1935;Ljava/util/function/Consumer;)V", false), Type.getType("(Lnet/minecraft/class_1935;Ljava/util/function/Consumer;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("context", "Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "apply", "(Lnet/minecraft/class_9323$class_9324;Lnet/minecraft/class_9331;Ljava/util/Optional;)V", "<T:Ljava/lang/Object;>(Lnet/minecraft/class_9323$class_9324;Lnet/minecraft/class_9331<TT;>;Ljava/util/Optional<*>;)V", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "orElse", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9323$class_9324", "method_57840", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9323$class_9324;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9323$class_9324;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_9331;", "Lnet/minecraft/class_9331<TT;>;", label0, label2, 1);
methodVisitor.visitLocalVariable("value", "Ljava/util/Optional;", "Ljava/util/Optional<*>;", label0, label2, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$adapter$1", "(Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;Lnet/minecraft/class_1935;Ljava/util/function/Consumer;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitParameter("itemLike", 0);
methodVisitor.visitParameter("patchConsumer", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_1935", "method_8389", "()Lnet/minecraft/class_1792;", true);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricDefaultComponents", "lambda$adapter$0", "(Ljava/util/function/Consumer;Lnet/minecraft/class_9323$class_9324;)V", false), Type.getType("(Lnet/minecraft/class_9323$class_9324;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext", "modify", "(Lnet/minecraft/class_1792;Ljava/util/function/Consumer;)V", true);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("context", "Lnet/fabricmc/fabric/api/item/v1/DefaultItemComponentEvents$ModifyContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("itemLike", "Lnet/minecraft/class_1935;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("patchConsumer", "Ljava/util/function/Consumer;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$adapter$0", "(Ljava/util/function/Consumer;Lnet/minecraft/class_9323$class_9324;)V", null, null);
methodVisitor.visitParameter("patchConsumer", 0);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9326", "method_57841", "()Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Consumer", "accept", "(Ljava/lang/Object;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(30, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57852", "()Lnet/minecraft/class_9326;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326", "method_57846", "()Ljava/util/Set;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_9326$class_9327", "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Map$Entry");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(31, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getKey", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_9331");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getValue", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Optional");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/fabric/FabricDefaultComponents", "apply", "(Lnet/minecraft/class_9323$class_9324;Lnet/minecraft/class_9331;Ljava/util/Optional;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(32, label6);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(33, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("entry", "Ljava/util/Map$Entry;", "Ljava/util/Map$Entry<Lnet/minecraft/class_9331<*>;Ljava/util/Optional<*>;>;", label5, label6, 4);
methodVisitor.visitLocalVariable("patchConsumer", "Ljava/util/function/Consumer;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_9323$class_9324;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("patchBuilder", "Lnet/minecraft/class_9326$class_9327;", null, label1, label7, 2);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
