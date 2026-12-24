package asm.dev.simulated_team.simulated.mixin.world_presets;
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
public class WorldTabMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/mixin/world_presets/WorldTabMixin", null, "java/lang/Object", null);

classWriter.visitSource("WorldTabMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("targets");
annotationVisitor1.visit(null, "net/minecraft/class_525$class_8095");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("net/minecraft/class_8100$class_8101", "net/minecraft/class_8100", "class_8101", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_7845$class_7939", "net/minecraft/class_7845", "class_7939", ACC_PUBLIC | ACC_FINAL);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/world_presets/WorldTabMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$init", "(Lnet/minecraft/class_525;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lnet/minecraft/class_7845$class_7939;Lnet/minecraft/class_5676;)V", "(Lnet/minecraft/class_525;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;Lnet/minecraft/class_7845$class_7939;Lnet/minecraft/class_5676<Lnet/minecraft/class_8100;>;)V", null);
methodVisitor.visitParameter("createWorldScreen", 0);
methodVisitor.visitParameter("ci", 0);
methodVisitor.visitParameter("rowHelper", 0);
methodVisitor.visitParameter("cycleButton", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "<init>(Lnet/minecraft/class_525;)V");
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
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnum("locals", "Lorg/spongepowered/asm/mixin/injection/callback/LocalCapture;", "CAPTURE_FAILHARD");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_525", "method_48657", "()Lnet/minecraft/class_8100;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_5676;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/mixin/world_presets/WorldTabMixin", "lambda$simulated$init$0", "(Lnet/minecraft/class_5676;Lnet/minecraft/class_8100;)V", false), Type.getType("(Lnet/minecraft/class_8100;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_8100", "method_48712", "(Ljava/util/function/Consumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/world_presets/WorldTabMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("createWorldScreen", "Lnet/minecraft/class_525;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("rowHelper", "Lnet/minecraft/class_7845$class_7939;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("cycleButton", "Lnet/minecraft/class_5676;", "Lnet/minecraft/class_5676<Lnet/minecraft/class_8100;>;", label0, label2, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$simulated$init$0", "(Lnet/minecraft/class_5676;Lnet/minecraft/class_8100;)V", null, null);
methodVisitor.visitParameter("cycleButton", 0);
methodVisitor.visitParameter("worldCreationUiState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_8100", "method_48730", "()Lnet/minecraft/class_8100$class_8101;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_8100$class_8101", "comp_1238", "()Lnet/minecraft/class_6880;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(27, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_6880", "method_40230", "()Ljava/util/Optional;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "isPresent", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(28, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_6880", "method_40230", "()Ljava/util/Optional;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_5321");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(29, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimWorldPresets", "PRESETS", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5321", "method_29177", "()Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/worldgen/SimulatedWorldPreset");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(30, label6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/worldgen/SimulatedWorldPreset", "description", "()Lnet/minecraft/class_2561;", false);
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(31, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/worldgen/SimulatedWorldPreset", "description", "()Lnet/minecraft/class_2561;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_7919", "method_47407", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_7919;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5676", "method_47400", "(Lnet/minecraft/class_7919;)V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_8100$class_8101", "net/minecraft/class_6880"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("key", "Lnet/minecraft/class_5321;", "Lnet/minecraft/class_5321<Lnet/minecraft/class_7145;>;", label5, label3, 4);
methodVisitor.visitLocalVariable("simPreset", "Ldev/simulated_team/simulated/content/worldgen/SimulatedWorldPreset;", null, label6, label3, 5);
methodVisitor.visitLocalVariable("cycleButton", "Lnet/minecraft/class_5676;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("worldCreationUiState", "Lnet/minecraft/class_8100;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("worldType", "Lnet/minecraft/class_8100$class_8101;", null, label1, label8, 2);
methodVisitor.visitLocalVariable("preset", "Lnet/minecraft/class_6880;", "Lnet/minecraft/class_6880<Lnet/minecraft/class_7145;>;", label2, label8, 3);
methodVisitor.visitMaxs(2, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
