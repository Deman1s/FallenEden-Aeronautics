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
public class SimTags$ItemsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimTags$Items", null, "java/lang/Object", null);

classWriter.visitSource("SimTags.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimTags");

classWriter.visitInnerClass("com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "com/simibubi/create/foundation/data/TagGen", "CreateTagsProvider", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimTags$Items", "dev/simulated_team/simulated/index/SimTags", "Items", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "com/simibubi/create/foundation/data/TagGen", "CreateTagAppender", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2474$class_5124", "net/minecraft/class_2474", "class_5124", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_6880$class_6883", "net/minecraft/class_6880", "class_6883", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STONE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "REDSTONE_DUST", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SLIME_BALLS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AMETHYST_SHARDS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAMEPLATE_ITEMS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROTATE_WITH_NAV_ARROW", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DESTROYS_ROPE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MERGING_GLUE", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LASER_POINTER_LENS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LASER_POINTER_RAINBOW", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HANDLE_VARIANTS", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPRING_ADJUSTER", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimTags$Items;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", "(Ljava/lang/String;)Lnet/minecraft/class_6862<Lnet/minecraft/class_1792;>;", null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41197", "Lnet/minecraft/class_5321;");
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "addGenerators", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(92, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/tterrag/registrate/providers/ProviderType", "ITEM_TAGS", "Lcom/tterrag/registrate/providers/ProviderType;");
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "genItemTags", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "addDataGenerator", "(Lcom/tterrag/registrate/providers/ProviderType;Lcom/tterrag/registrate/util/nullness/NonNullConsumer;)Lcom/tterrag/registrate/AbstractRegistrate;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(93, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "genItemTags", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;)V", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider<Lnet/minecraft/class_1792;>;)V", null);
methodVisitor.visitParameter("provIn", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "net/minecraft/class_1792", "method_40131", "()Lnet/minecraft/class_6880$class_6883;", false), Type.getType("(Lnet/minecraft/class_1792;)Lnet/minecraft/class_6880$class_6883;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "<init>", "(Lcom/tterrag/registrate/providers/RegistrateTagsProvider;Ljava/util/function/Function;)V", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(97, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "ROTATE_WITH_NAV_ARROW", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_1792");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8251", "Lnet/minecraft/class_1792;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_38747", "Lnet/minecraft/class_1792;");
methodVisitor.visitInsn(AASTORE);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(98, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "add", "([Ljava/lang/Object;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitLdcInsn("naturescompass");
methodVisitor.visitLdcInsn("naturescompass");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(99, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_35922", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(100, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "ROTATE_WITH_NAV_ARROW", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitLdcInsn("explorerscompass");
methodVisitor.visitLdcInsn("explorerscompass");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_35922", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(101, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "DESTROYS_ROPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8868", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "add", "(Ljava/lang/Object;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "WRENCH", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "method_8389", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "add", "(Ljava/lang/Object;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(102, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "MERGING_GLUE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "SLIME_BALLS", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(103, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "LASER_POINTER_LENS", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "AMETHYST_SHARDS", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "method_26792", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2474$class_5124;", false);
methodVisitor.visitInsn(POP);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(104, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "LASER_POINTER_RAINBOW", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8137", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "add", "(Ljava/lang/Object;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitInsn(POP);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(105, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "SPRING_ADJUSTER", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagsProvider", "tag", "(Lnet/minecraft/class_6862;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "IRON_SHEET", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/ItemEntry", "method_8389", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/TagGen$CreateTagAppender", "add", "(Ljava/lang/Object;)Lcom/simibubi/create/foundation/data/TagGen$CreateTagAppender;", false);
methodVisitor.visitInsn(POP);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(106, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("provIn", "Lcom/tterrag/registrate/providers/RegistrateTagsProvider;", "Lcom/tterrag/registrate/providers/RegistrateTagsProvider<Lnet/minecraft/class_1792;>;", label0, label11, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/simibubi/create/foundation/data/TagGen$CreateTagsProvider;", "Lcom/simibubi/create/foundation/data/TagGen$CreateTagsProvider<Lnet/minecraft/class_1792;>;", label1, label11, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41197", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("c");
methodVisitor.visitLdcInsn("stones");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "STONE", "Lnet/minecraft/class_6862;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(75, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41197", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("c");
methodVisitor.visitLdcInsn("dusts/redstone");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "REDSTONE_DUST", "Lnet/minecraft/class_6862;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(76, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41197", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("c");
methodVisitor.visitLdcInsn("slime_balls");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "SLIME_BALLS", "Lnet/minecraft/class_6862;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(77, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41197", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("c");
methodVisitor.visitLdcInsn("gems/amethyst");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "AMETHYST_SHARDS", "Lnet/minecraft/class_6862;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(78, label4);
methodVisitor.visitLdcInsn("nameplate_items");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "NAMEPLATE_ITEMS", "Lnet/minecraft/class_6862;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(79, label5);
methodVisitor.visitLdcInsn("rotate_with_nav_arrow");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "ROTATE_WITH_NAV_ARROW", "Lnet/minecraft/class_6862;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(80, label6);
methodVisitor.visitLdcInsn("destroys_rope");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "DESTROYS_ROPE", "Lnet/minecraft/class_6862;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(81, label7);
methodVisitor.visitLdcInsn("merging_glue");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "MERGING_GLUE", "Lnet/minecraft/class_6862;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(82, label8);
methodVisitor.visitLdcInsn("laser_point_lens");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "LASER_POINTER_LENS", "Lnet/minecraft/class_6862;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(83, label9);
methodVisitor.visitLdcInsn("laser_point_rainbow");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "LASER_POINTER_RAINBOW", "Lnet/minecraft/class_6862;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(84, label10);
methodVisitor.visitLdcInsn("handle_variants");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "HANDLE_VARIANTS", "Lnet/minecraft/class_6862;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(85, label11);
methodVisitor.visitLdcInsn("spring_adjuster");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "create", "(Ljava/lang/String;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "SPRING_ADJUSTER", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
