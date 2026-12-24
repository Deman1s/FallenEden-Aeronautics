package asm.dev.simulated_team.simulated.data;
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
public class SimBlockStateGenDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/data/SimBlockStateGen", null, "java/lang/Object", null);

classWriter.visitSource("SimBlockStateGen.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/data/SimBlockStateGen$1");

classWriter.visitNestMember("dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder");

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder", "dev/simulated_team/simulated/data/SimBlockStateGen", "XYHolder", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/SimBlockStateGen$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile", "com/simibubi/create/foundation/data/modelgen/ModelFile", "ExistingModelFile", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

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
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/data/SimBlockStateGen;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "directionalKineticAxisBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Lcom/simibubi/create/content/kinetics/base/DirectionalAxisKineticBlock;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$directionalKineticAxisBlockstate$0", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "facingPoweredAxisBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getEntry", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$facingPoweredAxisBlockstate$1", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(38, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "directionalBlock", "(Lnet/minecraft/class_2248;Ljava/util/function/Function;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(43, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label4, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "facingBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;)V", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("modelPath", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getEntry", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$facingBlockstate$2", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "directionalBlock", "(Lnet/minecraft/class_2248;Ljava/util/function/Function;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("modelPath", "Ljava/lang/String;", null, label0, label2, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "horizontalFacingLitBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(51, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$horizontalFacingLitBlockstate$3", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(50, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "horizontalBlock", "(Lnet/minecraft/class_2248;Ljava/util/function/Function;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(55, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label4, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "redstoneInductorBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(59, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getEntry", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$redstoneInductorBlockstate$4", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "horizontalBlock", "(Lnet/minecraft/class_2248;Ljava/util/function/Function;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(74, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label4, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "directionalPoweredAxisBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Lcom/simibubi/create/content/kinetics/base/DirectionalAxisKineticBlock;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$directionalPoweredAxisBlockstate$5", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(91, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC | ACC_VARARGS, "coloredBlockItemModel", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", "<I:Lnet/minecraft/class_1747;>(Ljava/lang/String;[Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer<Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_1792;TI;>;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;>;", null);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitParameter("folders", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "([Ljava/lang/String;Ljava/lang/String;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$coloredBlockItemModel$6", "([Ljava/lang/String;Ljava/lang/String;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("texture", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("folders", "[Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Ldev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(108, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimBlockStateService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimBlockStateService;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$directionalAxisBlock$7", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Ljava/lang/Object;", false), Type.getType("(Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Ljava/lang/Object;")});
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(109, label1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimBlockStateService", "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(114, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label3, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label3, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "xySymmetricSail", "(Lnet/minecraft/class_2680;)Ldev/simulated_team/simulated/data/SimBlockStateGen$XYHolder;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(117, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/symmetric_sail/SymmetricSailBlock", "field_11459", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350$class_2351");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(118, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11052", "Lnet/minecraft/class_2350$class_2351;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label2);
methodVisitor.visitInsn(ICONST_0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2350$class_2351"}, 2, new Object[] {label1, label1});
methodVisitor.visitIntInsn(BIPUSH, 90);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2350$class_2351"}, 3, new Object[] {label1, label1, Opcodes.INTEGER});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11048", "Lnet/minecraft/class_2350$class_2351;");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label4);
methodVisitor.visitIntInsn(BIPUSH, 90);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2350$class_2351"}, 3, new Object[] {label1, label1, Opcodes.INTEGER});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11051", "Lnet/minecraft/class_2350$class_2351;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label6);
methodVisitor.visitIntInsn(SIPUSH, 180);
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2350$class_2351"}, 3, new Object[] {label1, label1, Opcodes.INTEGER});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2350$class_2351"}, 4, new Object[] {label1, label1, Opcodes.INTEGER, Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder", "<init>", "(II)V", false);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("axis", "Lnet/minecraft/class_2350$class_2351;", null, label1, label7, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "xyAltitudeSensor", "(Lnet/minecraft/class_2680;)Ldev/simulated_team/simulated/data/SimBlockStateGen$XYHolder;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(122, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12481", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10144", "()F", false);
methodVisitor.visitInsn(F2I);
methodVisitor.visitIntInsn(SIPUSH, 180);
methodVisitor.visitInsn(IADD);
methodVisitor.visitIntInsn(SIPUSH, 360);
methodVisitor.visitInsn(IREM);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(123, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12555", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2738");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2738", "ordinal", "()I", false);
methodVisitor.visitIntInsn(BIPUSH, 90);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(124, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder", "<init>", "(II)V", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("yRot", "I", null, label1, label3, 1);
methodVisitor.visitLocalVariable("xRot", "I", null, label2, label3, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "customItemModel", "(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullFunction;", "<I:Lnet/minecraft/class_1747;P:Ljava/lang/Object;>(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullFunction<Lcom/tterrag/registrate/builders/ItemBuilder<TI;TP;>;TP;>;", null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$customItemModel$8", "(Lnet/minecraft/class_2960;Lcom/tterrag/registrate/builders/ItemBuilder;)Ljava/lang/Object;", false), Type.getType("(Lcom/tterrag/registrate/builders/ItemBuilder;)Ljava/lang/Object;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "customBlockItemModel", "(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", "<I:Lnet/minecraft/class_1747;>(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer<Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_1792;TI;>;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;>;", null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "lambda$customBlockItemModel$9", "(Lnet/minecraft/class_2960;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "xyLaser", "(Lnet/minecraft/class_2680;)Ldev/simulated_team/simulated/data/SimBlockStateGen$XYHolder;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12481", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350$class_2351", "method_10178", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitInsn(FCONST_0);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2350"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10144", "()F", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.FLOAT});
methodVisitor.visitLdcInsn(Float.valueOf("180.0"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(139, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen$1", "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/redstone/DirectedDirectionalBlock", "TARGET", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2738");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2738", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label5 = new Label();
Label label6 = new Label();
Label label7 = new Label();
Label label8 = new Label();
methodVisitor.visitTableSwitchInsn(1, 3, label8, new Label[] { label5, label6, label7 });
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(140, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitIntInsn(BIPUSH, -90);
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(141, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(142, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIntInsn(BIPUSH, 90);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(143, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/MatchException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/MatchException", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 3);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(145, label10);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitIntInsn(SIPUSH, 360);
methodVisitor.visitInsn(IADD);
methodVisitor.visitIntInsn(SIPUSH, 360);
methodVisitor.visitInsn(IREM);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(SIPUSH, 360);
methodVisitor.visitInsn(IADD);
methodVisitor.visitIntInsn(SIPUSH, 360);
methodVisitor.visitInsn(IREM);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder", "<init>", "(II)V", false);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label1, label11, 1);
methodVisitor.visitLocalVariable("yRot", "I", null, label4, label11, 2);
methodVisitor.visitLocalVariable("xRot", "I", null, label10, label11, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$customBlockItemModel$9", "(Lnet/minecraft/class_2960;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;)V", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateItemModelProvider", "withExistingParent", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$customItemModel$8", "(Lnet/minecraft/class_2960;Lcom/tterrag/registrate/builders/ItemBuilder;)Ljava/lang/Object;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitParameter("b", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimBlockStateGen", "customBlockItemModel", "(Lnet/minecraft/class_2960;)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "model", "(Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;)Lcom/tterrag/registrate/builders/ItemBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/ItemBuilder", "build", "()Ljava/lang/Object;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("b", "Lcom/tterrag/registrate/builders/ItemBuilder;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$directionalAxisBlock$7", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Ljava/lang/Object;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("vertical", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(112, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitLdcInsn("vertical");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("horizontal");
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block_\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("vertical", "Ljava/lang/Boolean;", null, label0, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$coloredBlockItemModel$6", "([Ljava/lang/String;Ljava/lang/String;Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;)V", null, null);
methodVisitor.visitParameter("folders", 0);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitParameter("c", 0);
methodVisitor.visitParameter("p", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(97, label0);
methodVisitor.visitLdcInsn("block");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(99, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 6);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 7);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"[Ljava/lang/String;", "java/lang/String", "com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateItemModelProvider", "java/lang/String", "[Ljava/lang/String;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 6);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(100, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitLdcInsn("_");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"[Ljava/lang/String;", "java/lang/String", "com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateItemModelProvider", "java/lang/String", "[Ljava/lang/String;", Opcodes.INTEGER, Opcodes.INTEGER, "java/lang/String"}, 1, new Object[] {"java/lang/String"});
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"[Ljava/lang/String;", "java/lang/String", "com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateItemModelProvider", "java/lang/String", "[Ljava/lang/String;", Opcodes.INTEGER, Opcodes.INTEGER, "java/lang/String"}, 2, new Object[] {"java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"\u0001/\u0001"});
methodVisitor.visitVarInsn(ASTORE, 4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(99, label7);
methodVisitor.visitIincInsn(7, 1);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"[Ljava/lang/String;", "java/lang/String", "com/tterrag/registrate/providers/DataGenContext", "com/tterrag/registrate/providers/RegistrateItemModelProvider", "java/lang/String"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateItemModelProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateItemModelProvider", "withExistingParent", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/data/modelgen/ItemModelBuilder");
methodVisitor.visitLdcInsn("0");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateItemModelProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/ItemModelBuilder", "texture", "(Ljava/lang/String;Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelBuilder;", false);
methodVisitor.visitInsn(POP);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(104, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("folder", "Ljava/lang/String;", null, label4, label7, 8);
methodVisitor.visitLocalVariable("folders", "[Ljava/lang/String;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("texture", "Ljava/lang/String;", null, label0, label9, 1);
methodVisitor.visitLocalVariable("c", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label9, 2);
methodVisitor.visitLocalVariable("p", "Lcom/tterrag/registrate/providers/RegistrateItemModelProvider;", null, label0, label9, 3);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label1, label9, 4);
methodVisitor.visitMaxs(4, 9);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$directionalPoweredAxisBlockstate$5", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("vertical", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(84, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(86, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitLdcInsn("vertical");
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("horizontal");
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(87, label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitLdcInsn("_powered");
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitLdcInsn("");
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 5, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block_\u0001\u0001"});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(82, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(81, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(80, label9);
methodVisitor.visitInsn(ARETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label10, 2);
methodVisitor.visitLocalVariable("vertical", "Ljava/lang/Boolean;", null, label0, label10, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$redstoneInductorBlockstate$4", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/redstone/redstone_inductor/RedstoneInductorBlock", "INVERTED", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(62, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(66, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(68, label3);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitLdcInsn("_inverted");
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", Opcodes.INTEGER}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("");
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(69, label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", Opcodes.INTEGER}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitLdcInsn("_powered");
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", Opcodes.INTEGER}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitLdcInsn("");
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", Opcodes.INTEGER}, 5, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block\u0001\u0001"});
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(64, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(63, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(62, label10);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label11, 2);
methodVisitor.visitLocalVariable("inverted", "Z", null, label1, label11, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$horizontalFacingLitBlockstate$3", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2363", "field_11105", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitLdcInsn("_lit");
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680"}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("");
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(52, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label5, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$facingBlockstate$2", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/lang/String;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("modelPath", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("modelPath", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$facingPoweredAxisBlockstate$1", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitLdcInsn("_powered");
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680"}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("");
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(40, label4);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label5, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$directionalKineticAxisBlockstate$0", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("vertical", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitLdcInsn("vertical");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("horizontal");
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block_\u0001"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("vertical", "Ljava/lang/Boolean;", null, label0, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
}
}
