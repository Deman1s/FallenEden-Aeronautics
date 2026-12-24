package asm.dev.eriksonn.aeronautics.content.blocks.hot_air;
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
public class BlockEntityLiftingGasProvider$ClientBalloonInfoDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", null, "java/lang/Record", null);

classWriter.visitSource("BlockEntityLiftingGasProvider.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider", "ClientBalloonInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("clientBalloonVolume", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("clientBalloonFilled", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("clientBalloonTarget", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("clientBalloonLift", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("clientBalloonChange", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("gasCenter", "Lnet/minecraft/class_243;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientBalloonVolume", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientBalloonFilled", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientBalloonTarget", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientBalloonLift", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "clientBalloonChange", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "gasCenter", "Lnet/minecraft/class_243;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(IDDDDLnet/minecraft/class_243;)V", null, null);
methodVisitor.visitParameter("clientBalloonVolume", 0);
methodVisitor.visitParameter("clientBalloonFilled", 0);
methodVisitor.visitParameter("clientBalloonTarget", 0);
methodVisitor.visitParameter("clientBalloonLift", 0);
methodVisitor.visitParameter("clientBalloonChange", 0);
methodVisitor.visitParameter("gasCenter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonVolume", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonLift", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 8);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "gasCenter", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("clientBalloonVolume", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("clientBalloonFilled", "D", null, label0, label1, 2);
methodVisitor.visitLocalVariable("clientBalloonTarget", "D", null, label0, label1, 4);
methodVisitor.visitLocalVariable("clientBalloonLift", "D", null, label0, label1, 6);
methodVisitor.visitLocalVariable("clientBalloonChange", "D", null, label0, label1, 8);
methodVisitor.visitLocalVariable("gasCenter", "Lnet/minecraft/class_243;", null, label0, label1, 10);
methodVisitor.visitMaxs(3, 11);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "writeToNBT", "(Lnet/minecraft/class_2487;Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;)V", null, null);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitParameter("balloon", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(224, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getCenter", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitJumpInsn(IFNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(225, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Volume");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getCapacity", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10569", "(Ljava/lang/String;I)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(226, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Filled");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getTotalFilledVolume", "()D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(227, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Target");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getTotalTargetVolume", "()D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(228, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Delta");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getTotalVolumeChange", "()D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(229, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Lift");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getTotalLift", "()D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(230, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("CenterX");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getCenter", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(231, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("CenterY");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getCenter", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(232, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("CenterZ");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon", "getCenter", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10549", "(Ljava/lang/String;D)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(234, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2487;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("balloon", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/balloon/ServerBalloon;", null, label0, label10, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "readFromNBT", "(Lnet/minecraft/class_2487;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, null);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(237, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Volume");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(238, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10550", "(Ljava/lang/String;)I", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Filled");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(239, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Target");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(240, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Lift");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(241, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("Delta");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(242, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("CenterX");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(243, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("CenterY");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("CenterZ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10574", "(Ljava/lang/String;)D", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "<init>", "(IDDDDLnet/minecraft/class_243;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(237, label7);
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2487;", null, label0, label8, 0);
methodVisitor.visitMaxs(19, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;"), "clientBalloonVolume;clientBalloonFilled;clientBalloonTarget;clientBalloonLift;clientBalloonChange;gasCenter", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonVolume", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonLift", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "gasCenter", "Lnet/minecraft/class_243;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;"), "clientBalloonVolume;clientBalloonFilled;clientBalloonTarget;clientBalloonLift;clientBalloonChange;gasCenter", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonVolume", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonLift", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "gasCenter", "Lnet/minecraft/class_243;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;"), "clientBalloonVolume;clientBalloonFilled;clientBalloonTarget;clientBalloonLift;clientBalloonChange;gasCenter", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonVolume", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonLift", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "gasCenter", "Lnet/minecraft/class_243;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientBalloonVolume", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonVolume", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientBalloonFilled", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonFilled", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientBalloonTarget", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonTarget", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientBalloonLift", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonLift", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clientBalloonChange", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "clientBalloonChange", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "gasCenter", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(220, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo", "gasCenter", "Lnet/minecraft/class_243;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/BlockEntityLiftingGasProvider$ClientBalloonInfo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
