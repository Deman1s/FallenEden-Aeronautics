package asm.dev.simulated_team.simulated.fabric.service;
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
public class FabricSimBlockStateServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricSimBlockStateService", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/service/SimBlockStateService" });

classWriter.visitSource("FabricSimBlockStateService.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder", "dev/simulated_team/simulated/data/SimBlockStateGen", "XYHolder", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimBlockStateService;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "genericModelBuilder", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/Function;Ljava/util/function/Function;)V", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/Function<Lnet/minecraft/class_2680;Ldev/simulated_team/simulated/data/SimBlockStateGen$XYHolder;>;Ljava/util/function/Function<Lnet/minecraft/class_2680;Ljava/lang/Object;>;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("xyGetter", 0);
methodVisitor.visitParameter("modelGetter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimBlockStateService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("xyGetter", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/minecraft/class_2680;Ldev/simulated_team/simulated/data/SimBlockStateGen$XYHolder;>;", label0, label1, 3);
methodVisitor.visitLocalVariable("modelGetter", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/minecraft/class_2680;Ljava/lang/Object;>;", label0, label1, 4);
methodVisitor.visitMaxs(0, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "augerShaftGenerate", "(Ljava/lang/String;Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", "<P:Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock;>(Ljava/lang/String;Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer<Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TP;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;>;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("cog", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitInvokeDynamicInsn("accept", "()Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/fabric/service/FabricSimBlockStateService", "lambda$augerShaftGenerate$0", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", false), Type.getType("(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimBlockStateService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("cog", "Z", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction;)V", "<T:Ldev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction<Lnet/minecraft/class_2680;Ljava/lang/Boolean;Ljava/lang/Object;>;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("modelFunc", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimBlockStateService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("modelFunc", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<Lnet/minecraft/class_2680;Ljava/lang/Boolean;Ljava/lang/Object;>;", label0, label1, 3);
methodVisitor.visitMaxs(0, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$augerShaftGenerate$0", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null, null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
