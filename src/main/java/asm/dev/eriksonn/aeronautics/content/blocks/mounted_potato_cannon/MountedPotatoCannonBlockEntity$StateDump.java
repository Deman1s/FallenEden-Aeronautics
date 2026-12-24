package asm.dev.eriksonn.aeronautics.content.blocks.mounted_potato_cannon;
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
public class MountedPotatoCannonBlockEntity$StateDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "Ljava/lang/Enum<Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;>;", "java/lang/Enum", null);

classWriter.visitSource("MountedPotatoCannonBlockEntity.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity", "State", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CHARGED", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "FIRING", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CHARGING", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(373, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "$VALUES", "[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(373, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(373, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(373, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "CHARGED", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "FIRING", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "CHARGING", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(374, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CHARGED");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "CHARGED", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(375, label1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("FIRING");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "FIRING", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(376, label2);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CHARGING");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "CHARGING", "Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(373, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "$values", "()[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State", "$VALUES", "[Ldev/eriksonn/aeronautics/content/blocks/mounted_potato_cannon/MountedPotatoCannonBlockEntity$State;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
