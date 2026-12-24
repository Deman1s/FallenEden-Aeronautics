package asm.dev.simulated_team.simulated.content.blocks.lasers.optical_sensor;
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
public class OpticalSensorBlockEntity$FilterValueBoxTransformDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$FilterValueBoxTransform", null, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", null);

classWriter.visitSource("OpticalSensorBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity");

classWriter.visitInnerClass("com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform", "Sided", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$FilterValueBoxTransform", "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity", "FilterValueBoxTransform", ACC_PRIVATE | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(235, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$FilterValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "isSideActive", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(237, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$1", "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "TARGET", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2738");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2738", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitLookupSwitchInsn(label2, new int[] { 1, 2 }, new Label[] { label1, label1 });
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(238, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(239, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11036", "Lnet/minecraft/class_2350;");
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(240, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2350"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label4);
methodVisitor.visitInsn(ICONST_1);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(237, label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$FilterValueBoxTransform;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label6, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getSouthLocation", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(244, label0);
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("8.0"));
methodVisitor.visitLdcInsn(Double.valueOf("15.5"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/VecHelper", "voxelSpace", "(DDD)Lnet/minecraft/class_243;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$FilterValueBoxTransform;", null, label0, label1, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "rotate", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_4587;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(248, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform$Sided", "rotate", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_4587;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(249, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/content/redstone/DirectedDirectionalBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(250, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11052", "Lnet/minecraft/class_2350$class_2351;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(251, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity$FilterValueBoxTransform", "getSide", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11036", "Lnet/minecraft/class_2350;");
methodVisitor.visitJumpInsn(IF_ACMPNE, label3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(252, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/transform/TransformStack", "of", "(Lnet/minecraft/class_4587;)Ldev/engine_room/flywheel/lib/transform/PoseTransformStack;", true);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/math/AngleHelper", "horizontalAngle", "(Lnet/minecraft/class_2350;)F", false);
methodVisitor.visitInsn(FNEG);
methodVisitor.visitLdcInsn(Float.valueOf("180.0"));
methodVisitor.visitInsn(FADD);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/engine_room/flywheel/lib/transform/PoseTransformStack", "rotateZDegrees", "(F)Ldev/engine_room/flywheel/lib/transform/Rotate;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(255, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2350"}, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
