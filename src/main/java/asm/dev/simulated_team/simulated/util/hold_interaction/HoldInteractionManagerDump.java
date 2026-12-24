package asm.dev.simulated_team.simulated.util.hold_interaction;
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
public class HoldInteractionManagerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", null, "java/lang/Object", null);

classWriter.visitSource("HoldInteractionManager.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_STATIC, "crouchBlockTicks", "I", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "isActive", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "isActive", "(Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;)Z", null, null);
methodVisitor.visitParameter("blockHoldInteraction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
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
methodVisitor.visitLocalVariable("blockHoldInteraction", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "start", "(Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;)V", null, null);
methodVisitor.visitParameter("blockHoldInteraction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "stop", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "start", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(30, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("blockHoldInteraction", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;", null, label0, label5, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "stop", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(34, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "stop", "()V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(35, label3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "tick", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_746;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFLE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "unblockedShift", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNE, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(45, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitJumpInsn(IFNULL, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(49, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "getCrouchBlockingTicks", "()I", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(50, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "activeTick", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_746;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(51, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "stop", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(52, label9);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(55, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_746;", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "renderOverlay", "(Lnet/minecraft/class_332;II)V", null, null);
methodVisitor.visitParameter("graphics", 0);
methodVisitor.visitParameter("width", 0);
methodVisitor.visitParameter("height", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(59, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1690", "Lnet/minecraft/class_315;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_315", "field_1842", "Z");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction", "renderOverlay", "(Lnet/minecraft/class_332;IIZ)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(61, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("graphics", "Lnet/minecraft/class_332;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("width", "I", null, label0, label3, 1);
methodVisitor.visitLocalVariable("height", "I", null, label0, label3, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "canCrouch", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFGT, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "unblockedShift", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimDistUtil", "getClientPlayer", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_746");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_746", "field_3913", "Lnet/minecraft/class_744;");
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_744", "field_3903", "Z");
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "active", "Ldev/simulated_team/simulated/util/hold_interaction/BlockHoldInteraction;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/hold_interaction/HoldInteractionManager", "crouchBlockTicks", "I");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
