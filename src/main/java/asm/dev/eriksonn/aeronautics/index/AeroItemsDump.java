package asm.dev.eriksonn.aeronautics.index;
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
public class AeroItemsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroItems", null, "java/lang/Object", null);

classWriter.visitSource("AeroItems.java", null);

classWriter.visitInnerClass("net/minecraft/class_1792$class_1793", "net/minecraft/class_1792", "class_1793", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "dev/eriksonn/aeronautics/index/AeroTags", "ItemTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AVIATORS_GOGGLES", "Lcom/tterrag/registrate/util/entry/ItemEntry;", "Lcom/tterrag/registrate/util/entry/ItemEntry<Ldev/eriksonn/aeronautics/content/items/AviatorsGogglesItem;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "MUSIC_DISC_CLOUD_SKIPPER", "Lcom/tterrag/registrate/util/entry/ItemEntry;", "Lcom/tterrag/registrate/util/entry/ItemEntry<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "ENDSTONE_POWDER", "Lcom/tterrag/registrate/util/entry/ItemEntry;", "Lcom/tterrag/registrate/util/entry/ItemEntry<Lnet/minecraft/class_1792;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroItems;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "ingredient", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/util/entry/ItemEntry;", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lnet/minecraft/class_1792$class_1793;>;)Lcom/tterrag/registrate/util/entry/ItemEntry<Lnet/minecraft/class_1792;>;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("poperator", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_1792", "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "item", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "register", "()Lcom/tterrag/registrate/util/entry/ItemEntry;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("poperator", "Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", "Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator<Lnet/minecraft/class_1792$class_1793;>;", label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "LEVITATING", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Levitating", "END_STONE", "Ldev/eriksonn/aeronautics/content/components/Levitating;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_57349", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_1792$class_1793;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", null, null);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_7889", "(I)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1814", "field_8903", "Lnet/minecraft/class_1814;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_7894", "(Lnet/minecraft/class_1814;)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_52176", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("cloud_skipper");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_5321", "method_29179", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_5321;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_60745", "(Lnet/minecraft/class_5321;)Lnet/minecraft/class_1792$class_1793;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "LEVITATING", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Levitating", "DEFAULT", "Ldev/eriksonn/aeronautics/content/components/Levitating;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(42, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1792$class_1793", "method_57349", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_1792$class_1793;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(39, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("p", "Lnet/minecraft/class_1792$class_1793;", null, label0, label5, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", null, null);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7800", "field_40642", "Lnet/minecraft/class_7800;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1935");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2450", "method_10448", "(Lnet/minecraft/class_7800;Lnet/minecraft/class_1935;I)Lnet/minecraft/class_2450;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "LEATHERS", "Lnet/minecraft/class_6862;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10446", "(Lnet/minecraft/class_6862;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "GOGGLES", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(29, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10454", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitLdcInsn("has_ingredient");
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/AllItems", "GOGGLES", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "has", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_175;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10442", "(Ljava/lang/String;Lnet/minecraft/class_175;)Lnet/minecraft/class_2450;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(31, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateRecipeProvider", "getCallback", "()Lnet/minecraft/class_8790;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2450", "method_10431", "(Lnet/minecraft/class_8790;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(27, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;", null, label0, label6, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "getRegistrate", "()Ldev/eriksonn/aeronautics/registry/AeroRegistrate;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("aviators_goggles");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/items/AviatorsGogglesItem", "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Ldev/eriksonn/aeronautics/content/items/AviatorsGogglesItem;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "item", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitLdcInsn("Aviator's Goggles");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "lang", "(Ljava/lang/String;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "lambda$static$0", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateRecipeProvider;)V")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "recipe", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "ARMORS", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(33, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "HEAD_ARMOR", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(34, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3489", "field_28041", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(35, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(36, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "register", "()Lcom/tterrag/registrate/util/entry/ItemEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "AVIATORS_GOGGLES", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(37, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("music_disc_cloud_skipper");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "net/minecraft/class_1792", "<init>", "(Lnet/minecraft/class_1792$class_1793;)V", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "item", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "lambda$static$1", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;")});
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(38, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "properties", "(Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_6862");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "MUSIC_DISCS", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(AASTORE);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(44, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "tag", "([Lnet/minecraft/class_6862;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitLdcInsn("Music Disc");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(45, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "lang", "(Ljava/lang/String;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(46, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "register", "()Lcom/tterrag/registrate/util/entry/ItemEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "MUSIC_DISC_CLOUD_SKIPPER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(47, label13);
methodVisitor.visitLdcInsn("end_stone_powder");
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "lambda$static$2", "(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;", false), Type.getType("(Lnet/minecraft/class_1792$class_1793;)Lnet/minecraft/class_1792$class_1793;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "ingredient", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullUnaryOperator;)Lcom/tterrag/registrate/util/entry/ItemEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "ENDSTONE_POWDER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
