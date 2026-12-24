package asm.dev.simulated_team.simulated.content.blocks.redstone_magnet;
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
public class MagnetPair$PairDataDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", null, "java/lang/Record", null);

classWriter.visitSource("MagnetPair.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair", "PairData", ACC_PROTECTED | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("relativePosition", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("moment1", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("moment2", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("magnet1Pos", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("magnet2Pos", "Lorg/joml/Vector3dc;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("distance", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("forceScale", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("torqueScale", "D", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "relativePosition", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "moment1", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "moment2", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "magnet1Pos", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "magnet2Pos", "Lorg/joml/Vector3dc;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "distance", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "forceScale", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "torqueScale", "D", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "(Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;Ldev/ryanhcode/sable/sublevel/ServerSubLevel;Ldev/ryanhcode/sable/sublevel/ServerSubLevel;Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;DDD)V", null, null);
methodVisitor.visitParameter("relativePosition", 0);
methodVisitor.visitParameter("moment1", 0);
methodVisitor.visitParameter("moment2", 0);
methodVisitor.visitParameter("magnet1", 0);
methodVisitor.visitParameter("magnet2", 0);
methodVisitor.visitParameter("body1", 0);
methodVisitor.visitParameter("body2", 0);
methodVisitor.visitParameter("magnet1Pos", 0);
methodVisitor.visitParameter("magnet2Pos", 0);
methodVisitor.visitParameter("distance", 0);
methodVisitor.visitParameter("forceScale", 0);
methodVisitor.visitParameter("torqueScale", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "relativePosition", "Lorg/joml/Vector3dc;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment1", "Lorg/joml/Vector3dc;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment2", "Lorg/joml/Vector3dc;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1Pos", "Lorg/joml/Vector3dc;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2Pos", "Lorg/joml/Vector3dc;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 10);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "distance", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 12);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "forceScale", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 14);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "torqueScale", "D");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("relativePosition", "Lorg/joml/Vector3dc;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("moment1", "Lorg/joml/Vector3dc;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("moment2", "Lorg/joml/Vector3dc;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null, label0, label1, 5);
methodVisitor.visitLocalVariable("body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, label0, label1, 6);
methodVisitor.visitLocalVariable("body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, label0, label1, 7);
methodVisitor.visitLocalVariable("magnet1Pos", "Lorg/joml/Vector3dc;", null, label0, label1, 8);
methodVisitor.visitLocalVariable("magnet2Pos", "Lorg/joml/Vector3dc;", null, label0, label1, 9);
methodVisitor.visitLocalVariable("distance", "D", null, label0, label1, 10);
methodVisitor.visitLocalVariable("forceScale", "D", null, label0, label1, 12);
methodVisitor.visitLocalVariable("torqueScale", "D", null, label0, label1, 14);
methodVisitor.visitMaxs(3, 16);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;"), "relativePosition;moment1;moment2;magnet1;magnet2;body1;body2;magnet1Pos;magnet2Pos;distance;forceScale;torqueScale", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "relativePosition", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment1", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment2", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1Pos", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2Pos", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "distance", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "forceScale", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "torqueScale", "D", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;"), "relativePosition;moment1;moment2;magnet1;magnet2;body1;body2;magnet1Pos;magnet2Pos;distance;forceScale;torqueScale", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "relativePosition", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment1", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment2", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1Pos", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2Pos", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "distance", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "forceScale", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "torqueScale", "D", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;"), "relativePosition;moment1;moment2;magnet1;magnet2;body1;body2;magnet1Pos;magnet2Pos;distance;forceScale;torqueScale", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "relativePosition", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment1", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment2", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1Pos", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2Pos", "Lorg/joml/Vector3dc;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "distance", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "forceScale", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "torqueScale", "D", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "relativePosition", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "relativePosition", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "moment1", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment1", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "moment2", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "moment2", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "magnet1", "()Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "magnet2", "()Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/SimMagnet;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "body1", "()Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body1", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "body2", "()Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "body2", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "magnet1Pos", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet1Pos", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "magnet2Pos", "()Lorg/joml/Vector3dc;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "magnet2Pos", "Lorg/joml/Vector3dc;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "distance", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "distance", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "forceScale", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "forceScale", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "torqueScale", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(319, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData", "torqueScale", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/redstone_magnet/MagnetPair$PairData;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
