package asm.dev.simulated_team.simulated.client;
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
public class BlockPropertiesTooltipDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", null, "java/lang/Object", null);

classWriter.visitSource("BlockPropertiesTooltip.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction");

classWriter.visitNestMember("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry");

classWriter.visitNestMember("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition");

classWriter.visitInnerClass("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "Condition", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("dev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction", "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "TooltipFunction", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry", "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "Entry", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/util/Map$Entry", "java/util/Map", "Entry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType", "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "PhysicsBlockPropertyType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimTags$Blocks", "dev/simulated_team/simulated/index/SimTags", "Blocks", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "NONE", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SUPER_LIGHT", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LIGHT", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "HEAVY", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SUPER_HEAVY", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "ABSURDLY_HEAVY", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "BOUNCY", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SLIPPERY", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "STICKY", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "FRAGILE", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "AIRTIGHT", "Lnet/minecraft/class_2561;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "FLOATING", "Lnet/minecraft/class_2561;", null, null);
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
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "shouldShowTooltip", "(Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;Lnet/minecraft/class_1836;Lnet/minecraft/class_1657;)Z", null, null);
methodVisitor.visitParameter("condition", 0);
methodVisitor.visitParameter("iTooltipFlag", 0);
methodVisitor.visitParameter("player", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1755", "Lnet/minecraft/class_437;");
methodVisitor.visitTypeInsn(INSTANCEOF, "net/createmod/ponder/foundation/ui/PonderUI");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(50, label2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "allows", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitIntInsn(SIPUSH, 340);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/AllKeys", "isKeyDown", "(I)Z", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/equipment/goggles/GogglesItem", "isWearingGoggles", "(Lnet/minecraft/class_1657;)Z", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "test", "(ZZ)Z", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("condition", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("iTooltipFlag", "Lnet/minecraft/class_1836;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label5, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", null, null);
methodVisitor.visitParameter("registrate", 0);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("tooltipFunction", 0);
methodVisitor.visitParameter("priority", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "lambda$register$0", "(Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry;", false), Type.getType("()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "propertyTooltip", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(58, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("registrate", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("tooltipFunction", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("priority", "F", null, label0, label2, 3);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "getRegistrate", "()Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", false);
methodVisitor.visitVarInsn(ASTORE, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(62, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(63, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("mass");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "getMassComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", false), Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;")});
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(64, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("friction");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "getFrictionComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", false), Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;")});
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(65, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("restitution");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "getRestitutionComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", false), Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;")});
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(66, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("fragile");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "getFragileComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", false), Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;")});
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(67, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("airtight");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "getAirtightComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", false), Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;")});
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(68, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("floating");
methodVisitor.visitInvokeDynamicInsn("apply", "()Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "getFloatingComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", false), Type.getType("(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;")});
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitIincInsn(1, 1);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "register", "(Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;Ljava/lang/String;Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(69, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("registrate", "Ldev/simulated_team/simulated/registrate/SimulatedRegistrate;", null, label1, label9, 0);
methodVisitor.visitLocalVariable("priority", "I", null, label2, label9, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "appendTooltip", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1836;Lnet/minecraft/class_1657;Ljava/util/List;)V", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_1836;Lnet/minecraft/class_1657;Ljava/util/List<Lnet/minecraft/class_2561;>;)V", null);
methodVisitor.visitParameter("stack", 0);
methodVisitor.visitParameter("iTooltipFlag", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("itemTooltip", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/minecraft/class_1747");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1747");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(73, label2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(74, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1747", "method_7711", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2248", "method_9564", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension");
methodVisitor.visitVarInsn(ASTORE, 6);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(75, label4);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(76, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRegistries", "PROPERTY_TOOLTIP", "Lnet/minecraft/class_2378;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_2378", "method_29722", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "stream", "()Ljava/util/stream/Stream;", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Map$Entry", "comparingByValue", "()Ljava/util/Comparator;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/stream/Stream", "sorted", "(Ljava/util/Comparator;)Ljava/util/stream/Stream;", true);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Ljava/util/List;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "lambda$appendTooltip$1", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Ljava/util/List;Ljava/util/Map$Entry;)V", false), Type.getType("(Ljava/util/Map$Entry;)V")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/stream/Stream", "forEach", "(Ljava/util/function/Consumer;)V", true);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(82, label6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "isEmpty", "()Z", true);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(83, label7);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"net/minecraft/class_1799", "net/minecraft/class_1836", "net/minecraft/class_1657", "java/util/List", "net/minecraft/class_1747", Opcodes.INTEGER, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "java/util/List", "java/util/Iterator"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2561");
methodVisitor.visitVarInsn(ASTORE, 9);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(84, label9);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitLdcInsn(" ");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43470", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(85, label10);
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(88, label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"net/minecraft/class_1799", "net/minecraft/class_1836", "net/minecraft/class_1657", "java/util/List"}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("property", "Lnet/minecraft/class_2561;", null, label9, label10, 9);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label3, label1, 5);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label4, label1, 6);
methodVisitor.visitLocalVariable("toAdd", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label5, label1, 7);
methodVisitor.visitLocalVariable("blockItem", "Lnet/minecraft/class_1747;", null, label2, label1, 4);
methodVisitor.visitLocalVariable("stack", "Lnet/minecraft/class_1799;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("iTooltipFlag", "Lnet/minecraft/class_1836;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label11, 2);
methodVisitor.visitLocalVariable("itemTooltip", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label11, 3);
methodVisitor.visitMaxs(4, 10);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getMassComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("showNumbers", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1747", "method_7711", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/mixin/accessor/BlockBehaviourAccessor");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/mixin/accessor/BlockBehaviourAccessor", "getHasCollision", "()Z", true);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(92, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "MASS", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "sable$getProperty", "(Ldev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Double");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Double", "doubleValue", "()D", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(93, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.DOUBLE});
methodVisitor.visitVarInsn(DSTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(94, label4);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCMPL);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(95, label6);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(99, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPG);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFGT, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(100, label8);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "NONE", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(101, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("0.25"));
methodVisitor.visitInsn(DCMPG);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFGT, label11);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(102, label12);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "SUPER_LIGHT", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(103, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DCMPG);
Label label14 = new Label();
methodVisitor.visitJumpInsn(IFGT, label14);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(104, label15);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "LIGHT", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(105, label14);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("4.0"));
methodVisitor.visitInsn(DCMPG);
Label label17 = new Label();
methodVisitor.visitJumpInsn(IFGE, label17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(106, label18);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "HEAVY", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(107, label17);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("50.0"));
methodVisitor.visitInsn(DCMPG);
Label label20 = new Label();
methodVisitor.visitJumpInsn(IFGE, label20);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(108, label21);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "SUPER_HEAVY", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(110, label20);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "ABSURDLY_HEAVY", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(113, label10);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2561"}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label23 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label23);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(114, label24);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43473", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitLdcInsn("simulated.unit.mass");
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "formatValue", "(Ljava/lang/String;D)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
Label label25 = new Label();
methodVisitor.visitJumpInsn(GOTO, label25);
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(115, label23);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(113, label25);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2561"});
methodVisitor.visitInsn(ARETURN);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label9, label7, 5);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label13, label11, 5);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label16, label14, 5);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label19, label17, 5);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label22, label20, 5);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label26, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1747;", null, label0, label26, 1);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label0, label26, 2);
methodVisitor.visitLocalVariable("mass", "D", null, label4, label26, 3);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label10, label26, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getRestitutionComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("showNumbers", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "RESTITUTION", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "sable$getProperty", "(Ldev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Double");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Double", "doubleValue", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(121, label1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPL);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(122, label3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(124, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(125, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43473", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "BOUNCY", "Lnet/minecraft/class_2561;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitLdcInsn("simulated.unit.restitution");
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(Double.valueOf("100.0"));
methodVisitor.visitInsn(DMUL);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "formatValue", "(Ljava/lang/String;D)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(126, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "BOUNCY", "Lnet/minecraft/class_2561;");
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(124, label6);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2561"});
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1747;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label0, label7, 2);
methodVisitor.visitLocalVariable("restitution", "D", null, label1, label7, 3);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getFrictionComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("showNumbers", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "FRICTION", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "sable$getProperty", "(Ldev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Double");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Double", "doubleValue", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(133, label1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCMPL);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(134, label3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(138, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DCMPG);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFGE, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(139, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "SLIPPERY", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(141, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "STICKY", "Lnet/minecraft/class_2561;");
methodVisitor.visitVarInsn(ASTORE, 5);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(144, label7);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2561"}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(145, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43473", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitLdcInsn("simulated.unit.friction");
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "formatValue", "(Ljava/lang/String;D)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(146, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(144, label10);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2561"});
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label6, label4, 5);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1747;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label0, label11, 2);
methodVisitor.visitLocalVariable("friction", "D", null, label1, label11, 3);
methodVisitor.visitLocalVariable("comp", "Lnet/minecraft/class_2561;", null, label7, label11, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getFragileComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("showNumbers", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(151, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "FRAGILE", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "sable$getProperty", "(Ldev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(152, label1);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "FRAGILE", "Lnet/minecraft/class_2561;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2561"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1747;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label0, label4, 2);
methodVisitor.visitLocalVariable("fragile", "Z", null, label1, label4, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getAirtightComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("showNumbers", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(157, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1747", "method_7711", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2248", "method_9564", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimTags$Blocks", "AIRTIGHT", "Lnet/minecraft/class_6862;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26164", "(Lnet/minecraft/class_6862;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "AIRTIGHT", "Lnet/minecraft/class_2561;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2561"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1747;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getFloatingComponent", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("item", 0);
methodVisitor.visitParameter("showNumbers", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(162, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "FLOATING_MATERIAL", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "sable$getProperty", "(Ldev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2960");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(163, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(164, label3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(166, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2960"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/FloatingBlockMaterialDataHandler", "allMaterials", "Ljava/util/HashMap;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/HashMap", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/floating_block/FloatingBlockMaterial");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(167, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(168, label6);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(170, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/sable/physics/floating_block/FloatingBlockMaterial"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes", "FLOATING_SCALE", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension", "sable$getProperty", "(Ldev/ryanhcode/sable/physics/config/block_properties/PhysicsBlockPropertyTypes$PhysicsBlockPropertyType;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Double");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Double", "doubleValue", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 5);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(171, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/physics/floating_block/FloatingBlockMaterial", "liftStrength", "()D", false);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(DSTORE, 7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(172, label8);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitInsn(DCMPG);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFGT, label9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(173, label10);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(175, label9);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.DOUBLE, Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label11);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(176, label12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43473", "()Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "FLOATING", "Lnet/minecraft/class_2561;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitLdcInsn("simulated.unit.floating");
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "formatValue", "(Ljava/lang/String;D)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1063", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
Label label13 = new Label();
methodVisitor.visitJumpInsn(GOTO, label13);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(177, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "FLOATING", "Lnet/minecraft/class_2561;");
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(175, label13);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_2561"});
methodVisitor.visitInsn(ARETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("materialScale", "D", null, label7, label14, 5);
methodVisitor.visitLocalVariable("liftStrength", "D", null, label8, label14, 7);
methodVisitor.visitLocalVariable("material", "Ldev/ryanhcode/sable/physics/floating_block/FloatingBlockMaterial;", null, label4, label14, 4);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1747;", null, label0, label14, 1);
methodVisitor.visitLocalVariable("showNumbers", "Z", null, label0, label14, 2);
methodVisitor.visitLocalVariable("materialID", "Lnet/minecraft/class_2960;", null, label1, label14, 3);
methodVisitor.visitMaxs(4, 9);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "formatValue", "(Ljava/lang/String;D)Lnet/minecraft/class_5250;", null, null);
methodVisitor.visitParameter("key", 0);
methodVisitor.visitParameter("value", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(184, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;");
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/text/DecimalFormat", "format", "(D)Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(185, label1);
methodVisitor.visitLdcInsn(" (");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43470", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43469", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_10852", "(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitLdcInsn(")");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27693", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("key", "Ljava/lang/String;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("value", "D", null, label0, label2, 1);
methodVisitor.visitLocalVariable("valueString", "Ljava/lang/String;", null, label1, label2, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$appendTooltip$1", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Ljava/util/List;Ljava/util/Map$Entry;)V", null, null);
methodVisitor.visitParameter("properties", 0);
methodVisitor.visitParameter("blockItem", 0);
methodVisitor.visitParameter("toAdd", 0);
methodVisitor.visitParameter("f", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getValue", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry", "tooltipFunction", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction", "apply", "(Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;Lnet/minecraft/class_1747;Z)Lnet/minecraft/class_2561;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(78, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(79, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(81, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_2561"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("properties", "Ldev/ryanhcode/sable/mixinterface/block_properties/BlockStateExtension;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("blockItem", "Lnet/minecraft/class_1747;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("toAdd", "Ljava/util/List;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("f", "Ljava/util/Map$Entry;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("component", "Lnet/minecraft/class_2561;", null, label1, label4, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$register$0", "(Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry;", null, null);
methodVisitor.visitParameter("tooltipFunction", 0);
methodVisitor.visitParameter("priority", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry", "<init>", "(Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;F)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("tooltipFunction", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$TooltipFunction;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("priority", "F", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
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
methodVisitor.visitTypeInsn(NEW, "java/text/DecimalFormat");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/text/DecimalFormat", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitLdcInsn("simulated.tooltip.mass.none");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "NONE", "Lnet/minecraft/class_2561;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitLdcInsn("simulated.tooltip.mass.super_light");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "SUPER_LIGHT", "Lnet/minecraft/class_2561;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(37, label3);
methodVisitor.visitLdcInsn("simulated.tooltip.mass.light");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1060", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "LIGHT", "Lnet/minecraft/class_2561;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(38, label4);
methodVisitor.visitLdcInsn("simulated.tooltip.mass.heavy");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1054", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "HEAVY", "Lnet/minecraft/class_2561;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(39, label5);
methodVisitor.visitLdcInsn("simulated.tooltip.mass.super_heavy");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimColors", "NUH_UH_RED", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_54663", "(I)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "SUPER_HEAVY", "Lnet/minecraft/class_2561;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(40, label6);
methodVisitor.visitLdcInsn("simulated.tooltip.mass.absurdly_heavy");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimColors", "NUH_UH_RED", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_54663", "(I)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "ABSURDLY_HEAVY", "Lnet/minecraft/class_2561;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(41, label7);
methodVisitor.visitLdcInsn("simulated.tooltip.bouncy");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1060", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "BOUNCY", "Lnet/minecraft/class_2561;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(42, label8);
methodVisitor.visitLdcInsn("simulated.tooltip.friction.slippery");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "SLIPPERY", "Lnet/minecraft/class_2561;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(43, label9);
methodVisitor.visitLdcInsn("simulated.tooltip.friction.sticky");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1077", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "STICKY", "Lnet/minecraft/class_2561;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(44, label10);
methodVisitor.visitLdcInsn("simulated.tooltip.fragile");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/util/SimColors", "NUH_UH_RED", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_54663", "(I)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "FRAGILE", "Lnet/minecraft/class_2561;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(45, label11);
methodVisitor.visitLdcInsn("simulated.tooltip.airtight");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1068", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "AIRTIGHT", "Lnet/minecraft/class_2561;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(46, label12);
methodVisitor.visitLdcInsn("simulated.tooltip.floating");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2561", "method_43471", "(Ljava/lang/String;)Lnet/minecraft/class_5250;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1077", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_5250", "method_27692", "(Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "FLOATING", "Lnet/minecraft/class_2561;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(189, label13);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/text/DecimalFormat", "setDecimalSeparatorAlwaysShown", "(Z)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(190, label14);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/text/DecimalFormat", "setMaximumFractionDigits", "(I)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(191, label15);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "DECIMAL_FORMAT", "Ljava/text/DecimalFormat;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/text/DecimalFormat", "setMinimumIntegerDigits", "(I)V", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(192, label16);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
}
}
