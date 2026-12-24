package asm.dev.simulated_team.simulated.content.blocks.torsion_spring;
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
public class TorsionSpringBlockEntity$Output$StateDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "Ljava/lang/Enum<Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;>;", "java/lang/Enum", null);

classWriter.visitSource("TorsionSpringBlockEntity.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity");

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output", "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity", "Output", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output", "State", ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "STOPPED", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "TURNING", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(360, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(360, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State");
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
methodVisitor.visitLineNumber(360, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(360, label0);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "STOPPED", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "TURNING", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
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
methodVisitor.visitLineNumber(361, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("STOPPED");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "STOPPED", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(362, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("TURNING");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "TURNING", "Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(360, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "$values", "()[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State", "$VALUES", "[Ldev/simulated_team/simulated/content/blocks/torsion_spring/TorsionSpringBlockEntity$Output$State;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
