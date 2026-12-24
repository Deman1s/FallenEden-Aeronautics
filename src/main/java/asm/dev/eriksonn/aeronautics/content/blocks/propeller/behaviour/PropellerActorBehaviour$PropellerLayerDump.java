package asm.dev.eriksonn.aeronautics.content.blocks.propeller.behaviour;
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
public class PropellerActorBehaviour$PropellerLayerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", null, "java/lang/Record", null);

classWriter.visitSource("PropellerActorBehaviour.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour", "PropellerLayer", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("offset", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("innerRadius", "D", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("outerRadius", "D", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "offset", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "innerRadius", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "outerRadius", "D", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(DDD)V", null, null);
methodVisitor.visitParameter("offset", 0);
methodVisitor.visitParameter("innerRadius", 0);
methodVisitor.visitParameter("outerRadius", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "offset", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("offset", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("innerRadius", "D", null, label0, label1, 3);
methodVisitor.visitLocalVariable("outerRadius", "D", null, label0, label1, 5);
methodVisitor.visitMaxs(3, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "innerRadiusSquared", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(354, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D");
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "outerRadiusSquared", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(358, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D");
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;"), "offset;innerRadius;outerRadius", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "offset", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;"), "offset;innerRadius;outerRadius", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "offset", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;"), "offset;innerRadius;outerRadius", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "offset", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "offset", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "offset", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "innerRadius", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "innerRadius", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "outerRadius", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(352, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer", "outerRadius", "D");
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour$PropellerLayer;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
