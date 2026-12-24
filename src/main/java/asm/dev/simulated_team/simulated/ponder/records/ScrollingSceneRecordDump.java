package asm.dev.simulated_team.simulated.ponder.records;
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
public class ScrollingSceneRecordDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", null, "java/lang/Record", null);

classWriter.visitSource("ScrollingSceneRecord.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("groundClose", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("groundFar", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("directionTravelling", "Lnet/minecraft/class_2350;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("groundLength", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("ticksPerCycle", "I", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "groundClose", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "groundFar", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "directionTravelling", "Lnet/minecraft/class_2350;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "groundLength", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "ticksPerCycle", "I", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;Lnet/createmod/ponder/api/element/ElementLink;Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2350;II)V", "(Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;Lnet/minecraft/class_2350;II)V", null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("groundClose", 0);
methodVisitor.visitParameter("groundFar", 0);
methodVisitor.visitParameter("directionTravelling", 0);
methodVisitor.visitParameter("groundLength", 0);
methodVisitor.visitParameter("ticksPerCycle", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "Lnet/createmod/ponder/api/element/ElementLink;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "Lnet/createmod/ponder/api/element/ElementLink;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "directionTravelling", "Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundLength", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "I");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("groundClose", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label1, 2);
methodVisitor.visitLocalVariable("groundFar", "Lnet/createmod/ponder/api/element/ElementLink;", "Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", label0, label1, 3);
methodVisitor.visitLocalVariable("directionTravelling", "Lnet/minecraft/class_2350;", null, label0, label1, 4);
methodVisitor.visitLocalVariable("groundLength", "I", null, label0, label1, 5);
methodVisitor.visitLocalVariable("ticksPerCycle", "I", null, label0, label1, 6);
methodVisitor.visitMaxs(2, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;"), "scene;groundClose;groundFar;directionTravelling;groundLength;ticksPerCycle", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "Lnet/createmod/ponder/api/element/ElementLink;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "Lnet/createmod/ponder/api/element/ElementLink;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "directionTravelling", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundLength", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "I", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;"), "scene;groundClose;groundFar;directionTravelling;groundLength;ticksPerCycle", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "Lnet/createmod/ponder/api/element/ElementLink;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "Lnet/createmod/ponder/api/element/ElementLink;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "directionTravelling", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundLength", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "I", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;"), "scene;groundClose;groundFar;directionTravelling;groundLength;ticksPerCycle", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "Lnet/createmod/ponder/api/element/ElementLink;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "Lnet/createmod/ponder/api/element/ElementLink;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "directionTravelling", "Lnet/minecraft/class_2350;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundLength", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "I", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "scene", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "groundClose", "()Lnet/createmod/ponder/api/element/ElementLink;", "()Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundClose", "Lnet/createmod/ponder/api/element/ElementLink;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "groundFar", "()Lnet/createmod/ponder/api/element/ElementLink;", "()Lnet/createmod/ponder/api/element/ElementLink<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundFar", "Lnet/createmod/ponder/api/element/ElementLink;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "directionTravelling", "()Lnet/minecraft/class_2350;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "directionTravelling", "Lnet/minecraft/class_2350;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "groundLength", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "groundLength", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "ticksPerCycle", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/ponder/records/ScrollingSceneRecord", "ticksPerCycle", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/ponder/records/ScrollingSceneRecord;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
