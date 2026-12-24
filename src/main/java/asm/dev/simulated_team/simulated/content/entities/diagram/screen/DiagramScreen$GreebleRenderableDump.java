package asm.dev.simulated_team.simulated.content.entities.diagram.screen;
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
public class DiagramScreen$GreebleRenderableDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", null, "java/lang/Record", new String[] { "net/minecraft/class_4068" });

classWriter.visitSource("DiagramScreen.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen", "GreebleRenderable", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble", "TextureSlice", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("x", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("y", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("width", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("height", "I", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("texture", "Lnet/minecraft/class_2960;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "x", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "y", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "width", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "height", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "texture", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(IIIILnet/minecraft/class_2960;Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;)V", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("width", 0);
methodVisitor.visitParameter("height", 0);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitParameter("slice", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "x", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "y", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "width", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "height", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "texture", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x", "I", null, label0, label1, 1);
methodVisitor.visitLocalVariable("y", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("width", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("height", "I", null, label0, label1, 4);
methodVisitor.visitLocalVariable("texture", "Lnet/minecraft/class_2960;", null, label0, label1, 5);
methodVisitor.visitLocalVariable("slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, label0, label1, 6);
methodVisitor.visitMaxs(2, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_25394", "(Lnet/minecraft/class_332;IIF)V", null, null);
methodVisitor.visitParameter("guiGraphics", 0);
methodVisitor.visitParameter("i", 0);
methodVisitor.visitParameter("i1", 0);
methodVisitor.visitParameter("v", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(981, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "texture", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "x", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "y", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "x", "()I", false);
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "y", "()I", false);
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "width", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice", "height", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "width", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "height", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_332", "method_25290", "(Lnet/minecraft/class_2960;IIFFIIII)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(982, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("guiGraphics", "Lnet/minecraft/class_332;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("i", "I", null, label0, label2, 2);
methodVisitor.visitLocalVariable("i1", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("v", "F", null, label0, label2, 4);
methodVisitor.visitMaxs(10, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;"), "x;y;width;height;texture;slice", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "x", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "y", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "width", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "height", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "texture", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;"), "x;y;width;height;texture;slice", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "x", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "y", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "width", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "height", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "texture", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;"), "x;y;width;height;texture;slice", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "x", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "y", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "width", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "height", "I", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "texture", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "x", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "x", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "y", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "y", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "width", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "width", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "height", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "height", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "texture", "()Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "texture", "Lnet/minecraft/class_2960;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "slice", "()Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(979, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable", "slice", "Ldev/simulated_team/simulated/content/entities/diagram/screen/Greeble$TextureSlice;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/entities/diagram/screen/DiagramScreen$GreebleRenderable;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
