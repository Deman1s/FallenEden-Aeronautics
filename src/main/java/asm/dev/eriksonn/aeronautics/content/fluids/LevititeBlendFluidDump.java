package asm.dev.eriksonn.aeronautics.content.fluids;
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
public class LevititeBlendFluidDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid", null, "java/lang/Object", null);

classWriter.visitSource("LevititeBlendFluid.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid$AttributeHandler", "dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid", "AttributeHandler", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Lnet/minecraft/class_6862;", "Lnet/minecraft/class_6862<Lnet/minecraft/class_3611;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MOTION_SCALE", "D", null, Double.valueOf("-0.0023333332501351833"));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FOG_RED", "F", null, Float.valueOf("0.0627451"));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FOG_GREEN", "F", null, Float.valueOf("0.24313726"));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FOG_BLUE", "F", null, Float.valueOf("0.26666668"));
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "move", "(Lnet/minecraft/class_1309;Lnet/minecraft/class_243;DD)V", null, null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("movementVector", 0);
methodVisitor.visitParameter("gravity", 0);
methodVisitor.visitParameter("fluidHeight", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_23318", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(63, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPG);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFGE, label2);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.DOUBLE}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(64, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18276", "()Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(65, label6);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitInsn(DSUB);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "clamp", "(DDD)D", false);
methodVisitor.visitVarInsn(DSTORE, 2);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(68, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.02"));
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_5724", "(FLnet/minecraft/class_243;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(69, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1313", "field_6308", "Lnet/minecraft/class_1313;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_5784", "(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(70, label8);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_29241", "()D", false);
methodVisitor.visitInsn(DCMPG);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFGT, label9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(71, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitLdcInsn(Double.valueOf("0.699999988079071"));
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_18805", "(DDD)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18799", "(Lnet/minecraft/class_243;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(72, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_26317", "(DZLnet/minecraft/class_243;)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18799", "(Lnet/minecraft/class_243;)V", false);
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(74, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18799", "(Lnet/minecraft/class_243;)V", false);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(77, label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label13);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(78, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitInsn(DNEG);
methodVisitor.visitLdcInsn(Double.valueOf("4.0"));
methodVisitor.visitInsn(DDIV);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1031", "(DDD)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18799", "(Lnet/minecraft/class_243;)V", false);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(81, label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(82, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1309", "field_5976", "Z");
Label label16 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label16);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1351", "D");
methodVisitor.visitLdcInsn(Double.valueOf("0.6000000238418579"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_23318", "()D", false);
methodVisitor.visitInsn(DSUB);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_5654", "(DDD)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(83, label17);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1352", "D");
methodVisitor.visitLdcInsn(Double.valueOf("0.30000001192092896"));
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_243", "field_1350", "D");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1309", "method_18800", "(DDD)V", false);
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(85, label16);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_243"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1309;", null, label0, label18, 0);
methodVisitor.visitLocalVariable("movementVector", "Lnet/minecraft/class_243;", null, label0, label18, 1);
methodVisitor.visitLocalVariable("gravity", "D", null, label0, label18, 2);
methodVisitor.visitLocalVariable("fluidHeight", "D", null, label0, label18, 4);
methodVisitor.visitLocalVariable("originalY", "D", null, label1, label18, 6);
methodVisitor.visitLocalVariable("falling", "Z", null, label4, label18, 8);
methodVisitor.visitLocalVariable("interV", "Lnet/minecraft/class_243;", null, label15, label18, 9);
methodVisitor.visitMaxs(8, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7924", "field_41270", "Lnet/minecraft/class_5321;");
methodVisitor.visitLdcInsn("c");
methodVisitor.visitLdcInsn("levitite_blend");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_6862", "method_40092", "(Lnet/minecraft/class_5321;Lnet/minecraft/class_2960;)Lnet/minecraft/class_6862;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/fluids/LevititeBlendFluid", "TAG", "Lnet/minecraft/class_6862;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
