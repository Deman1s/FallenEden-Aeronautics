package asm.dev.ryanhcode.offroad.content.blocks.wheel_mount;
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
public class WheelMountBlockEntity$SuspensionStrengthValueBehaviourDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$SuspensionStrengthValueBehaviour", null, "com/simibubi/create/foundation/blockEntity/behaviour/scrollValue/ScrollValueBehaviour", null);

classWriter.visitSource("WheelMountBlockEntity.java", null);

classWriter.visitNestHost("dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity");

classWriter.visitInnerClass("dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$SuspensionStrengthValueBehaviour", "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity", "SuspensionStrengthValueBehaviour", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBehaviour$ValueSettings", "com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBehaviour", "ValueSettings", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "MAX_SUSPENSION_STRENGTH", "I", null, Integer.valueOf(180));
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2561;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform;)V", null, null);
methodVisitor.visitParameter("label", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(446, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/scrollValue/ScrollValueBehaviour", "<init>", "(Lnet/minecraft/class_2561;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(447, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitIntInsn(SIPUSH, 180);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$SuspensionStrengthValueBehaviour", "between", "(II)Lcom/simibubi/create/foundation/blockEntity/behaviour/scrollValue/ScrollValueBehaviour;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(448, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$SuspensionStrengthValueBehaviour;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("label", "Lnet/minecraft/class_2561;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("slot", "Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform;", null, label0, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createBoard", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_3965;)Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBoard;", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("hitResult", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(451, label0);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBoard");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$SuspensionStrengthValueBehaviour", "label", "Lnet/minecraft/class_2561;");
methodVisitor.visitIntInsn(SIPUSH, 180);
methodVisitor.visitIntInsn(BIPUSH, 20);
methodVisitor.visitLdcInsn("scroll_option.suspension_strength_label");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(455, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/offroad/data/OffroadLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/google/common/collect/ImmutableList", "of", "(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;", false);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsFormatter");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKEVIRTUAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBehaviour$ValueSettings", "format", "()Lnet/minecraft/class_5250;", false), Type.getType("(Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBehaviour$ValueSettings;)Lnet/minecraft/class_5250;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsFormatter", "<init>", "(Ljava/util/function/Function;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsBoard", "<init>", "(Lnet/minecraft/class_2561;IILjava/util/List;Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueSettingsFormatter;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(451, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/blocks/wheel_mount/WheelMountBlockEntity$SuspensionStrengthValueBehaviour;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("hitResult", "Lnet/minecraft/class_3965;", null, label0, label3, 2);
methodVisitor.visitMaxs(9, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
