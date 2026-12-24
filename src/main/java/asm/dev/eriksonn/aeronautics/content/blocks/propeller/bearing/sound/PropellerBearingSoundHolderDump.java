package asm.dev.eriksonn.aeronautics.content.blocks.propeller.bearing.sound;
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
public class PropellerBearingSoundHolderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", null, "java/lang/Record", null);

classWriter.visitSource("PropellerBearingSoundHolder.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;)V", null, null);
methodVisitor.visitParameter("small", 0);
methodVisitor.visitParameter("large", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;"), "small;large", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;"), "small;large", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;"), "small;large", new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", false), new Handle(Opcodes.H_GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "small", "()Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "small", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "large", "()Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(3, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder", "large", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundInstance;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/sound/PropellerBearingSoundHolder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
