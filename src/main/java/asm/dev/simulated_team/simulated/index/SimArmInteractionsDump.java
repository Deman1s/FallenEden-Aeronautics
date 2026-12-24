package asm.dev.simulated_team.simulated.index;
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
public class SimArmInteractionsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimArmInteractions", null, "java/lang/Object", null);

classWriter.visitSource("SimArmInteractions.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineInteractionPoint");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimArmInteractions$NavTableType");

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimArmInteractions$NavTablePoint");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType", "dev/simulated_team/simulated/index/SimArmInteractions", "PortableEngineType", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$NavTableType", "dev/simulated_team/simulated/index/SimArmInteractions", "NavTableType", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineInteractionPoint", "dev/simulated_team/simulated/index/SimArmInteractions", "PortableEngineInteractionPoint", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimArmInteractions$NavTablePoint", "dev/simulated_team/simulated/index/SimArmInteractions", "NavTablePoint", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimArmInteractions;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "register", "(Ljava/lang/String;Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;)V", "<T:Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;>(Ljava/lang/String;TT;)V", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("simulated:");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/RegistryBridge", "arm", "(Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;Ljava/lang/String;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("type", "Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;", "TT;", label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "insertTransactional", "(Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;Lnet/minecraft/class_1799;Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)Lnet/minecraft/class_1799;", null, null);
methodVisitor.visitParameter("inventory", 0);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer", "insertSlot", "(Lnet/minecraft/class_1799;IZ)Lnet/minecraft/class_1799;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(87, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7947", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7947", "()I", false);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFLE, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(89, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_46651", "(I)Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(90, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInvokeDynamicInsn("run", "(Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;Lnet/minecraft/class_1799;)Ljava/lang/Runnable;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimArmInteractions", "lambda$insertTransactional$0", "(Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;Lnet/minecraft/class_1799;)V", false), Type.getType("()V")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/CommitBridge", "onSuccess", "(Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;Ljava/lang/Runnable;)Ljava/lang/Runnable;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(94, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_1799", Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("toInsert", "Lnet/minecraft/class_1799;", null, label5, label3, 5);
methodVisitor.visitLocalVariable("inventory", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("ctx", "Lnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("remainder", "Lnet/minecraft/class_1799;", null, label1, label6, 3);
methodVisitor.visitLocalVariable("inserted", "I", null, label2, label6, 4);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$insertTransactional$0", "(Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;Lnet/minecraft/class_1799;)V", null, null);
methodVisitor.visitParameter("inventory", 0);
methodVisitor.visitParameter("toInsert", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/multiloader/inventory/AbstractContainer", "insertSlot", "(Lnet/minecraft/class_1799;IZ)Lnet/minecraft/class_1799;", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("inventory", "Ldev/simulated_team/simulated/multiloader/inventory/AbstractContainer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("toInsert", "Lnet/minecraft/class_1799;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitLdcInsn("portable_engine");
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("portable_engine");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimArmInteractions$PortableEngineType", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimArmInteractions", "register", "(Ljava/lang/String;Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(25, label1);
methodVisitor.visitLdcInsn("navigation_table");
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimArmInteractions$NavTableType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("navigation_table");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimArmInteractions$NavTableType", "<init>", "(Lnet/minecraft/class_2960;)V", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimArmInteractions", "register", "(Ljava/lang/String;Lcom/simibubi/create/content/kinetics/mechanicalArm/ArmInteractionPointType;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(26, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
