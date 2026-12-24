package asm.dev.simulated_team.simulated.content.blocks.docking_connector;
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
public class DockingConnectorBlockDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "Lcom/simibubi/create/foundation/block/WrenchableDirectionalBlock;Lcom/simibubi/create/foundation/block/IBE<Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;>;Ldev/ryanhcode/sable/api/block/BlockSubLevelAssemblyListener;", "com/simibubi/create/foundation/block/WrenchableDirectionalBlock", new String[] { "com/simibubi/create/foundation/block/IBE", "dev/ryanhcode/sable/api/block/BlockSubLevelAssemblyListener" });

classWriter.visitSource("DockingConnectorBlock.java", null);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2689$class_2690", "net/minecraft/class_2689", "class_2690", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "POWERED", "Lnet/minecraft/class_2746;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "EXTENDED", "Lnet/minecraft/class_2746;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "UP_OPEN_AABB", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DOWN_OPEN_AABB", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "WEST_OPEN_AABB", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "EAST_OPEN_AABB", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "NORTH_OPEN_AABB", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SOUTH_OPEN_AABB", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "OPEN_SHAPE_BY_DIRECTION", "Ljava/util/Map;", "Ljava/util/Map<Lnet/minecraft/class_2350;Lnet/minecraft/class_265;>;", null);
fieldVisitor.visitEnd();
}
part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
part15(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/WrenchableDirectionalBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(55, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "method_9564", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "EXTENDED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "method_9590", "(Lnet/minecraft/class_2680;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(56, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_4970$class_2251;", null, label0, label3, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", "(Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;)V", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_2769");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "EXTENDED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2689$class_2690", "method_11667", "([Lnet/minecraft/class_2769;)Lnet/minecraft/class_2689$class_2690;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(60, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/WrenchableDirectionalBlock", "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(61, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_2689$class_2690;", "Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;", label0, label3, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_7715", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8036", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(66, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5715", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(67, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(70, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"net/minecraft/class_2350", "net/minecraft/class_1657"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/WrenchableDirectionalBlock", "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8045", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8037", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_49803", "(Lnet/minecraft/class_2338;)Z", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitVarInsn(ALOAD, 2);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(71, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(70, label6);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("nearestLookingDirection", "Lnet/minecraft/class_2350;", null, label1, label7, 2);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label2, label7, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9536", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("newState", 0);
methodVisitor.visitParameter("isMoving", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_27852", "(Lnet/minecraft/class_2248;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(76, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ILOAD, 6);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitJumpInsn(IF_ACMPEQ, label4);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(77, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(78, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8320", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlocks", "PAIRED_DOCKING_CONNECTOR", "Lcom/tterrag/registrate/util/entry/BlockEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2248");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_27852", "(Lnet/minecraft/class_2248;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(79, label7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8650", "(Lnet/minecraft/class_2338;Z)Z", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(83, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 6);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(84, label9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockEntityTypes", "DOCKING_CONNECTOR", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_35230", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2591;)Ljava/util/Optional;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "lambda$onRemove$1", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)V")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(85, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "ifPresent", "(Ljava/util/function/Consumer;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(86, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/WrenchableDirectionalBlock", "method_9536", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(88, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("pairedConnectorPos", "Lnet/minecraft/class_2338;", null, label6, label4, 7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label12, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label12, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label12, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label12, 3);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label0, label12, 4);
methodVisitor.visitLocalVariable("isMoving", "Z", null, label0, label12, 5);
methodVisitor.visitLocalVariable("blockChanged", "Z", null, label3, label12, 6);
methodVisitor.visitMaxs(6, 8);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9612", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2248;Lnet/minecraft/class_2338;Z)V", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("block", 0);
methodVisitor.visitParameter("fromPos", 0);
methodVisitor.visitParameter("isMoving", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8608", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(92, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "updateSignal", "()V", false), Type.getType("(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(93, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ISTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(94, label4);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_49803", "(Lnet/minecraft/class_2338;)Z", false);
methodVisitor.visitJumpInsn(IF_ICMPEQ, label1);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(95, label5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_28493", "(Lnet/minecraft/class_2769;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8652", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)Z", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(98, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("previouslyPowered", "Z", null, label4, label1, 7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("block", "Lnet/minecraft/class_2248;", null, label0, label6, 4);
methodVisitor.visitLocalVariable("fromPos", "Lnet/minecraft/class_2338;", null, label0, label6, 5);
methodVisitor.visitLocalVariable("isMoving", "Z", null, label0, label6, 6);
methodVisitor.visitMaxs(4, 8);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9530", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_3726;)Lnet/minecraft/class_265;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("context", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_1922", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", true);
methodVisitor.visitVarInsn(ASTORE, 6);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "isRetracted", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "getBoundingBox", "(Lnet/minecraft/class_2680;)Lnet/minecraft/class_238;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_259", "method_1078", "(Lnet/minecraft/class_238;)Lnet/minecraft/class_265;", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(104, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_259", "method_1077", "()Lnet/minecraft/class_265;", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(102, label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_265"});
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label2, label1, 5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_3726;", null, label0, label5, 4);
methodVisitor.visitMaxs(2, 7);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_25959", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(109, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_259", "method_1077", "()Lnet/minecraft/class_265;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1922;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitMaxs(1, 4);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(113, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityType", "()Lnet/minecraft/class_2591;", "()Lnet/minecraft/class_2591<+Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(117, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockEntityTypes", "DOCKING_CONNECTOR", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_9592", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;II)Z", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("param", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/block/WrenchableDirectionalBlock", "method_9592", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;II)Z", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(122, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(123, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2586", "method_11004", "(II)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2586"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label5, 3);
methodVisitor.visitLocalVariable("id", "I", null, label0, label5, 4);
methodVisitor.visitLocalVariable("param", "I", null, label0, label5, 5);
methodVisitor.visitLocalVariable("be", "Lnet/minecraft/class_2586;", null, label2, label5, 6);
methodVisitor.visitMaxs(6, 7);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9498", "(Lnet/minecraft/class_2680;)Z", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9572", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)I", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("pLevel", 0);
methodVisitor.visitParameter("pPos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(131, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "getBlockEntity", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(132, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "isExtended", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(133, label3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(135, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "hasOtherConnector", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitIntInsn(BIPUSH, 15);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitLdcInsn(Double.valueOf("14.0"));
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "closestPairDistance", "D");
methodVisitor.visitInsn(DMUL);
methodVisitor.visitLdcInsn(Double.valueOf("4.0"));
methodVisitor.visitInsn(DDIV);
methodVisitor.visitInsn(D2I);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(II)I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "min", "(II)I", false);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("pLevel", "Lnet/minecraft/class_1937;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("pPos", "Lnet/minecraft/class_2338;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label1, label6, 4);
methodVisitor.visitMaxs(7, 5);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "afterMove", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_3218;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_2338;)V", null, null);
methodVisitor.visitParameter("originLevel", 0);
methodVisitor.visitParameter("resultingLevel", 0);
methodVisitor.visitParameter("newState", 0);
methodVisitor.visitParameter("oldPos", 0);
methodVisitor.visitParameter("newPos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(140, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(141, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "hasOtherConnector", "()Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(142, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "otherConnectorPosition", "Lnet/minecraft/class_2338;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "otherConnectorPosition", "Lnet/minecraft/class_2338;");
methodVisitor.visitVarInsn(ALOAD, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(143, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(144, label7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 8);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(145, label8);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "unDock", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(146, label9);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "unDock", "()V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(147, label10);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "unDock", "()V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(148, label11);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "pairTo", "(Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(149, label12);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_8427", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2248;II)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(151, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label2, label1, 6);
methodVisitor.visitLocalVariable("connected", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label5, label1, 7);
methodVisitor.visitLocalVariable("newBe", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label8, label1, 8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock;", null, label0, label13, 0);
methodVisitor.visitLocalVariable("originLevel", "Lnet/minecraft/class_3218;", null, label0, label13, 1);
methodVisitor.visitLocalVariable("resultingLevel", "Lnet/minecraft/class_3218;", null, label0, label13, 2);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label0, label13, 3);
methodVisitor.visitLocalVariable("oldPos", "Lnet/minecraft/class_2338;", null, label0, label13, 4);
methodVisitor.visitLocalVariable("newPos", "Lnet/minecraft/class_2338;", null, label0, label13, 5);
methodVisitor.visitMaxs(5, 10);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$onRemove$1", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("connector", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity", "inventory", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorSoloInventory;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1264", "method_5451", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1263;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("connector", "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlockEntity;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ljava/util/EnumMap;)V", null, null);
methodVisitor.visitParameter("enumMap", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11043", "Lnet/minecraft/class_2350;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "NORTH_OPEN_AABB", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/EnumMap", "put", "(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(45, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11034", "Lnet/minecraft/class_2350;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "EAST_OPEN_AABB", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/EnumMap", "put", "(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11035", "Lnet/minecraft/class_2350;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "SOUTH_OPEN_AABB", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/EnumMap", "put", "(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(47, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11039", "Lnet/minecraft/class_2350;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "WEST_OPEN_AABB", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/EnumMap", "put", "(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(48, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11036", "Lnet/minecraft/class_2350;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "UP_OPEN_AABB", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/EnumMap", "put", "(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(49, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "DOWN_OPEN_AABB", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/EnumMap", "put", "(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(50, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("enumMap", "Ljava/util/EnumMap;", null, label0, label7, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "POWERED", "Lnet/minecraft/class_2746;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12552", "Lnet/minecraft/class_2746;");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "EXTENDED", "Lnet/minecraft/class_2746;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("15.0"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2248", "method_9541", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "UP_OPEN_AABB", "Lnet/minecraft/class_265;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(37, label3);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2248", "method_9541", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "DOWN_OPEN_AABB", "Lnet/minecraft/class_265;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(38, label4);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2248", "method_9541", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "WEST_OPEN_AABB", "Lnet/minecraft/class_265;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(39, label5);
methodVisitor.visitLdcInsn(Double.valueOf("15.0"));
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2248", "method_9541", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "EAST_OPEN_AABB", "Lnet/minecraft/class_265;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(40, label6);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2248", "method_9541", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "NORTH_OPEN_AABB", "Lnet/minecraft/class_265;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(41, label7);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLdcInsn(Double.valueOf("15.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitLdcInsn(Double.valueOf("16.0"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2248", "method_9541", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "SOUTH_OPEN_AABB", "Lnet/minecraft/class_265;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(42, label8);
methodVisitor.visitLdcInsn(Type.getType("Lnet/minecraft/class_2350;"));
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(43, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/google/common/collect/Maps", "newEnumMap", "(Ljava/lang/Class;)Ljava/util/EnumMap;", false);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "lambda$static$0", "(Ljava/util/EnumMap;)V", false), Type.getType("(Ljava/util/EnumMap;)V")});
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(42, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_156", "method_654", "(Ljava/lang/Object;Ljava/util/function/Consumer;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Map");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorBlock", "OPEN_SHAPE_BY_DIRECTION", "Ljava/util/Map;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(12, 0);
methodVisitor.visitEnd();
}
}
}
