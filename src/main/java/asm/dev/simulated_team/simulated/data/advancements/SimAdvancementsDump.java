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
public class SimAdvancementsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/data/advancements/SimAdvancements", null, "java/lang/Object", new String[] { "net/minecraft/class_2405" });

classWriter.visitSource("SimAdvancements.java", null);

classWriter.visitInnerClass("net/minecraft/class_7784$class_7490", "net/minecraft/class_7784", "class_7490", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_7784$class_7489", "net/minecraft/class_7784", "class_7489", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_7225$class_7874", "net/minecraft/class_7225", "class_7874", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "Builder", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "TaskType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SIM_ADVANCEMENTS", "Ljava/util/List;", "Ljava/util/List<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "output", "Lnet/minecraft/class_7784;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "OPPOSITES_ATTRACT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "A_CALCULATED_CONNECTION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "YOU_SPIN_ME_RIGHT_ROUND", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEARNING_THE_ROPES", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STUCK_TOGETHER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NOT_GONNA_SUGARCOAT_IT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "I_DECLARE_THEE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MEASURE_ONCE_BUILD_TWICE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GET_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GOT_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "UNPOWERED_STEERING", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAMLESS_ENGINE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THAT_SHOULD_DO_FOR_NOW", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WHAT_GOES_DOWN", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MUST_COME_UP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "REWIND_TIME", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "I_PAID_FOR_THE_WHOLE_TYPEWRITER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CAN_WE_GET_MUCH_HIGHER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONVOLUTED_CIRCUMVOLUTIONS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THE_DEFINITION_OF_UP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THATAWAY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FAR_FROM_HOME", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPEED_IS_KEY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BIG_BEAM", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NEARSIGHTED", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MY_EYE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CALL_OF_THE_VOID", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "registries", "Ljava/util/concurrent/CompletableFuture;", "Ljava/util/concurrent/CompletableFuture<Lnet/minecraft/class_7225$class_7874;>;", null);
fieldVisitor.visitEnd();
}
part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
part15(classWriter);
part16(classWriter);
part17(classWriter);
part18(classWriter);
part19(classWriter);
part20(classWriter);
part21(classWriter);
part22(classWriter);
part23(classWriter);
part24(classWriter);
part25(classWriter);
part26(classWriter);
part27(classWriter);
part28(classWriter);
part29(classWriter);
part30(classWriter);
part31(classWriter);
part32(classWriter);
part33(classWriter);
part34(classWriter);
part35(classWriter);
part36(classWriter);
part37(classWriter);
part38(classWriter);
part39(classWriter);
part40(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_7784;Ljava/util/concurrent/CompletableFuture;)V", "(Lnet/minecraft/class_7784;Ljava/util/concurrent/CompletableFuture<Lnet/minecraft/class_7225$class_7874;>;)V", null);
methodVisitor.visitParameter("output", 0);
methodVisitor.visitParameter("registries", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(227, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(228, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "output", "Lnet/minecraft/class_7784;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(229, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "registries", "Ljava/util/concurrent/CompletableFuture;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(230, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimAdvancements;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("output", "Lnet/minecraft/class_7784;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("registries", "Ljava/util/concurrent/CompletableFuture;", "Ljava/util/concurrent/CompletableFuture<Lnet/minecraft/class_7225$class_7874;>;", label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "provideLang", "(Ljava/util/function/BiConsumer;)V", "(Ljava/util/function/BiConsumer<Ljava/lang/String;Ljava/lang/String;>;)V", null);
methodVisitor.visitParameter("consumer", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(233, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "SIM_ADVANCEMENTS", "Ljava/util/List;");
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
methodVisitor.visitLineNumber(234, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "provideLang", "(Ljava/util/function/BiConsumer;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(235, label4);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(236, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("advancement", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, label3, label4, 2);
methodVisitor.visitLocalVariable("consumer", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Ljava/lang/String;Ljava/lang/String;>;", label0, label5, 0);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", "(Ljava/lang/String;Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;>;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(239, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("textures/gui/advancement.png");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(240, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancementTriggers", "addSimple", "(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimpleSimulatedTrigger;", false), Type.getType("(Ljava/lang/String;Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimpleSimulatedTrigger;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "<init>", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;Lnet/minecraft/class_2960;Ljava/lang/String;Ljava/util/function/BiFunction;)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(242, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "SIM_ADVANCEMENTS", "Ljava/util/List;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(243, label3);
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
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(247, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAdvancementsArray", "()Ljava/util/List;", "()Ljava/util/List<Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(250, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "SIM_ADVANCEMENTS", "Ljava/util/List;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimAdvancements;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10319", "(Lnet/minecraft/class_7403;)Ljava/util/concurrent/CompletableFuture;", "(Lnet/minecraft/class_7403;)Ljava/util/concurrent/CompletableFuture<*>;", null);
methodVisitor.visitParameter("cachedOutput", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(255, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "registries", "Ljava/util/concurrent/CompletableFuture;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("apply", "(Ldev/simulated_team/simulated/data/advancements/SimAdvancements;Lnet/minecraft/class_7403;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$run$32", "(Lnet/minecraft/class_7403;Lnet/minecraft/class_7225$class_7874;)Ljava/util/concurrent/CompletionStage;", false), Type.getType("(Lnet/minecraft/class_7225$class_7874;)Ljava/util/concurrent/CompletionStage;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/concurrent/CompletableFuture", "thenCompose", "(Ljava/util/function/Function;)Ljava/util/concurrent/CompletableFuture;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimAdvancements;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("cachedOutput", "Lnet/minecraft/class_7403;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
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
methodVisitor.visitLineNumber(279, label0);
methodVisitor.visitLdcInsn("Create Simulated's Advancements");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimAdvancements;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$run$32", "(Lnet/minecraft/class_7403;Lnet/minecraft/class_7225$class_7874;)Ljava/util/concurrent/CompletionStage;", null, null);
methodVisitor.visitParameter("cachedOutput", 0);
methodVisitor.visitParameter("provider", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(256, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "output", "Lnet/minecraft/class_7784;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7784$class_7490", "field_39367", "Lnet/minecraft/class_7784$class_7490;");
methodVisitor.visitLdcInsn("advancement");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_7784", "method_45973", "(Lnet/minecraft/class_7784$class_7490;Ljava/lang/String;)Lnet/minecraft/class_7784$class_7489;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(257, label1);
methodVisitor.visitTypeInsn(NEW, "java/util/ArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(258, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/google/common/collect/Sets", "newHashSet", "()Ljava/util/HashSet;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(259, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ljava/util/Set;Lnet/minecraft/class_7784$class_7489;Ljava/util/List;Lnet/minecraft/class_7403;Lnet/minecraft/class_7225$class_7874;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$run$30", "(Ljava/util/Set;Lnet/minecraft/class_7784$class_7489;Ljava/util/List;Lnet/minecraft/class_7403;Lnet/minecraft/class_7225$class_7874;Lnet/minecraft/class_8779;)V", false), Type.getType("(Lnet/minecraft/class_8779;)V")});
methodVisitor.visitVarInsn(ASTORE, 6);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(269, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "getAdvancementsArray", "()Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"dev/simulated_team/simulated/data/advancements/SimAdvancements", "net/minecraft/class_7403", "net/minecraft/class_7225$class_7874", "net/minecraft/class_7784$class_7489", "java/util/List", "java/util/Set", "java/util/function/Consumer", "java/util/Iterator"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(270, label7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement", "save", "(Ljava/util/function/Consumer;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(271, label8);
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(273, label6);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/IntFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(I)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$run$31", "(I)[Ljava/util/concurrent/CompletableFuture;", false), Type.getType("(I)[Ljava/util/concurrent/CompletableFuture;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "toArray", "(Ljava/util/function/IntFunction;)[Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ljava/util/concurrent/CompletableFuture;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/concurrent/CompletableFuture", "allOf", "([Ljava/util/concurrent/CompletableFuture;)Ljava/util/concurrent/CompletableFuture;", false);
methodVisitor.visitInsn(ARETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("advancement", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", null, label7, label8, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/advancements/SimAdvancements;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("cachedOutput", "Lnet/minecraft/class_7403;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_7225$class_7874;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("pathProvider", "Lnet/minecraft/class_7784$class_7489;", null, label1, label9, 3);
methodVisitor.visitLocalVariable("futures", "Ljava/util/List;", "Ljava/util/List<Ljava/util/concurrent/CompletableFuture<*>;>;", label2, label9, 4);
methodVisitor.visitLocalVariable("set", "Ljava/util/Set;", "Ljava/util/Set<Lnet/minecraft/class_2960;>;", label3, label9, 5);
methodVisitor.visitLocalVariable("consumer", "Ljava/util/function/Consumer;", "Ljava/util/function/Consumer<Lnet/minecraft/class_8779;>;", label4, label9, 6);
methodVisitor.visitMaxs(5, 9);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$run$31", "(I)[Ljava/util/concurrent/CompletableFuture;", null, null);
methodVisitor.visitParameter("x$0", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(273, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/util/concurrent/CompletableFuture");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x$0", "I", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$run$30", "(Ljava/util/Set;Lnet/minecraft/class_7784$class_7489;Ljava/util/List;Lnet/minecraft/class_7403;Lnet/minecraft/class_7225$class_7874;Lnet/minecraft/class_8779;)V", null, null);
methodVisitor.visitParameter("set", 0);
methodVisitor.visitParameter("pathProvider", 0);
methodVisitor.visitParameter("futures", 0);
methodVisitor.visitParameter("cachedOutput", 0);
methodVisitor.visitParameter("provider", 0);
methodVisitor.visitParameter("advancementx", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(260, label0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_8779", "comp_1919", "()Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(261, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "add", "(Ljava/lang/Object;)Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(262, label3);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "valueOf", "(Ljava/lang/Object;)Ljava/lang/String;", false);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"Duplicate advancement \u0001"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(265, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2960"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_7784$class_7489", "method_44107", "(Lnet/minecraft/class_2960;)Ljava/nio/file/Path;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(266, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_161", "field_47179", "Lcom/mojang/serialization/Codec;");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_8779", "comp_1920", "()Lnet/minecraft/class_161;", false);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2405", "method_53496", "(Lnet/minecraft/class_7403;Lnet/minecraft/class_7225$class_7874;Lcom/mojang/serialization/Codec;Ljava/lang/Object;Ljava/nio/file/Path;)Ljava/util/concurrent/CompletableFuture;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(267, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("set", "Ljava/util/Set;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("pathProvider", "Lnet/minecraft/class_7784$class_7489;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("futures", "Ljava/util/List;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("cachedOutput", "Lnet/minecraft/class_7403;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_7225$class_7874;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("advancementx", "Lnet/minecraft/class_8779;", null, label0, label6, 5);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label1, label6, 6);
methodVisitor.visitLocalVariable("path", "Ljava/nio/file/Path;", null, label4, label6, 7);
methodVisitor.visitMaxs(6, 8);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$29", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(219, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2246", "field_10398", "Lnet/minecraft/class_2248;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Call of the Void");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(220, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Visit a glimmering sea at the end of the world");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(221, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(222, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(223, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(219, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$28", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "LASER_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("My Eye!");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Shine a laser into a Laser Sensor and activate it");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "BIG_BEAM", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$27", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(208, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "OPTICAL_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Nearsighted");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(209, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain and place an Optical Sensor to show you what's right there");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(210, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "BIG_BEAM", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(211, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(212, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconPlaced", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(208, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$26", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(201, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "LASER_POINTER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Big Beam");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(202, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Power a Laser Pointer. Please do not stare directly into the Laser Pointer");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(203, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(204, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(201, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label5, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$25", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "VELOCITY_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Speed is Key");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(194, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain and place a Velocity Sensor to satiate your need for speed");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(195, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(196, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(197, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconPlaced", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(193, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$24", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(185, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "NAVIGATION_TABLE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Far From Home");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(186, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Set a Navigation Table's target to a location over 5000 blocks away");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(187, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(188, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "THATAWAY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(189, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(185, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$23", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(176, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "NAVIGATION_TABLE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Thataway!");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(177, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain and place a Navigation Table to point you in the right direction");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(178, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(179, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconPlaced", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(180, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(181, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(176, label6);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label7, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$22", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(168, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "GIMBAL_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("The Definition of \"Up\"");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(169, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain and place a Gimbal Sensor to help you keep balance");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(170, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "CONVOLUTED_CIRCUMVOLUTIONS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(171, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(172, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconPlaced", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(168, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$21", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(159, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "GYRO_MECHANISM", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Convoluted Circumvolutions");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(160, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain a Gyroscopic Mechanism");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(161, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(162, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(163, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(164, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(159, label6);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label7, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$20", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(151, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "ALTITUDE_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Can We Get Much Higher?");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(152, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Observe an Altitude Sensor at 0% atmospheric pressure");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(153, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(154, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(155, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(151, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$19", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(147, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "ALTITUDE_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("No Pressure");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain and place an Altitude Sensor");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconPlaced", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$18", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "LINKED_TYPEWRITER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("I Paid for the Whole Typewriter");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(140, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Bind 26 or more keys to frequencies on the Linked Typewriter");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(141, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "GET_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(142, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(143, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(139, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$17", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(135, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "TORSION_SPRING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Rewind Time");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Watch a Torsion Spring unwind to its original position");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "WHAT_GOES_DOWN", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$16", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "SPRING", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("...Must Come Up");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(128, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Watch a Spring item bounce a great distance");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(129, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "WHAT_GOES_DOWN", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(130, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(131, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(127, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part24(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$15", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(123, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "SPRING", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("What Goes Down...");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Boing! Obtain a Spring item");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "GET_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$14", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(115, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "RED_PORTABLE_ENGINE", "Lnet/minecraft/class_1935;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("That Should Do For Now");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(116, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Place over 10 hours of fuel into a Portable Engine");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(117, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(118, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "STEAMLESS_ENGINE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(119, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(115, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part26(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$13", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(111, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "RED_PORTABLE_ENGINE", "Lnet/minecraft/class_1935;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1935;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Steamless Engine");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Place and power a Portable Engine");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "UNPOWERED_STEERING", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part27(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$12", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "STEERING_WHEEL", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Unpowered Steering");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Grab and spin a Steering Wheel");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "GET_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part28(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$11", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(100, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "IRON_HANDLE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Got a Grip!");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(101, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Break a very long fall by grabbing on to a Handle");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(102, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SECRET", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "GET_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(104, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(100, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part29(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$10", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "IRON_HANDLE", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Get a Grip!");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Grab on to a Handle");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part30(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$9", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(93, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "CONTRAPTION_DIAGRAM", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Measure Once, Build Twice");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Inspect a Contraption Diagram");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NOT_GONNA_SUGARCOAT_IT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part31(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$8", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "NAMEPLATES", "Lcom/simibubi/create/foundation/block/DyedBlockList;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1767", "field_7952", "Lnet/minecraft/class_1767;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/block/DyedBlockList", "get", "(Lnet/minecraft/class_1767;)Lcom/tterrag/registrate/util/entry/BlockEntry;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("I Declare Thee...");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Name a Simulated Contraption using a Nameplate");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(87, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(88, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NOT_GONNA_SUGARCOAT_IT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(89, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(85, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part32(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$7", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "HONEY_GLUE", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Not Gonna Sugarcoat It");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(79, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Use Honey Glue to connect a group of blocks for assembly");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(80, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(81, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(78, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label5, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part33(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$6", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "PLUNGER_LAUNCHER", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Stuck Together");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "LEARNING_THE_ROPES", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Craft a Plunger Launcher");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part34(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$5", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "ROPE_COUPLING", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Learning the Ropes");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Connect a Rope Connector or Rope Spool with Rope");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part35(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$4", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "SWIVEL_BEARING", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("You Spin Me Right Round");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(63, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Assemble a Simulated Contraption using a Swivel Bearing");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(64, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(65, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(66, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(62, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part36(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$3", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "DOCKING_CONNECTOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("A Calculated Connection");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Successfully align and connect two Docking Connectors");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(56, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "OPPOSITES_ATTRACT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(57, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(58, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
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
}

private static void part37(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$2", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "REDSTONE_MAGNET", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Opposites Attract");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Place and power a Redstone Magnet");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part38(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "PHYSICS_ASSEMBLER", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "asStack", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lnet/minecraft/class_1799;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Applied Kinematics");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Obtain a Physics Assembler, the heart of every Simulated Contraption");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "NOISY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(44, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(45, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "after", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(46, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "whenIconCollected", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(41, label6);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label7, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part39(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, null);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimItems", "CONTRAPTION_DIAGRAM", "Lcom/tterrag/registrate/util/entry/ItemEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "icon", "(Lcom/tterrag/registrate/util/entry/ItemProviderEntry;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Create Simulated");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "title", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitLdcInsn("Physics Be Upon Ye");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "description", "(Ljava/lang/String;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(36, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "awardedForFree", "()Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType", "SILENT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(37, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder", "special", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$TaskType;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(33, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part40(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitTypeInsn(NEW, "java/util/ArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "SIM_ADVANCEMENTS", "Ljava/util/List;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitLdcInsn("root");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$0", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "ROOT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(39, label2);
methodVisitor.visitLdcInsn("applied_kinematics");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$1", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "APPLIED_KINEMATICS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitLdcInsn("opposite_attract");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$2", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "OPPOSITES_ATTRACT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(52, label4);
methodVisitor.visitLdcInsn("a_calculated_connection");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$3", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "A_CALCULATED_CONNECTION", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(60, label5);
methodVisitor.visitLdcInsn("you_spin_me_right_round");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$4", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "YOU_SPIN_ME_RIGHT_ROUND", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(68, label6);
methodVisitor.visitLdcInsn("learning_the_ropes");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$5", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "LEARNING_THE_ROPES", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(72, label7);
methodVisitor.visitLdcInsn("stuck_together");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$6", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "STUCK_TOGETHER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(76, label8);
methodVisitor.visitLdcInsn("not_gonna_sugarcoat_it");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$7", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NOT_GONNA_SUGARCOAT_IT", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(83, label9);
methodVisitor.visitLdcInsn("i_declare_thee");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$8", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "I_DECLARE_THEE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(91, label10);
methodVisitor.visitLdcInsn("measure_once_build_twice");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$9", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "MEASURE_ONCE_BUILD_TWICE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(95, label11);
methodVisitor.visitLdcInsn("get_a_grip");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$10", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "GET_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(98, label12);
methodVisitor.visitLdcInsn("got_a_grip");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$11", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "GOT_A_GRIP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(106, label13);
methodVisitor.visitLdcInsn("unpowered_steering");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$12", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "UNPOWERED_STEERING", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(109, label14);
methodVisitor.visitLdcInsn("steamless_engine");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$13", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "STEAMLESS_ENGINE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(113, label15);
methodVisitor.visitLdcInsn("that_should_do_for_now");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$14", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "THAT_SHOULD_DO_FOR_NOW", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(121, label16);
methodVisitor.visitLdcInsn("what_goes_down");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$15", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "WHAT_GOES_DOWN", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(125, label17);
methodVisitor.visitLdcInsn("must_come_up");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$16", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "MUST_COME_UP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(133, label18);
methodVisitor.visitLdcInsn("rewind_time");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$17", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "REWIND_TIME", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(137, label19);
methodVisitor.visitLdcInsn("i_paid_for_the_whole_typewriter");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$18", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "I_PAID_FOR_THE_WHOLE_TYPEWRITER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(145, label20);
methodVisitor.visitLdcInsn("no_pressure");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$19", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NO_PRESSURE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(149, label21);
methodVisitor.visitLdcInsn("can_we_get_much_higher");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$20", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "CAN_WE_GET_MUCH_HIGHER", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(157, label22);
methodVisitor.visitLdcInsn("convoluted_circumvolutions");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$21", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "CONVOLUTED_CIRCUMVOLUTIONS", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(166, label23);
methodVisitor.visitLdcInsn("the_definition_of_up");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$22", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "THE_DEFINITION_OF_UP", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(174, label24);
methodVisitor.visitLdcInsn("thataway");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$23", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "THATAWAY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(183, label25);
methodVisitor.visitLdcInsn("far_from_home");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$24", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "FAR_FROM_HOME", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(191, label26);
methodVisitor.visitLdcInsn("speed_is_key");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$25", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "SPEED_IS_KEY", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(199, label27);
methodVisitor.visitLdcInsn("big_beam");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$26", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "BIG_BEAM", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(206, label28);
methodVisitor.visitLdcInsn("nearsighted");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$27", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "NEARSIGHTED", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(214, label29);
methodVisitor.visitLdcInsn("my_eye");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$28", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "MY_EYE", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(217, label30);
methodVisitor.visitLdcInsn("call_of_the_void");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/UnaryOperator;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "lambda$static$29", "(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;", false), Type.getType("(Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement$Builder;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/data/advancements/SimAdvancements", "CALL_OF_THE_VOID", "Ldev/simulated_team/simulated/data/advancements/SimulatedAdvancement;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
}
}
