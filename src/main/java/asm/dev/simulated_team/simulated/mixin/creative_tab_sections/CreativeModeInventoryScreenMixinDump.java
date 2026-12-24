package asm.dev.simulated_team.simulated.mixin.creative_tab_sections;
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
public class CreativeModeInventoryScreenMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/creative_tab_sections/CreativeModeInventoryScreenMixin", null, "java/lang/Object", null);

classWriter.visitSource("CreativeModeInventoryScreenMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_481;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/simulated_team/simulated/client/sections/SimulatedSection$Title", "dev/simulated_team/simulated/client/sections/SimulatedSection", "Title", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "field_2896", "Lnet/minecraft/class_1761;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/creative_tab_sections/CreativeModeInventoryScreenMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$render", "(Lnet/minecraft/class_332;IIFLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("guiGraphics", 0);
methodVisitor.visitParameter("mouseX", 0);
methodVisitor.visitParameter("mouseY", 0);
methodVisitor.visitParameter("partialTick", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_25394(Lnet/minecraft/class_332;IIF)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "TAIL");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/mixin/creative_tab_sections/CreativeModeInventoryScreenMixin", "field_2896", "Lnet/minecraft/class_1761;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimTabService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimTabService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimTabService", "getCreativeTab", "()Lnet/minecraft/class_1761;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_481");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/SimulatedCreativeTab", "renderBanners", "(Lnet/minecraft/class_481;Lnet/minecraft/class_332;II)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/creative_tab_sections/CreativeModeInventoryScreenMixin;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("guiGraphics", "Lnet/minecraft/class_332;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("mouseX", "I", null, label0, label3, 2);
methodVisitor.visitLocalVariable("mouseY", "I", null, label0, label3, 3);
methodVisitor.visitLocalVariable("partialTick", "F", null, label0, label3, 4);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label3, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$getTooltipFromContainerItem", "(Lnet/minecraft/class_1799;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;Ljava/util/List;I)V", "(Lnet/minecraft/class_1799;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/util/List<Lnet/minecraft/class_2561;>;>;Ljava/util/List<Lnet/minecraft/class_2561;>;I)V", null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("cir", 0);
methodVisitor.visitParameter("list1", 0);
methodVisitor.visitParameter("i", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_51454(Lnet/minecraft/class_1799;)Ljava/util/List;");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/minecraft/class_7706;method_47335()Ljava/util/List;");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visit("ordinal", Integer.valueOf(1));
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lcom/llamalad7/mixinextras/sugar/Local;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7923", "field_41178", "Lnet/minecraft/class_7922;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_7922", "method_10221", "(Ljava/lang/Object;)Lnet/minecraft/class_2960;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "ITEM_TO_SECTION", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2960");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(44, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimResourceManagers", "SIMULATED_SECTION", "Ldev/simulated_team/simulated/api/SimpleResourceManager;");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/SimpleResourceManager", "get", "(Lnet/minecraft/class_2960;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/client/sections/SimulatedSection");
methodVisitor.visitVarInsn(ASTORE, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(45, label5);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(46, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/client/sections/SimulatedSection", "title", "()Ldev/simulated_team/simulated/client/sections/SimulatedSection$Title;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/client/sections/SimulatedSection$Title", "text", "()Lnet/minecraft/class_2561;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_2561", "method_27661", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1078", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(ILjava/lang/Object;)V", true);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(49, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_2960", "net/minecraft/class_2960"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("section", "Ldev/simulated_team/simulated/client/sections/SimulatedSection;", null, label5, label3, 7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/creative_tab_sections/CreativeModeInventoryScreenMixin;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/util/List<Lnet/minecraft/class_2561;>;>;", label0, label7, 2);
methodVisitor.visitLocalVariable("list1", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label7, 3);
methodVisitor.visitLocalVariable("i", "I", null, label0, label7, 4);
methodVisitor.visitLocalVariable("key", "Lnet/minecraft/class_2960;", null, label1, label7, 5);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label2, label7, 6);
methodVisitor.visitMaxs(4, 8);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
