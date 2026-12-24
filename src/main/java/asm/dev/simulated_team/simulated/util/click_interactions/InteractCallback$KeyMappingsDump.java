package asm.dev.simulated_team.simulated.util.click_interactions;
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
public class InteractCallback$KeyMappingsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", null, "java/lang/Record", null);

classWriter.visitSource("InteractCallback.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/util/click_interactions/InteractCallback");

classWriter.visitInnerClass("dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "dev/simulated_team/simulated/util/click_interactions/InteractCallback", "KeyMappings", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("use", "Lnet/minecraft/class_304;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("attack", "Lnet/minecraft/class_304;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("middle", "Lnet/minecraft/class_304;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "use", "Lnet/minecraft/class_304;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "attack", "Lnet/minecraft/class_304;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "middle", "Lnet/minecraft/class_304;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "MAPPINGS", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_304;Lnet/minecraft/class_304;Lnet/minecraft/class_304;)V", null, null);
methodVisitor.visitParameter("use", 0);
methodVisitor.visitParameter("attack", 0);
methodVisitor.visitParameter("middle", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("use", "Lnet/minecraft/class_304;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("attack", "Lnet/minecraft/class_304;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("middle", "Lnet/minecraft/class_304;", null, label0, label1, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getMappings", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(65, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "MAPPINGS", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "populateMappings", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1690", "Lnet/minecraft/class_315;");
methodVisitor.visitVarInsn(ASTORE, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(70, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_315", "field_1904", "Lnet/minecraft/class_304;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_315", "field_1886", "Lnet/minecraft/class_304;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_315", "field_1871", "Lnet/minecraft/class_304;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "<init>", "(Lnet/minecraft/class_304;Lnet/minecraft/class_304;Lnet/minecraft/class_304;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("options", "Lnet/minecraft/class_315;", null, label1, label2, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;"), "use;attack;middle", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;"), "use;attack;middle", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;"), "use;attack;middle", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "use", "()Lnet/minecraft/class_304;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "use", "Lnet/minecraft/class_304;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "attack", "()Lnet/minecraft/class_304;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "attack", "Lnet/minecraft/class_304;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "middle", "()Lnet/minecraft/class_304;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "middle", "Lnet/minecraft/class_304;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "populateMappings", "()Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings", "MAPPINGS", "Ldev/simulated_team/simulated/util/click_interactions/InteractCallback$KeyMappings;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
