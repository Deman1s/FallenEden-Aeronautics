package asm.dev.simulated_team.simulated.mixin.accessor;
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
public class LevelRendererAccessorDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/mixin/accessor/LevelRendererAccessor", null, "java/lang/Object", null);

classWriter.visitSource("LevelRendererAccessor.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_761;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "invokeRenderShape", "(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;Lnet/minecraft/class_265;DDDFFFF)V", null, null);
methodVisitor.visitParameter("poseStack", 0);
methodVisitor.visitParameter("consumer", 0);
methodVisitor.visitParameter("shape", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("red", 0);
methodVisitor.visitParameter("green", 0);
methodVisitor.visitParameter("blue", 0);
methodVisitor.visitParameter("alpha", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/gen/Invoker;", true);
annotationVisitor0.visit("value", "method_3291");
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("poseStack", "Lnet/minecraft/class_4587;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("consumer", "Lnet/minecraft/class_4588;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("shape", "Lnet/minecraft/class_265;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label1, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label1, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label1, 7);
methodVisitor.visitLocalVariable("red", "F", null, label0, label1, 9);
methodVisitor.visitLocalVariable("green", "F", null, label0, label1, 10);
methodVisitor.visitLocalVariable("blue", "F", null, label0, label1, 11);
methodVisitor.visitLocalVariable("alpha", "F", null, label0, label1, 12);
methodVisitor.visitMaxs(0, 13);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
