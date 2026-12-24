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
public class SimMenuTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimMenuTypes", null, "java/lang/Object", null);

classWriter.visitSource("SimMenuTypes.java", null);

classWriter.visitInnerClass("com/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory", "com/tterrag/registrate/builders/MenuBuilder", "ForgeMenuFactory", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("com/tterrag/registrate/builders/MenuBuilder$ScreenFactory", "com/tterrag/registrate/builders/MenuBuilder", "ScreenFactory", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER", "Lcom/tterrag/registrate/util/entry/MenuEntry;", "Lcom/tterrag/registrate/util/entry/MenuEntry<Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;>;", null);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimMenuTypes;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "register", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/util/entry/MenuEntry;", "<C:Lnet/minecraft/class_1703;S:Lnet/minecraft/class_437;:Lnet/minecraft/class_3936<TC;>;>(Ljava/lang/String;Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory<TC;>;Lcom/tterrag/registrate/util/nullness/NonNullSupplier<Lcom/tterrag/registrate/builders/MenuBuilder$ScreenFactory<TC;TS;>;>;)Lcom/tterrag/registrate/util/entry/MenuEntry<TC;>;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("factory", 0);
methodVisitor.visitParameter("screenFactory", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "menu", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/MenuBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/MenuBuilder", "register", "()Lcom/tterrag/registrate/util/entry/MenuEntry;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("factory", "Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory;", "Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory<TC;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("screenFactory", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier<Lcom/tterrag/registrate/builders/MenuBuilder$ScreenFactory<TC;TS;>;>;", label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()Lcom/tterrag/registrate/builders/MenuBuilder$ScreenFactory;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitInvokeDynamicInsn("create", "()Lcom/tterrag/registrate/builders/MenuBuilder$ScreenFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_1703;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)Lnet/minecraft/class_437;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen", "<init>", "(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterScreen;")});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitLdcInsn("linked_typewriter");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimMenuService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimMenuService;");
methodVisitor.visitInsn(DUP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(17, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("create", "(Ldev/simulated_team/simulated/service/SimMenuService;)Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)Lnet/minecraft/class_1703;"), new Handle(Opcodes.H_INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimMenuService", "getLoaderLinkedTypewriter", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;", true), Type.getType("(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;")});
methodVisitor.visitInvokeDynamicInsn("get", "()Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimMenuTypes", "lambda$static$0", "()Lcom/tterrag/registrate/builders/MenuBuilder$ScreenFactory;", false), Type.getType("()Lcom/tterrag/registrate/builders/MenuBuilder$ScreenFactory;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(16, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimMenuTypes", "register", "(Ljava/lang/String;Lcom/tterrag/registrate/builders/MenuBuilder$ForgeMenuFactory;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/util/entry/MenuEntry;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimMenuTypes", "LINKED_TYPEWRITER", "Lcom/tterrag/registrate/util/entry/MenuEntry;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
