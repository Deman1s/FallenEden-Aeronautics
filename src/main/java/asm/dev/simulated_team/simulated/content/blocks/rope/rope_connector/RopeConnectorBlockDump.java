package asm.dev.simulated_team.simulated.content.blocks.rope.rope_connector;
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
public class RopeConnectorBlockDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "Ldev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock;Lcom/simibubi/create/foundation/block/IBE<Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlockEntity;>;Ldev/simulated_team/simulated/content/blocks/rope/RopeHolderBlock<Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlockEntity;>;Ldev/ryanhcode/sable/api/block/BlockSubLevelAssemblyListener;Ldev/ryanhcode/sable/api/block/BlockSubLevelCollisionShape;", "dev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock", new String[] { "com/simibubi/create/foundation/block/IBE", "dev/simulated_team/simulated/content/blocks/rope/RopeHolderBlock", "dev/ryanhcode/sable/api/block/BlockSubLevelAssemblyListener", "dev/ryanhcode/sable/api/block/BlockSubLevelCollisionShape" });

classWriter.visitSource("RopeConnectorBlock.java", null);

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimTags$Items", "dev/simulated_team/simulated/index/SimTags", "Items", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/api/contraption/BlockMovementChecks$CheckResult", "com/simibubi/create/api/contraption/BlockMovementChecks", "CheckResult", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/simibubi/create/api/contraption/BlockMovementChecks$AttachedCheck", "com/simibubi/create/api/contraption/BlockMovementChecks", "AttachedCheck", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CODEC", "Lcom/mojang/serialization/MapCodec;", "Lcom/mojang/serialization/MapCodec<Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SHAPE", "Ldev/simulated_team/simulated/util/DirectionalAxisShaper;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "PHYSICS_COLLIDER", "Ldev/simulated_team/simulated/util/DirectionalAxisShaper;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("properties", "Lnet/minecraft/class_4970$class_2251;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_53969", "()Lcom/mojang/serialization/MapCodec;", "()Lcom/mojang/serialization/MapCodec<+Lnet/minecraft/class_2318;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "CODEC", "Lcom/mojang/serialization/MapCodec;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSubLevelCollisionShape", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2680;)Lnet/minecraft/class_265;", null, null);
methodVisitor.visitParameter("blockGetter", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(53, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "PHYSICS_COLLIDER", "Ldev/simulated_team/simulated/util/DirectionalAxisShaper;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "AXIS_ALONG_FIRST_COORDINATE", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/DirectionalAxisShaper", "get", "(Lnet/minecraft/class_2350;Z)Lnet/minecraft/class_265;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("blockGetter", "Lnet/minecraft/class_1922;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9536", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("pLevel", 0);
methodVisitor.visitParameter("pPos", 0);
methodVisitor.visitParameter("pNewState", 0);
methodVisitor.visitParameter("pIsMoving", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/block/IBE", "onRemove", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("pLevel", "Lnet/minecraft/class_1937;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("pPos", "Lnet/minecraft/class_2338;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("pNewState", "Lnet/minecraft/class_2680;", null, label0, label2, 4);
methodVisitor.visitLocalVariable("pIsMoving", "Z", null, label0, label2, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlockEntity;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityType", "()Lnet/minecraft/class_2591;", "()Lnet/minecraft/class_2591<+Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(65, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockEntityTypes", "ROPE_CONNECTOR", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getFacingForPlacement", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2350;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(70, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8038", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "getAxisAlignmentForPlacement", "(Lnet/minecraft/class_1750;)Z", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8042", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11048", "Lnet/minecraft/class_2350$class_2351;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9530", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_3726;)Lnet/minecraft/class_265;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("worldIn", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "SHAPE", "Ldev/simulated_team/simulated/util/DirectionalAxisShaper;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2350");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "AXIS_ALONG_FIRST_COORDINATE", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/util/DirectionalAxisShaper", "get", "(Lnet/minecraft/class_2350;Z)Lnet/minecraft/class_265;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("worldIn", "Lnet/minecraft/class_1922;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_3726;", null, label0, label1, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", null, null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("hand", 0);
methodVisitor.visitParameter("hitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8608", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Items", "DESTROYS_ROPE", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31573", "(Lnet/minecraft/class_6862;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(86, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3222");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/rope/RopeHolderBlock", "shearRope", "(Ldev/simulated_team/simulated/content/blocks/rope/RopeHolderBlock;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_3222;)Lnet/minecraft/class_9062;", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(87, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/util/AbstractDirectionalAxisBlock", "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(85, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_9062"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label4, 5);
methodVisitor.visitLocalVariable("hand", "Lnet/minecraft/class_1268;", null, label0, label4, 6);
methodVisitor.visitLocalVariable("hitResult", "Lnet/minecraft/class_3965;", null, label0, label4, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(93, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8320", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(94, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitJumpInsn(IF_ACMPNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(95, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/api/contraption/BlockMovementChecks$CheckResult", "SUCCESS", "Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(97, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2680"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "field_10927", "Lnet/minecraft/class_2753;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IF_ACMPNE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(98, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/api/contraption/BlockMovementChecks$CheckResult", "SUCCESS", "Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(99, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/simibubi/create/api/contraption/BlockMovementChecks$CheckResult", "PASS", "Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;");
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(97, label6);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/simibubi/create/api/contraption/BlockMovementChecks$CheckResult"});
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label7, 2);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label7, 3);
methodVisitor.visitLocalVariable("relativeState", "Lnet/minecraft/class_2680;", null, label1, label7, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false), Type.getType("(Lnet/minecraft/class_4970$class_2251;)Ldev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "method_54094", "(Ljava/util/function/Function;)Lcom/mojang/serialization/MapCodec;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "CODEC", "Lcom/mojang/serialization/MapCodec;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockShapes", "ROPE_CONNECTOR", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/DirectionalAxisShaper", "make", "(Lnet/minecraft/class_265;)Ldev/simulated_team/simulated/util/DirectionalAxisShaper;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "SHAPE", "Ldev/simulated_team/simulated/util/DirectionalAxisShaper;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimBlockShapes", "ROPE_CONNECTOR_COLLIDER", "Lnet/minecraft/class_265;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/util/DirectionalAxisShaper", "make", "(Lnet/minecraft/class_265;)Ldev/simulated_team/simulated/util/DirectionalAxisShaper;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "PHYSICS_COLLIDER", "Ldev/simulated_team/simulated/util/DirectionalAxisShaper;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(91, label3);
methodVisitor.visitInvokeDynamicInsn("isBlockAttachedTowards", "()Lcom/simibubi/create/api/contraption/BlockMovementChecks$AttachedCheck;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/blocks/rope/rope_connector/RopeConnectorBlock", "lambda$static$0", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;", false), Type.getType("(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lcom/simibubi/create/api/contraption/BlockMovementChecks$CheckResult;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/api/contraption/BlockMovementChecks", "registerAttachedCheck", "(Lcom/simibubi/create/api/contraption/BlockMovementChecks$AttachedCheck;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(103, label4);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
