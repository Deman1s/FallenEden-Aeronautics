package asm.dev.simulated_team.simulated.content.blocks.handle;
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
public class PlayerHoldingHandleRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", null, "java/lang/Object", null);

classWriter.visitSource("PlayerHoldingHandleRenderer.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "holdingPlayers", "Ljava/util/Set;", "Ljava/util/Set<Ljava/util/UUID;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "updatePlayerList", "(Ljava/util/Collection;)V", "(Ljava/util/Collection<Ljava/util/UUID;>;)V", null);
methodVisitor.visitParameter("uuids", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "holdingPlayers", "Ljava/util/Set;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "clear", "()V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "holdingPlayers", "Ljava/util/Set;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "addAll", "(Ljava/util/Collection;)Z", true);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(17, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("uuids", "Ljava/util/Collection;", "Ljava/util/Collection<Ljava/util/UUID;>;", label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "afterSetupAnim", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_572;)V", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_572<*>;)V", null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("model", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "holdingPlayers", "Ljava/util/Set;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5667", "()Ljava/util/UUID;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "contains", "(Ljava/lang/Object;)Z", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "setHangingPose", "(Lnet/minecraft/class_572;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("model", "Lnet/minecraft/class_572;", "Lnet/minecraft/class_572<*>;", label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "setHangingPose", "(Lnet/minecraft/class_572;)V", "(Lnet/minecraft/class_572<*>;)V", null);
methodVisitor.visitParameter("model", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_1493", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(27, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_27433", "Lnet/minecraft/class_630;");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "net/minecraft/class_630", "field_3674", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(28, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_27433", "Lnet/minecraft/class_630;");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "net/minecraft/class_630", "field_3674", "F");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(29, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_27433", "Lnet/minecraft/class_630;");
methodVisitor.visitLdcInsn(Double.valueOf("-80.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_3398", "Lnet/minecraft/class_630;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_630", "field_3654", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitFieldInsn(PUTFIELD, "net/minecraft/class_630", "field_3654", "F");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(30, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_3401", "Lnet/minecraft/class_630;");
methodVisitor.visitLdcInsn(Double.valueOf("-80.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitInsn(D2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_3398", "Lnet/minecraft/class_630;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_630", "field_3654", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitFieldInsn(PUTFIELD, "net/minecraft/class_630", "field_3654", "F");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(31, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_3401", "Lnet/minecraft/class_630;");
methodVisitor.visitLdcInsn(Double.valueOf("-15.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitInsn(D2F);
methodVisitor.visitFieldInsn(PUTFIELD, "net/minecraft/class_630", "field_3675", "F");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(32, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_572", "field_27433", "Lnet/minecraft/class_630;");
methodVisitor.visitLdcInsn(Double.valueOf("15.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitInsn(D2F);
methodVisitor.visitFieldInsn(PUTFIELD, "net/minecraft/class_630", "field_3675", "F");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("model", "Lnet/minecraft/class_572;", "Lnet/minecraft/class_572<*>;", label0, label8, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitTypeInsn(NEW, "java/util/HashSet");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashSet", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/handle/PlayerHoldingHandleRenderer", "holdingPlayers", "Ljava/util/Set;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
