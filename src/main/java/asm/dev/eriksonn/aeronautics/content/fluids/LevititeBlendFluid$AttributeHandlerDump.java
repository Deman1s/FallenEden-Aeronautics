package asm.dev.eriksonn.aeronautics.content.fluids;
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
public class LevititeBlendFluid$AttributeHandlerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler", null, "java/lang/Object", new String[] { "net/fabricmc/fabric/api/transfer/v1/fluid/FluidVariantAttributeHandler" });

classWriter.visitSource("LevititeBlendFluid.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler", "dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid", "AttributeHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("fluidVariant", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitLdcInsn("block.aeronautics.levitite_blend");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("fluidVariant", "Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getFillSound", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;)Ljava/util/Optional;", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;)Ljava/util/Optional<Lnet/minecraft/class_3414;>;", null);
methodVisitor.visitParameter("variant", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BLEND_FILL", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "of", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("variant", "Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getEmptySound", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;)Ljava/util/Optional;", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;)Ljava/util/Optional<Lnet/minecraft/class_3414;>;", null);
methodVisitor.visitParameter("variant", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "LEVITITE_BLEND_EMPTY", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "of", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("variant", "Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getViscosity", "(Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;Lnet/minecraft/class_1937;)I", null, null);
methodVisitor.visitParameter("variant", 0);
methodVisitor.visitParameter("world", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("variant", "Lnet/fabricmc/fabric/api/transfer/v1/fluid/FluidVariant;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
