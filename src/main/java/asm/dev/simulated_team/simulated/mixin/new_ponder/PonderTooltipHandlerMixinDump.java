package asm.dev.simulated_team.simulated.mixin.new_ponder;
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
public class PonderTooltipHandlerMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/new_ponder/PonderTooltipHandlerMixin", null, "java/lang/Object", null);

classWriter.visitSource("PonderTooltipHandlerMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/createmod/ponder/foundation/PonderTooltipHandler;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigBool", "net/createmod/catnip/config/ConfigBase", "ConfigBool", ACC_PUBLIC);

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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/new_ponder/PonderTooltipHandlerMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simulated$addToTooltip", "(Lnet/createmod/catnip/lang/LangBuilder;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;)Lnet/minecraft/class_5250;", "(Lnet/createmod/catnip/lang/LangBuilder;Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Lnet/minecraft/class_5250;>;)Lnet/minecraft/class_5250;", null);
methodVisitor.visitParameter("instance", 0);
methodVisitor.visitParameter("original", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/llamalad7/mixinextras/injector/wrapoperation/WrapOperation;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "makeProgressBar(F)Lnet/minecraft/class_2561;");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lnet/createmod/catnip/lang/LangBuilder;component()Lnet/minecraft/class_5250;");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/llamalad7/mixinextras/injector/wrapoperation/Operation", "call", "([Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_5250");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/new_ponder/PonderTooltipHandlerAccessor", "getTrackingStack", "()Lnet/minecraft/class_1799;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimConfigService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimConfigService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimConfigService", "client", "()Ldev/simulated_team/simulated/config/client/SimClient;", true);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/config/client/SimClient", "itemConfig", "Ldev/simulated_team/simulated/config/client/items/SimItemConfigs;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "showNewPonderTag", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigBool", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(27, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/ponder/new_ponder_tooltip/NewPonderTooltipManager", "hasWatchedAllScenes", "(Lnet/minecraft/class_1792;)Z", false);
methodVisitor.visitJumpInsn(IFNE, label3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(28, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn(" ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27693", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitLdcInsn("tooltip.new_ponder");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1065", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_5250", "net/minecraft/class_1799"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("instance", "Lnet/createmod/catnip/lang/LangBuilder;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("original", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation;", "Lcom/llamalad7/mixinextras/injector/wrapoperation/Operation<Lnet/minecraft/class_5250;>;", label0, label6, 1);
methodVisitor.visitLocalVariable("component", "Lnet/minecraft/class_5250;", null, label1, label6, 2);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label2, label6, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
