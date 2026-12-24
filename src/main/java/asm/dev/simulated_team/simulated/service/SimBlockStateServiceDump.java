package asm.dev.simulated_team.simulated.service;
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
public class SimBlockStateServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/service/SimBlockStateService", null, "java/lang/Object", null);

classWriter.visitSource("SimBlockStateService.java", null);

classWriter.visitInnerClass("dev/simulated_team/simulated/data/SimBlockStateGen$XYHolder", "dev/simulated_team/simulated/data/SimBlockStateGen", "XYHolder", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/simulated_team/simulated/service/SimBlockStateService;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "genericModelBuilder", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/Function;Ljava/util/function/Function;)V", "<T:Lnet/minecraft/class_2248;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/Function<Lnet/minecraft/class_2680;Ldev/simulated_team/simulated/data/SimBlockStateGen$XYHolder;>;Ljava/util/function/Function<Lnet/minecraft/class_2680;Ljava/lang/Object;>;)V", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "augerShaftGenerate", "(Ljava/lang/String;Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer;", "<P:Ldev/simulated_team/simulated/content/blocks/auger_shaft/AugerShaftBlock;>(Ljava/lang/String;Z)Lcom/tterrag/registrate/util/nullness/NonNullBiConsumer<Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TP;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction;)V", "<T:Ldev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction<Lnet/minecraft/class_2680;Ljava/lang/Boolean;Ljava/lang/Object;>;)V", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/service/SimBlockStateService;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/service/ServiceUtil", "load", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/service/SimBlockStateService");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/service/SimBlockStateService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimBlockStateService;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
