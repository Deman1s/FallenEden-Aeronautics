package asm.dev.ryanhcode.offroad.data;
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
public class OffroadTags$BlocksDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", null, "java/lang/Object", null);

classWriter.visitSource("OffroadTags.java", null);

classWriter.visitNestHost("dev/ryanhcode/offroad/data/OffroadTags");

classWriter.visitInnerClass("com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "com/simibubi/create/foundation/data/TagGen", "CreateTagsProvider", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/ryanhcode/offroad/data/OffroadTags$Blocks", "dev/ryanhcode/offroad/data/OffroadTags", "Blocks", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "com/simibubi/create/foundation/data/TagGen", "CreateTagAppender", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2474$class_5124", "net/minecraft/class_2474", "class_5124", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/tterrag/registrate/providers/RegistrateTagsProvider$TagAppender", "com/tterrag/registrate/providers/RegistrateTagsProvider", "TagAppender", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_6880$class_6883", "net/minecraft/class_6880", "class_6883", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BOREHEAD_EFFECTIVE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BOREHEAD_SUPER_EFFECTIVE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/data/OffroadTags$Blocks;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", "(Ljava/lang/String;)Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41254", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862;", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
methodVisitor.visitParameter("namespace", 0);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41254", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("namespace", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_STATIC, "addGenerators", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/Offroad", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/tterrag/registrate/providers/ProviderType", "BLOCK_TAGS", "Lcom/tterrag/registrate/providers/ProviderType;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "genBlockTags", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/RegistrateTagsProvider$TagAppender;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "addDataGenerator", "(Lcom/tterrag/registrate/providers/ProviderType;Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/AbstractRegistrate;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "genBlockTags", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;)V", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider<Lnet/minecraft/class_2248;>;)V", null);
methodVisitor.visitParameter("provIn", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_2248", "method_40142", "()Lnet/minecraft/class_6880$class_6883;", false), Type.getType("(Lnet/minecraft/class_2248;)Lnet/minecraft/class_6880$class_6883;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "<init>", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;Ljava/util/function/Function;)V", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(36, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "BOREHEAD_EFFECTIVE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41254", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("c");
methodVisitor.visitLdcInsn("ores");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(37, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "BOREHEAD_SUPER_EFFECTIVE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_22109", "Lnet/minecraft/class_2248;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "add", "(Ljava/lang/Object;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(38, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("provIn", "Lcom/tterrag/registrate/providers/RegistrateTagsProvider;", "Lcom/tterrag/registrate/providers/RegistrateTagsProvider<Lnet/minecraft/class_2248;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/simibubi/create/foundation/data/TagGen$CreateTagsProvider;", "Lcom/simibubi/create/foundation/data/TagGen$CreateTagsProvider<Lnet/minecraft/class_2248;>;", label1, label4, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitLdcInsn("borehead_effective");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "BOREHEAD_EFFECTIVE", "Lnet/minecraft/class_6862;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitLdcInsn("borehead_super_effective");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/data/OffroadTags$Blocks", "BOREHEAD_SUPER_EFFECTIVE", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
