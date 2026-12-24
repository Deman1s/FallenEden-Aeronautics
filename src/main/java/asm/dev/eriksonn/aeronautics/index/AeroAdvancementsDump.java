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
public class AeroAdvancementsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroAdvancements", null, "dev/simulated_team/simulated/data/advancements/SimAdvancements", null);

classWriter.visitSource("AeroAdvancements.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "Builder", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "TaskType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_7225$class_7874", "net/minecraft/class_7225", "class_7874", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AERO_ADVANCEMENTS", "Ljava/util/List;", "Ljava/util/List<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HIGH_FASHION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HEAD_IN_THE_CLOUDS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SONG_OF_THE_SKY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FOR_EVERY_ACTION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "IN_THRUST_WE_TRUST", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HEAVIER_ARTILLERY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GHOSTBUSTER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "UNIDENTIFIED_FLOATING_OBJECT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NOW_AVAILABLE_IN_PINK", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_7784;Ljava/util/concurrent/CompletableFuture;)V", "(Lnet/minecraft/class_7784;Ljava/util/concurrent/CompletableFuture<Lnet/minecraft/class_7225$class_7874;>;)V", null);
methodVisitor.visitParameter("output", 0);
methodVisitor.visitParameter("registries", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "<init>", "(Lnet/minecraft/class_7784;Ljava/util/concurrent/CompletableFuture;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(91, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroAdvancements;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("output", "Lnet/minecraft/class_7784;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("registries", "Ljava/util/concurrent/CompletableFuture;", "Ljava/util/concurrent/CompletableFuture<Lnet/minecraft/class_7225$class_7874;>;", label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAdvancementsArray", "()Ljava/util/List;", "()Ljava/util/List<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(94, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "AERO_ADVANCEMENTS", "Ljava/util/List;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroAdvancements;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10321", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(99, label0);
methodVisitor.visitLdcInsn("Create Aeronautics Advancements");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroAdvancements;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "provideLang", "(Ljava/util/function/BiConsumer;)V", "(Ljava/util/function/BiConsumer<Ljava/lang/String;Ljava/lang/String;>;)V", null);
methodVisitor.visitParameter("consumer", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "AERO_ADVANCEMENTS", "Ljava/util/List;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(104, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "provideLang", "(Ljava/util/function/BiConsumer;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(105, label4);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(106, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("advancement", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, label3, label4, 2);
methodVisitor.visitLocalVariable("consumer", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Ljava/lang/String;Ljava/lang/String;>;", label0, label5, 0);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", "(Ljava/lang/String;Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;>;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(109, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("textures/gui/advancement.png");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(110, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroAdvancementTriggers", "addSimple", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimpleSimulatedTrigger;", false), Type.getType("(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimpleSimulatedTrigger;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "<init>", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;Lnet/minecraft/class_2960;Ljava/lang/String;Ljava/util/function/BiFunction;)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(112, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "AERO_ADVANCEMENTS", "Ljava/util/List;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(113, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("id", "Ljava/lang/String;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("b", "Ljava/util/function/UnaryOperator;", "Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;>;", label0, label4, 1);
methodVisitor.visitLocalVariable("advancement", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, label2, label4, 2);
methodVisitor.visitMaxs(7, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(117, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$9", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PEARLESCENT_LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Now Available in Pink!");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(83, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Crystallize Levitite Blend into Pearlescent Levitite");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(84, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(85, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "UNIDENTIFIED_FLOATING_OBJECT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(86, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(82, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "LEVITITE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Unidentified Floating Object");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(75, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Crystallize Levitite Blend into Levitite");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(76, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(77, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAD_IN_THE_CLOUDS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(78, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(74, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$7", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1802", "field_8614", "Lnet/minecraft/class_1792;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Ghostbuster");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(67, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Kill a Phantom using a Mounted Potato Cannon");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(68, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "EXPERT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(69, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAVIER_ARTILLERY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(70, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(66, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "MOUNTED_POTATO_CANNON", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Heavier Artillery");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Fire a vegetable from a Mounted Potato Cannon");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "PROPELLER_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("In Thrust We Trust");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Assemble a Propeller Bearing to generate more Thrust");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(56, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(57, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "FOR_EVERY_ACTION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(58, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(54, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WOODEN_PROPELLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("For Every Action...");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Place and power a Propeller to generate Thrust");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(49, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAD_IN_THE_CLOUDS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(50, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(47, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label5, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "MUSIC_DISC_CLOUD_SKIPPER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Song of the Sky");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Toss a music disc into the clouds to create something new");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAD_IN_THE_CLOUDS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(38, label6);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label7, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "HOT_AIR_BURNER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Head in the Clouds");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Fill an airtight Envelope structure with hot air");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(32, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(33, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(34, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(30, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroItems", "AVIATORS_GOGGLES", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("High Fashion");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain a pair of Aviator's Goggles");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlocks", "WHITE_ENVELOPE_BLOCK", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Create Aeronautics");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Up Up and Away");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "awardedForFree", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SILENT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitTypeInsn(NEW, "java/util/ArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "AERO_ADVANCEMENTS", "Ljava/util/List;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitLdcInsn("root");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$0", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitLdcInsn("high_fashion");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$1", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HIGH_FASHION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(28, label3);
methodVisitor.visitLdcInsn("head_in_the_clouds");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$2", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAD_IN_THE_CLOUDS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(36, label4);
methodVisitor.visitLdcInsn("song_of_the_sky");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$3", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "SONG_OF_THE_SKY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(45, label5);
methodVisitor.visitLdcInsn("for_every_action");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$4", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "FOR_EVERY_ACTION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(52, label6);
methodVisitor.visitLdcInsn("in_thrust_we_trust");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$5", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "IN_THRUST_WE_TRUST", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(60, label7);
methodVisitor.visitLdcInsn("heavier_artillery");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$6", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "HEAVIER_ARTILLERY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(64, label8);
methodVisitor.visitLdcInsn("ghostbuster");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$7", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "GHOSTBUSTER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(72, label9);
methodVisitor.visitLdcInsn("unidentified_floating_object");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$8", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "UNIDENTIFIED_FLOATING_OBJECT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(80, label10);
methodVisitor.visitLdcInsn("now_available_in_pink");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "lambda$static$9", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroAdvancements", "NOW_AVAILABLE_IN_PINK", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
