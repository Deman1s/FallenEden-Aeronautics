package asm.dev.simulated_team.simulated.content.items.plunger_launcher;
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
public class PlungerLauncherItem$BarrelAndCorrectionInfoDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", null, "java/lang/Record", null);

classWriter.visitSource("PlungerLauncherItem.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem", "BarrelAndCorrectionInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("barrelPos", "Lnet/minecraft/class_243;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("motion", "Lnet/minecraft/class_243;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "barrelPos", "Lnet/minecraft/class_243;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "motion", "Lnet/minecraft/class_243;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V", null, null);
methodVisitor.visitParameter("barrelPos", 0);
methodVisitor.visitParameter("motion", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "barrelPos", "Lnet/minecraft/class_243;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "motion", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("barrelPos", "Lnet/minecraft/class_243;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("motion", "Lnet/minecraft/class_243;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;"), "barrelPos;motion", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "barrelPos", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "motion", "Lnet/minecraft/class_243;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;"), "barrelPos;motion", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "barrelPos", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "motion", "Lnet/minecraft/class_243;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;"), "barrelPos;motion", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "barrelPos", "Lnet/minecraft/class_243;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "motion", "Lnet/minecraft/class_243;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "barrelPos", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "barrelPos", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "motion", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo", "motion", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/items/plunger_launcher/PlungerLauncherItem$BarrelAndCorrectionInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
