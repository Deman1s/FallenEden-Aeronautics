package asm.dev.simulated_team.simulated.data.advancements;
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
public class SimulatedAdvancement$BuilderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", null, "java/lang/Object", null);

classWriter.visitSource("SimulatedAdvancement.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement");

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "Builder", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "TaskType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_4711$class_4712", "net/minecraft/class_4711", "class_4712", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2066$class_2068", "net/minecraft/class_2066", "class_2068", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2073$class_2074", "net/minecraft/class_2073", "class_2074", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_161$class_162", "net/minecraft/class_161", "class_162", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "type", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "externalTrigger", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "keyIndex", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "icon", "Lnet/minecraft/class_1799;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)V", null, null);
methodVisitor.visitParameter("this$0", ACC_FINAL | ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NORMAL", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "type", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(143, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "type", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(144, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("other", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(148, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "parent", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(149, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("other", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry<*>;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemProviderEntry", "asStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("item", "Lcom/tterrag/registrate/util/entry/ItemProviderEntry;", "Lcom/tterrag/registrate/util/entry/ItemProviderEntry<*>;", label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "icon", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(157, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_1799");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1799", "<init>", "(Lnet/minecraft/class_1935;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1935;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "icon", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(161, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "Lnet/minecraft/class_1799;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(162, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("title", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "title", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(167, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("title", "Ljava/lang/String;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("description", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(171, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "description", "Ljava/lang/String;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(172, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("description", "Ljava/lang/String;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whenBlockPlaced", "(Lnet/minecraft/class_2248;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(176, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_4711$class_4712", "method_51710", "(Lnet/minecraft/class_2248;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("block", "Lnet/minecraft/class_2248;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(180, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_1935");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "Lnet/minecraft/class_1799;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2066$class_2068", "method_8959", "([Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whenIconPlaced", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(184, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "Lnet/minecraft/class_1799;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_1747");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1747");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(185, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1747", "method_7711", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_4711$class_4712", "method_51710", "(Lnet/minecraft/class_2248;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(186, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(184, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("blockItem", "Lnet/minecraft/class_1747;", null, label2, label1, 1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label4, 0);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whenItemCollected", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry<*>;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(190, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemProviderEntry", "asStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenItemCollected", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("item", "Lcom/tterrag/registrate/util/entry/ItemProviderEntry;", "Lcom/tterrag/registrate/util/entry/ItemProviderEntry<*>;", label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whenItemCollected", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("itemProvider", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(194, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_1935");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2066$class_2068", "method_8959", "([Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("itemProvider", "Lnet/minecraft/class_1935;", null, label0, label1, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "whenItemCollected", "(Lnet/minecraft/class_6862;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", "(Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(198, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_2073");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(200, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2073$class_2074", "method_8973", "()Lnet/minecraft/class_2073$class_2074;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2073$class_2074", "method_8975", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2073$class_2074;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2073$class_2074", "method_8976", "()Lnet/minecraft/class_2073;", false);
methodVisitor.visitInsn(AASTORE);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(199, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2066$class_2068", "method_8957", "([Lnet/minecraft/class_2073;)Lnet/minecraft/class_175;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(198, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", label0, label4, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "awardedForFree", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(206, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_1935");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2066$class_2068", "method_8959", "([Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "externalTrigger", "(Lnet/minecraft/class_175;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", "(Lnet/minecraft/class_175<+Lnet/minecraft/class_184;>;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null);
methodVisitor.visitParameter("trigger", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(210, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "this$0", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "builder", "Lnet/minecraft/class_161$class_162;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "keyIndex", "I");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "valueOf", "(I)Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_161$class_162", "method_705", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_161$class_162;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(211, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "externalTrigger", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(212, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "keyIndex", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "keyIndex", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(213, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("trigger", "Lnet/minecraft/class_175;", "Lnet/minecraft/class_175<+Lnet/minecraft/class_184;>;", label0, label4, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
