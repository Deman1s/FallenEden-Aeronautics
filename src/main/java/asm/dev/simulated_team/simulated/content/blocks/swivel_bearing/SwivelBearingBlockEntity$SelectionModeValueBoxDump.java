package asm.dev.simulated_team.simulated.content.blocks.swivel_bearing;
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
public class SwivelBearingBlockEntity$SelectionModeValueBoxDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SelectionModeValueBox", null, "com/simibubi/create/foundation/blockEntity/behaviour/CenteredSideValueBoxTransform", null);

classWriter.visitSource("SwivelBearingBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SelectionModeValueBox", "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "SelectionModeValueBox", ACC_PRIVATE | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/function/BiPredicate;)V", "(Ljava/util/function/BiPredicate<Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;>;)V", null);
methodVisitor.visitParameter("allowedDirections", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(738, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/CenteredSideValueBoxTransform", "<init>", "(Ljava/util/function/BiPredicate;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(739, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SelectionModeValueBox;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("allowedDirections", "Ljava/util/function/BiPredicate;", "Ljava/util/function/BiPredicate<Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;>;", label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLocalOffset", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(742, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/CenteredSideValueBoxTransform", "getLocalOffset", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlock", "FACING", "Lnet/minecraft/class_2753;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(743, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.3125"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1020", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(742, label2);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getSouthLocation", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(747, label0);
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("15.75"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "voxelSpace", "(DDD)Lnet/minecraft/class_243;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SelectionModeValueBox;", null, label0, label1, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getScale", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(751, label0);
methodVisitor.visitLdcInsn(Float.valueOf("0.35"));
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$SelectionModeValueBox;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
