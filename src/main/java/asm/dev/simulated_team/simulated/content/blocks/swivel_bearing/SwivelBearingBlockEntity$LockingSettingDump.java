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
public class SwivelBearingBlockEntity$LockingSettingDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "Ljava/lang/Enum<Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;>;Lcom/simibubi/create/foundation/blockEntity/behaviour/scrollValue/INamedIconOptions;", "java/lang/Enum", new String[] { "com/simibubi/create/foundation/blockEntity/behaviour/scrollValue/INamedIconOptions" });

classWriter.visitSource("SwivelBearingBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity", "LockingSetting", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "UNLOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "UNLOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "translationKey", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "icon", "Lcom/simibubi/create/foundation/gui/AllIcons;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(705, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(705, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILcom/simibubi/create/foundation/gui/AllIcons;Ljava/lang/String;)V", "(Lcom/simibubi/create/foundation/gui/AllIcons;Ljava/lang/String;)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("icon", ACC_FINAL);
methodVisitor.visitParameter("name", ACC_FINAL);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(714, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(715, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "icon", "Lcom/simibubi/create/foundation/gui/AllIcons;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(716, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"simulated.generic.\u0001"});
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "translationKey", "Ljava/lang/String;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(717, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("icon", "Lcom/simibubi/create/foundation/gui/AllIcons;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label4, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getIcon", "()Lcom/simibubi/create/foundation/gui/AllIcons;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(720, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "icon", "Lcom/simibubi/create/foundation/gui/AllIcons;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getTranslationKey", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(724, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "translationKey", "Ljava/lang/String;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "shouldLock", "(I)Z", null, null);
methodVisitor.visitParameter("signal", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(728, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "UNLOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(729, label2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(731, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "LOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label3);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFLE, label5);
methodVisitor.visitInsn(ICONST_1);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "LOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label7);
methodVisitor.visitInsn(ICONST_1);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", Opcodes.INTEGER}, 2, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER});
Label label9 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPEQ, label9);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("signal", "I", null, label0, label10, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(705, label0);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "LOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "LOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "UNLOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "UNLOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(706, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LOCKED_ALWAYS");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/gui/AllIcons", "I_CONFIG_LOCKED", "Lcom/simibubi/create/foundation/gui/AllIcons;");
methodVisitor.visitLdcInsn("swivel_default_always_locked");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "<init>", "(Ljava/lang/String;ILcom/simibubi/create/foundation/gui/AllIcons;Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "LOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(707, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LOCKED_DEFAULT");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/gui/AllIcons", "I_CONFIG_LOCKED", "Lcom/simibubi/create/foundation/gui/AllIcons;");
methodVisitor.visitLdcInsn("swivel_default_locked");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "<init>", "(Ljava/lang/String;ILcom/simibubi/create/foundation/gui/AllIcons;Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "LOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(708, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("UNLOCKED_DEFAULT");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/gui/AllIcons", "I_CONFIG_UNLOCKED", "Lcom/simibubi/create/foundation/gui/AllIcons;");
methodVisitor.visitLdcInsn("swivel_default_unlocked");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "<init>", "(Ljava/lang/String;ILcom/simibubi/create/foundation/gui/AllIcons;Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "UNLOCKED_DEFAULT", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(709, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("UNLOCKED_ALWAYS");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/foundation/gui/AllIcons", "I_CONFIG_UNLOCKED", "Lcom/simibubi/create/foundation/gui/AllIcons;");
methodVisitor.visitLdcInsn("swivel_default_always_unlocked");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "<init>", "(Ljava/lang/String;ILcom/simibubi/create/foundation/gui/AllIcons;Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "UNLOCKED_ALWAYS", "Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(705, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "$values", "()[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/swivel_bearing/SwivelBearingBlockEntity$LockingSetting;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(6, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
