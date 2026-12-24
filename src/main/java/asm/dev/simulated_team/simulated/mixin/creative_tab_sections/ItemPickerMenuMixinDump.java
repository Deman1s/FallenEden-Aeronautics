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
public class ItemPickerMenuMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/mixin/creative_tab_sections/ItemPickerMenuMixin", null, "java/lang/Object", null);

classWriter.visitSource("ItemPickerMenuMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_481$class_483;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("net/minecraft/class_481$class_483", "net/minecraft/class_481", "class_483", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "field_2897", "Lnet/minecraft/class_2371;", "Lnet/minecraft/class_2371<Lnet/minecraft/class_1799;>;", null);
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
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/creative_tab_sections/ItemPickerMenuMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "method_47425", "(F)I", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "simulated$scrollTo", "(FLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("f", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_2473(F)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "HEAD");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/service/SimTabService", "INSTANCE", "Ldev/simulated_team/simulated/service/SimTabService;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/service/SimTabService", "getCreativeTab", "()Lnet/minecraft/class_1761;", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/mixin/accessor/CreativeModeInventoryScreenSelectedTabAccessor", "simulated$getSelectedTab", "()Lnet/minecraft/class_1761;", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(26, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/mixin/creative_tab_sections/ItemPickerMenuMixin", "field_2897", "Lnet/minecraft/class_2371;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/SimulatedCreativeTab", "padMenuItems", "(Ljava/util/List;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/mixin/creative_tab_sections/ItemPickerMenuMixin", "method_47425", "(F)I", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/registrate/simulated_tab/SimulatedCreativeTab", "CURRENT_ROW", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(30, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/mixin/creative_tab_sections/ItemPickerMenuMixin;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("f", "F", null, label0, label4, 1);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
