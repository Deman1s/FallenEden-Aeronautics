package asm.dev.eriksonn.aeronautics.index;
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
public class AeroPartialModelsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroPartialModels", null, "java/lang/Object", null);

classWriter.visitSource("AeroPartialModels.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_REDSTONE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_BASE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEAM_VENT_JET", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BEARING_PLATE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BEARING_PLATE_METAL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GYRO_BEARING_PISTON_HEAD", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GYRO_BEARING_PISTON_POLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "HOT_AIR_BURNER_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CANNON_BARREL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CANNON_BELLOW", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CANNON_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ANDESITE_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WOODEN_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ANDESITE_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "WOODEN_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SMART_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SMART_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SMART_PROPELLER_HINGE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroPartialModels;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModel", "of", "(Lnet/minecraft/class_2960;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "entity", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"entity/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModel", "of", "(Lnet/minecraft/class_2960;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"item/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/engine_room/flywheel/lib/model/baked/PartialModel", "of", "(Lnet/minecraft/class_2960;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(7, label0);
methodVisitor.visitLdcInsn("steam_vent/redstone");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "STEAM_VENT_REDSTONE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(8, label1);
methodVisitor.visitLdcInsn("steam_vent/steam_base");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "STEAM_VENT_BASE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(9, label2);
methodVisitor.visitLdcInsn("steam_vent/steam_jet");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "STEAM_VENT_JET", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(10, label3);
methodVisitor.visitLdcInsn("propeller_bearing/bearing_plate");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "BEARING_PLATE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(11, label4);
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing/metal_bearing_plate");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "BEARING_PLATE_METAL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(12, label5);
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing/piston_head");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "GYRO_BEARING_PISTON_HEAD", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(13, label6);
methodVisitor.visitLdcInsn("gyroscopic_propeller_bearing/piston_pole");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "GYRO_BEARING_PISTON_POLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(14, label7);
methodVisitor.visitLdcInsn("adjustable_burner/redstone_indicator");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "HOT_AIR_BURNER_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(15, label8);
methodVisitor.visitLdcInsn("mounted_potato_cannon/partials/barrel");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "CANNON_BARREL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(16, label9);
methodVisitor.visitLdcInsn("mounted_potato_cannon/partials/bellow");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "CANNON_BELLOW", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(17, label10);
methodVisitor.visitLdcInsn("mounted_potato_cannon/partials/cog");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "CANNON_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(18, label11);
methodVisitor.visitLdcInsn("andesite_propeller/propeller");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "ANDESITE_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(19, label12);
methodVisitor.visitLdcInsn("wooden_propeller/propeller");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "WOODEN_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(20, label13);
methodVisitor.visitLdcInsn("andesite_propeller/propeller_reversed");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "ANDESITE_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(21, label14);
methodVisitor.visitLdcInsn("wooden_propeller/propeller_reversed");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "WOODEN_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(22, label15);
methodVisitor.visitLdcInsn("smart_propeller/propeller");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "SMART_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(23, label16);
methodVisitor.visitLdcInsn("smart_propeller/propeller_reversed");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "SMART_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(24, label17);
methodVisitor.visitLdcInsn("smart_propeller/hinge");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "SMART_PROPELLER_HINGE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
