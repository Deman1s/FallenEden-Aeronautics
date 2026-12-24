package asm.dev.simulated_team.simulated.util.placement_helpers;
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
public class SimplePlacementHelperDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper", null, "java/lang/Object", new String[] { "net/createmod/catnip/placement/IPlacementHelper" });

classWriter.visitSource("SimplePlacementHelper.java", null);

{
fieldVisitor = classWriter.visitField(0, "itemPredicate", "Ljava/util/function/Predicate;", "Ljava/util/function/Predicate<Lnet/minecraft/class_1799;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "statePredicate", "Ljava/util/function/Predicate;", "Ljava/util/function/Predicate<Lnet/minecraft/class_2680;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/function/Predicate;Ljava/util/function/Predicate;)V", "(Ljava/util/function/Predicate<Lnet/minecraft/class_1799;>;Ljava/util/function/Predicate<Lnet/minecraft/class_2680;>;)V", null);
methodVisitor.visitParameter("itemPredicate", 0);
methodVisitor.visitParameter("statePredicate", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper", "itemPredicate", "Ljava/util/function/Predicate;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(14, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper", "statePredicate", "Ljava/util/function/Predicate;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(15, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("itemPredicate", "Ljava/util/function/Predicate;", "Ljava/util/function/Predicate<Lnet/minecraft/class_1799;>;", label0, label4, 1);
methodVisitor.visitLocalVariable("statePredicate", "Ljava/util/function/Predicate;", "Ljava/util/function/Predicate<Lnet/minecraft/class_2680;>;", label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getItemPredicate", "()Ljava/util/function/Predicate;", "()Ljava/util/function/Predicate<Lnet/minecraft/class_1799;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper", "itemPredicate", "Ljava/util/function/Predicate;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getStatePredicate", "()Ljava/util/function/Predicate;", "()Ljava/util/function/Predicate<Lnet/minecraft/class_2680;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper", "statePredicate", "Ljava/util/function/Predicate;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/util/placement_helpers/SimplePlacementHelper;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
