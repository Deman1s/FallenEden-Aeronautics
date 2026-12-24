package asm.com.simibubi.create.content.equipment.potatoCannon;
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
public class PotatoCannonAmmoDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", null, "java/lang/Record", null);

classWriter.visitSource("PotatoCannonAmmo.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("stack", "Lnet/minecraft/class_1799;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "stack", "Lnet/minecraft/class_1799;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_1799;Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;)V", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "stack", "Lnet/minecraft/class_1799;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;"), "stack;type", new Handle(Opcodes.H_GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "stack", "Lnet/minecraft/class_1799;", false), new Handle(Opcodes.H_GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;"), "stack;type", new Handle(Opcodes.H_GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "stack", "Lnet/minecraft/class_1799;", false), new Handle(Opcodes.H_GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;"), "stack;type", new Handle(Opcodes.H_GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "stack", "Lnet/minecraft/class_1799;", false), new Handle(Opcodes.H_GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "stack", "()Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "stack", "Lnet/minecraft/class_1799;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "type", "()Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo", "type", "Lcom/simibubi/create/api/equipment/potatoCannon/PotatoCannonProjectileType;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/simibubi/create/content/equipment/potatoCannon/PotatoCannonAmmo;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
