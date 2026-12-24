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
public class SimInventoryServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/service/SimInventoryService", null, "java/lang/Object", null);

classWriter.visitSource("SimInventoryService.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/simulated_team/simulated/service/SimInventoryService;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getInventory", "(Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", "<T:Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;>(Lnet/minecraft/class_2586;Lnet/minecraft/class_2350;)TT;", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getWrappedAllItemsFromContraption", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", "<T:Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;>(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)TT;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getWrappedMountedItemsFromContraption", "(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;", "<T:Ldev/simulated_team/simulated/multiloader/inventory/InventoryLoaderWrapper;>(Lcom/simibubi/create/content/contraptions/MountedStorageManager;)TT;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerInventory", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", "<T:Lnet/minecraft/class_2586;>(Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;>;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer<Lnet/minecraft/class_2591<TT;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerTank", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", "<T:Lnet/minecraft/class_2586;>(Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/tanks/SingleTank;>;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer<Lnet/minecraft/class_2591<TT;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerBattery", "(Ljava/util/function/BiFunction;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer;", "<T:Lnet/minecraft/class_2586;>(Ljava/util/function/BiFunction<TT;Lnet/minecraft/class_2350;Ldev/simulated_team/simulated/multiloader/energy/SingleBattery;>;)Lcom/tterrag/registrate/util/nullness/NonNullConsumer<Lnet/minecraft/class_2591<TT;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/service/SimInventoryService;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/service/ServiceUtil", "load", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/service/SimInventoryService");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/service/SimInventoryService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimInventoryService;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
