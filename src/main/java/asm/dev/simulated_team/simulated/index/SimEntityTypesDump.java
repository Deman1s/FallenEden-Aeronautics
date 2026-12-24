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
public class SimEntityTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimEntityTypes", null, "java/lang/Object", null);

classWriter.visitSource("SimEntityTypes.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "dev/simulated_team/simulated/index/SimEntityTypes", "EntityLoaderData", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1299$class_4049", "net/minecraft/class_1299", "class_4049", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_5617$class_5618", "net/minecraft/class_5617", "class_5618", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/EntityEntry;", "Lcom/tterrag/registrate/util/entry/EntityEntry<Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PLUNGER", "Lcom/tterrag/registrate/util/entry/EntityEntry;", "Lcom/tterrag/registrate/util/entry/EntityEntry<Ldev/simulated_team/simulated/content/entities/launched_plunger/LaunchedPlungerEntity;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONTRAPTION_DIAGRAM", "Lcom/tterrag/registrate/util/entry/EntityEntry;", "Lcom/tterrag/registrate/util/entry/EntityEntry<Ldev/simulated_team/simulated/content/entities/diagram/DiagramEntity;>;", null);
fieldVisitor.visitEnd();
}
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimEntityTypes;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "applyLoaderSpecificTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", "<T:Lnet/minecraft/class_1297;P:Ljava/lang/Object;>(Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitParameter("data", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimEntityService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimEntityService;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimEntityService", "loaderEntityTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/EntityBuilder;", "Lcom/tterrag/registrate/builders/EntityBuilder<TT;TP;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("data", "Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "<init>", "(IIFFFZZZ)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "applyLoaderSpecificTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/EntityBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(11, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/entities/diagram/DiagramEntityRenderer", "<init>", "(Lnet/minecraft/class_5617$class_5618;)V", false), Type.getType("(Lnet/minecraft/class_5617$class_5618;)Lnet/minecraft/class_897;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitLdcInsn(Float.valueOf("0.5"));
methodVisitor.visitLdcInsn(Float.valueOf("0.5"));
methodVisitor.visitLdcInsn(Float.valueOf("0.25"));
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "<init>", "(IIFFFZZZ)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "applyLoaderSpecificTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/EntityBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(11, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/entities/launched_plunger/LaunchedPlungerEntityRenderer", "<init>", "(Lnet/minecraft/class_5617$class_5618;)V", false), Type.getType("(Lnet/minecraft/class_5617$class_5618;)Lnet/minecraft/class_897;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;", null, null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData");
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitLdcInsn(Integer.valueOf(2147483647));
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitLdcInsn(Float.valueOf("0.1"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData", "<init>", "(IIFFFZZZ)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "applyLoaderSpecificTransform", "(Lcom/tterrag/registrate/builders/EntityBuilder;Ldev/simulated_team/simulated/index/SimEntityTypes$EntityLoaderData;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("builder", "Lcom/tterrag/registrate/builders/EntityBuilder;", null, label0, label1, 0);
methodVisitor.visitMaxs(11, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueRenderer", "<init>", "(Lnet/minecraft/class_5617$class_5618;)V", false), Type.getType("(Lnet/minecraft/class_5617$class_5618;)Lnet/minecraft/class_897;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("honey_glue");
methodVisitor.visitInvokeDynamicInsn("create", "()Lnet/minecraft/class_1299$class_4049;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Lnet/minecraft/class_1297;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity", "create", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;", false), Type.getType("(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/honey_glue/HoneyGlueEntity;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1311", "field_17715", "Lnet/minecraft/class_1311;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "entity", "(Ljava/lang/String;Lnet/minecraft/class_1299$class_4049;Lnet/minecraft/class_1311;)Lcom/simibubi/create/foundation/data/CreateEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "lambda$static$0", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(20, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "lambda$static$1", "(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;")});
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(21, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/EntityBuilder");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(24, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/EntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/EntityEntry;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(25, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("launched_plunger");
methodVisitor.visitInvokeDynamicInsn("create", "()Lnet/minecraft/class_1299$class_4049;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Lnet/minecraft/class_1297;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/entities/launched_plunger/LaunchedPlungerEntity", "create", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/launched_plunger/LaunchedPlungerEntity;", false), Type.getType("(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/launched_plunger/LaunchedPlungerEntity;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1311", "field_17715", "Lnet/minecraft/class_1311;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "entity", "(Ljava/lang/String;Lnet/minecraft/class_1299$class_4049;Lnet/minecraft/class_1311;)Lcom/simibubi/create/foundation/data/CreateEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "lambda$static$2", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(28, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "lambda$static$3", "(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;")});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(29, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/EntityBuilder");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(30, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/EntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "PLUNGER", "Lcom/tterrag/registrate/util/entry/EntityEntry;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(31, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "REGISTRATE", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;");
methodVisitor.visitLdcInsn("contraption_diagram");
methodVisitor.visitInvokeDynamicInsn("create", "()Lnet/minecraft/class_1299$class_4049;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Lnet/minecraft/class_1297;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/entities/diagram/DiagramEntity", "create", "(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/diagram/DiagramEntity;", false), Type.getType("(Lnet/minecraft/class_1299;Lnet/minecraft/class_1937;)Ldev/simulated_team/simulated/content/entities/diagram/DiagramEntity;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1311", "field_17715", "Lnet/minecraft/class_1311;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "entity", "(Ljava/lang/String;Lnet/minecraft/class_1299$class_4049;Lnet/minecraft/class_1311;)Lcom/simibubi/create/foundation/data/CreateEntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "lambda$static$4", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", false), Type.getType("()Lcom/tterrag/registrate/util/nullness/NonNullFunction;")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(34, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/CreateEntityBuilder", "renderer", "(Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/EntityBuilder;", false);
methodVisitor.visitInvokeDynamicInsn("apply", "()Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "lambda$static$5", "(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;", false), Type.getType("(Lcom/tterrag/registrate/builders/EntityBuilder;)Lcom/tterrag/registrate/builders/EntityBuilder;")});
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(35, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "transform", "(Lcom/tterrag/registrate/util/nullness/NonNullFunction;)Lcom/tterrag/registrate/builders/Builder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/tterrag/registrate/builders/EntityBuilder");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(38, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/EntityBuilder", "register", "()Lcom/tterrag/registrate/util/entry/EntityEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimEntityTypes", "CONTRAPTION_DIAGRAM", "Lcom/tterrag/registrate/util/entry/EntityEntry;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(31, label13);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
