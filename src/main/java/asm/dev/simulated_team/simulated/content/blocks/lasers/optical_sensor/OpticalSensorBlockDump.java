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
public class OpticalSensorBlockDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "Lcom/simibubi/create/content/redstone/DirectedDirectionalBlock;Lcom/simibubi/create/foundation/block/IBE<Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity;>;Ldev/simulated_team/simulated/multiloader/CommonRedstoneBlock;", "com/simibubi/create/content/redstone/DirectedDirectionalBlock", new String[] { "com/simibubi/create/foundation/block/IBE", "dev/simulated_team/simulated/multiloader/CommonRedstoneBlock" });

classWriter.visitSource("OpticalSensorBlock.java", null);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2689$class_2690", "net/minecraft/class_2689", "class_2690", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "POWERED", "Lnet/minecraft/class_2746;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/DirectedDirectionalBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_4970$class_2251;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", "(Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;)V", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_2769");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2689$class_2690", "method_11667", "([Lnet/minecraft/class_2769;)Lnet/minecraft/class_2689$class_2690;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/DirectedDirectionalBlock", "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_2689$class_2690;", "Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;", label0, label3, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitParameter("hitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity", "tryApplyDye", "(Lnet/minecraft/class_1799;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10263", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10264", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10260", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_28391", "Lnet/minecraft/class_3414;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15248", "Lnet/minecraft/class_3419;");
methodVisitor.visitLdcInsn(Float.valueOf("0.3"));
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8486", "(DDDLnet/minecraft/class_3414;Lnet/minecraft/class_3419;FFZ)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(49, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9062", "field_47728", "Lnet/minecraft/class_9062;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(51, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/DirectedDirectionalBlock", "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", false);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity;", null, label2, label1, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label5, 5);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label5, 6);
methodVisitor.visitLocalVariable("hitResult", "Lnet/minecraft/class_3965;", null, label0, label5, 7);
methodVisitor.visitMaxs(12, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "method_9564", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_7715", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8036", "()Lnet/minecraft/class_1657;", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8036", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_21749", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2350"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2350"});
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(59, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11052", "Lnet/minecraft/class_2350$class_2351;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(60, label7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "TARGET", "Lnet/minecraft/class_2754;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11036", "Lnet/minecraft/class_2350;");
Label label8 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2738", "field_12473", "Lnet/minecraft/class_2738;");
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "net/minecraft/class_1750", "net/minecraft/class_2680", "net/minecraft/class_2350", "net/minecraft/class_2350"}, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2754"});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2738", "field_12475", "Lnet/minecraft/class_2738;");
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "net/minecraft/class_1750", "net/minecraft/class_2680", "net/minecraft/class_2350", "net/minecraft/class_2350"}, 3, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2754", "net/minecraft/class_2738"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(61, label10);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8042", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(64, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label1, label11, 2);
methodVisitor.visitLocalVariable("facing", "Lnet/minecraft/class_2350;", null, label2, label11, 3);
methodVisitor.visitLocalVariable("preferredFacing", "Lnet/minecraft/class_2350;", null, label5, label11, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "commonConnectRedstone", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("side", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1922;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("side", "Lnet/minecraft/class_2350;", null, label0, label3, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9536", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("newState", 0);
methodVisitor.visitParameter("isMoving", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(73, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_31709", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitJumpInsn(IF_ACMPEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(74, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/block/IBE", "onRemove", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(75, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8544", "(Lnet/minecraft/class_2338;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(77, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label0, label4, 4);
methodVisitor.visitLocalVariable("isMoving", "Z", null, label0, label4, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9506", "(Lnet/minecraft/class_2680;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "commonCheckWeakPower", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_8235;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("side", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_8235;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("side", "Lnet/minecraft/class_2350;", null, label0, label1, 4);
methodVisitor.visitMaxs(1, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9524", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)I", null, null);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("blockAccess", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("side", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_1922", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(90, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(91, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "method_9506", "(Lnet/minecraft/class_2680;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "field_11177", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitJumpInsn(IF_ACMPEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(92, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity", "getRaycastLength", "()F", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity", "getRayDistance", "()F", false);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitLdcInsn(Float.valueOf("15.0"));
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity", "getRaycastLength", "()F", false);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "round", "(F)I", false);
methodVisitor.visitVarInsn(ISTORE, 6);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(95, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity", Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("blockAccess", "Lnet/minecraft/class_1922;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("side", "Lnet/minecraft/class_2350;", null, label0, label5, 4);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity;", null, label1, label5, 5);
methodVisitor.visitLocalVariable("power", "I", null, label2, label5, 6);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(99, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityType", "()Lnet/minecraft/class_2591;", "()Lnet/minecraft/class_2591<+Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockEntityTypes", "OPTICAL_SENSOR", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/lasers/optical_sensor/OpticalSensorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
