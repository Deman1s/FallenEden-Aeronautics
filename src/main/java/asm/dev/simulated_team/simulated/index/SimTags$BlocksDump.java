package asm.dev.simulated_team.simulated.index;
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
public class SimTags$BlocksDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimTags$Blocks", null, "java/lang/Object", null);

classWriter.visitSource("SimTags.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimTags");

classWriter.visitInnerClass("com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "com/simibubi/create/foundation/data/TagGen", "CreateTagsProvider", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimTags$Blocks", "dev/simulated_team/simulated/index/SimTags", "Blocks", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "com/simibubi/create/foundation/data/TagGen", "CreateTagAppender", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2474$class_5124", "net/minecraft/class_2474", "class_5124", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/AllTags$AllBlockTags", "com/simibubi/create/AllTags", "AllBlockTags", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/tterrag/registrate/providers/RegistrateTagsProvider$TagAppender", "com/tterrag/registrate/providers/RegistrateTagsProvider", "TagAppender", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_6880$class_6883", "net/minecraft/class_6880", "class_6883", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AIRTIGHT", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SUPER_LIGHT", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "QUARTER_VOLUME", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LIGHT", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIODE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NON_MOVABLE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAMEPLATE_BLOCKS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SYMMETRIC_SAILS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HANDLES", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimTags$Blocks;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", "(Ljava/lang/String;)Lnet/minecraft/class_6862<Lnet/minecraft/class_2248;>;", null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41254", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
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
methodVisitor.visitLineNumber(55, label0);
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
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/tterrag/registrate/providers/ProviderType", "BLOCK_TAGS", "Lcom/tterrag/registrate/providers/ProviderType;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "genBlockTags", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/RegistrateTagsProvider$TagAppender;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "addDataGenerator", "(Lcom/tterrag/registrate/providers/ProviderType;Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/AbstractRegistrate;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(60, label1);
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
methodVisitor.visitLineNumber(63, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_2248", "method_40142", "()Lnet/minecraft/class_6880$class_6883;", false), Type.getType("(Lnet/minecraft/class_2248;)Lnet/minecraft/class_6880$class_6883;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "<init>", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;Ljava/util/function/Function;)V", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(64, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "NON_MOVABLE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(65, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "SUPER_LIGHT", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "NAMEPLATE_BLOCKS", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(66, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "SUPER_LIGHT", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "HANDLES", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(67, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllTags$AllBlockTags", "BRITTLE", "Lcom/simibubi/create/AllTags$AllBlockTags;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/AllTags$AllBlockTags", "tag", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "HANDLES", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(68, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3481", "field_33715", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "HANDLES", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(69, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllTags$AllBlockTags", "SAFE_NBT", "Lcom/simibubi/create/AllTags$AllBlockTags;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/AllTags$AllBlockTags", "tag", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "NAMEPLATE_BLOCKS", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(70, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("provIn", "Lcom/tterrag/registrate/providers/RegistrateTagsProvider;", "Lcom/tterrag/registrate/providers/RegistrateTagsProvider<Lnet/minecraft/class_2248;>;", label0, label8, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/simibubi/create/foundation/data/TagGen$CreateTagsProvider;", "Lcom/simibubi/create/foundation/data/TagGen$CreateTagsProvider<Lnet/minecraft/class_2248;>;", label1, label8, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitLdcInsn("airtight");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "AIRTIGHT", "Lnet/minecraft/class_6862;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitLdcInsn("sable");
methodVisitor.visitLdcInsn("super_light");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "SUPER_LIGHT", "Lnet/minecraft/class_6862;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitLdcInsn("sable");
methodVisitor.visitLdcInsn("quarter_volume");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "QUARTER_VOLUME", "Lnet/minecraft/class_6862;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(43, label3);
methodVisitor.visitLdcInsn("sable");
methodVisitor.visitLdcInsn("light");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "LIGHT", "Lnet/minecraft/class_6862;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(44, label4);
methodVisitor.visitLdcInsn("sable");
methodVisitor.visitLdcInsn("diode");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "DIODE", "Lnet/minecraft/class_6862;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(45, label5);
methodVisitor.visitLdcInsn("non_movable");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "NON_MOVABLE", "Lnet/minecraft/class_6862;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(46, label6);
methodVisitor.visitLdcInsn("nameplate_blocks");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "NAMEPLATE_BLOCKS", "Lnet/minecraft/class_6862;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(47, label7);
methodVisitor.visitLdcInsn("symmetric_sails");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "SYMMETRIC_SAILS", "Lnet/minecraft/class_6862;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(48, label8);
methodVisitor.visitLdcInsn("handles");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "HANDLES", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
