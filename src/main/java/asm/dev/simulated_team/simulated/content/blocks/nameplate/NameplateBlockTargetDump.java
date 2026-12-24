package asm.dev.simulated_team.simulated.content.blocks.nameplate;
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
public class NameplateBlockTargetDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget", null, "dev/simulated_team/simulated/api/ConditionalDisplayTarget", null);

classWriter.visitSource("NameplateBlockTarget.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAMEPLATE", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/ConditionalDisplayTarget", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "register", "()Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitLdcInsn("nameplate");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/RegistryBridge", "register", "(Lnet/minecraft/class_2960;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(22, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("target", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label1, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "allowsWriting", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)Z", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "getTargetBlockEntity", "()Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity", "waxed", "Z");
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("nbe", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity;", null, label2, label1, 2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label4, 1);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getErrorMessage", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitLdcInsn("nameplate.target.unwaxed");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/data/SimLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/theme/Color", "RED", "Lnet/createmod/catnip/theme/Color;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "color", "(Lnet/createmod/catnip/theme/Color;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "acceptText", "(ILjava/util/List;Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)V", "(ILjava/util/List<Lnet/minecraft/class_5250;>;Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)V", null);
methodVisitor.visitParameter("line", 0);
methodVisitor.visitParameter("text", 0);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/content/redstone/displayLink/DisplayLinkContext", "getTargetBlockEntity", "()Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity", "waxed", "Z");
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(37, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "get", "(I)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_5250");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "getString", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity", "setName", "(Ljava/lang/String;ZLnet/minecraft/class_1657;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("nbe", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockEntity;", null, label2, label1, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("line", "I", null, label0, label4, 1);
methodVisitor.visitLocalVariable("text", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_5250;>;", label0, label4, 2);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label4, 3);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "provideStats", "(Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;)Lcom/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/redstone/displayLink/target/DisplayTargetStats", "<init>", "(IILcom/simibubi/create/api/behaviour/display/DisplayTarget;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/simibubi/create/content/redstone/displayLink/DisplayLinkContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLineOptionText", "(I)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("line", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitLdcInsn("display_target.single_line");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/utility/CreateLang", "translateDirect", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("line", "I", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget", "register", "()Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget", "NAMEPLATE", "Ldev/simulated_team/simulated/content/blocks/nameplate/NameplateBlockTarget;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
