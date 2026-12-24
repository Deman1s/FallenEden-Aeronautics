package asm.dev.simulated_team.simulated.util;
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
public class SimMathUtils$GridQuatsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "Ljava/lang/Enum<Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;>;Lit/unimi/dsi/fastutil/objects/ObjectIterable<Lorg/joml/Quaterniondc;>;", "java/lang/Enum", new String[] { "it/unimi/dsi/fastutil/objects/ObjectIterable" });

classWriter.visitSource("SimMathUtils.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/util/SimMathUtils");

classWriter.visitInnerClass("dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "dev/simulated_team/simulated/util/SimMathUtils", "GridQuats", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ALL", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "X_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Y_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Z_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "REAL", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "currentQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;", "Lit/unimi/dsi/fastutil/objects/ObjectList<Lorg/joml/Quaterniondc;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "oppositeQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;", "Lit/unimi/dsi/fastutil/objects/ObjectList<Lorg/joml/Quaterniondc;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "$VALUES", "[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
methodVisitor.visitParameter("name", ACC_MANDATED);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;II)V", "(I)V", null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter("bitPattern", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(176, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(173, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils", "ALL_QUATS", "[Lorg/joml/Quaterniondc;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "<init>", "(I)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "currentQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(174, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils", "ALL_QUATS", "[Lorg/joml/Quaterniondc;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "<init>", "(I)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "oppositeQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(177, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils", "ALL_QUATS", "[Lorg/joml/Quaterniondc;");
methodVisitor.visitVarInsn(ASTORE, 4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 5);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 6);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "java/lang/String", Opcodes.INTEGER, Opcodes.INTEGER, "[Lorg/joml/Quaterniondc;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 5);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(178, label6);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IAND);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFLE, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "currentQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"org/joml/Quaterniondc"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "oppositeQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"it/unimi/dsi/fastutil/objects/ObjectList"});
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/ObjectList", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(179, label9);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISHR);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(177, label10);
methodVisitor.visitIincInsn(6, 1);
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(181, label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "java/lang/String", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("q", "Lorg/joml/Quaterniondc;", null, label6, label10, 7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("bitPattern", "I", null, label0, label11, 3);
methodVisitor.visitMaxs(4, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "opposite", "()Lit/unimi/dsi/fastutil/objects/ObjectIterable;", "()Lit/unimi/dsi/fastutil/objects/ObjectIterable<Lorg/joml/Quaterniondc;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(184, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "oppositeQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitInvokeDynamicInsn("iterator", "(Lit/unimi/dsi/fastutil/objects/ObjectList;)Lit/unimi/dsi/fastutil/objects/ObjectIterable;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Lit/unimi/dsi/fastutil/objects/ObjectIterator;"), new Handle(Opcodes.H_INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/ObjectList", "iterator", "()Lit/unimi/dsi/fastutil/objects/ObjectListIterator;", true), Type.getType("()Lit/unimi/dsi/fastutil/objects/ObjectIterator;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "iterator", "()Lit/unimi/dsi/fastutil/objects/ObjectIterator;", "()Lit/unimi/dsi/fastutil/objects/ObjectIterator<Lorg/joml/Quaterniondc;>;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(189, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "currentQuats", "Lit/unimi/dsi/fastutil/objects/ObjectList;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "it/unimi/dsi/fastutil/objects/ObjectList", "iterator", "()Lit/unimi/dsi/fastutil/objects/ObjectListIterator;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "iterator", "()Ljava/util/Iterator;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "iterator", "()Lit/unimi/dsi/fastutil/objects/ObjectIterator;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "ALL", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "X_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "Y_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "Z_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "REAL", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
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
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ALL");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(SIPUSH, 2047);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "ALL", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(168, label1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("X_AXIS");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitIntInsn(BIPUSH, 19);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "X_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(169, label2);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Y_AXIS");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitIntInsn(BIPUSH, 37);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "Y_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(170, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Z_AXIS");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitIntInsn(BIPUSH, 73);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "Z_AXIS", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(171, label4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("REAL");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitIntInsn(SIPUSH, 1137);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "REAL", "Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(166, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "$values", "()[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/util/SimMathUtils$GridQuats", "$VALUES", "[Ldev/simulated_team/simulated/util/SimMathUtils$GridQuats;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
