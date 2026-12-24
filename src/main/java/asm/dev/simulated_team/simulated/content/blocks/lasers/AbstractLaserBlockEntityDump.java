package asm.dev.simulated_team.simulated.content.blocks.lasers;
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
public class AbstractLaserBlockEntityDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", null, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity", null);

classWriter.visitSource("AbstractLaserBlockEntity.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", "(Lnet/minecraft/class_2591<*>;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/SmartBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_2591;", "Lnet/minecraft/class_2591<*>;", label0, label2, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getDirection", "()Lnet/minecraft/class_2350;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getNormal", "()Lnet/minecraft/class_2382;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "getDirection", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10163", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getRaycastLength", "()F", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "shouldCast", "()Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "gatherStartAndEnd", "()Lnet/createmod/catnip/data/Couple;", "()Lnet/createmod/catnip/data/Couple<Lnet/minecraft/class_243;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "getNormal", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "field_11867", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24953", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1019", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(31, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "getRaycastLength", "()F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1019", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(32, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/data/Couple", "create", "(Ljava/lang/Object;Ljava/lang/Object;)Lnet/createmod/catnip/data/Couple;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("normal", "Lnet/minecraft/class_2382;", null, label1, label4, 1);
methodVisitor.visitLocalVariable("start", "Lnet/minecraft/class_243;", null, label2, label4, 2);
methodVisitor.visitLocalVariable("end", "Lnet/minecraft/class_243;", null, label3, label4, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRenderBoundingBox", "()Lnet/minecraft/class_238;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "getRaycastLength", "()F", false);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "getNormal", "()Lnet/minecraft/class_2382;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(38, label2);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_238");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_238", "<init>", "(Lnet/minecraft/class_2338;)V", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_35862", "(I)Lnet/minecraft/class_2382;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_243", "method_24954", "(Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_18804", "(Lnet/minecraft/class_243;)Lnet/minecraft/class_238;", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/lasers/AbstractLaserBlockEntity;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("range", "I", null, label1, label3, 1);
methodVisitor.visitLocalVariable("normal", "Lnet/minecraft/class_2382;", null, label2, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
