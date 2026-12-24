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
public class SimPartialModelsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimPartialModels", null, "java/lang/Object", null);

classWriter.visitSource("SimPartialModels.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimPartialModels$EngineParts");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimPartialModels$EngineParts", "dev/simulated_team/simulated/index/SimPartialModels", "EngineParts", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "QUARTER_SHAFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SWIVEL_BEARING_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "MODULATING_RECEIVER_PLATE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE_WINCH_SHAFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE_WINCH_ROPE_COIL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE_CONNECTOR_KNOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ASSEMBLER_LEVER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "REDSTONE_INDUCTOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "REDSTONE_ACCUMULATOR_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ALTITUDE_SENSOR_RADIAL_HAND", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ALTITUDE_SENSOR_LINEAR_HAND", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ALTITUDE_SENSOR_RADIAL_CASE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ALTITUDE_SENSOR_LINEAR_CASE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ALTITUDE_SENSOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ANALOG_TRANSMISSION_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "STEERING_WHEEL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SHAFT_SIXTEENTH", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AUGER_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AUGER_REDSTONE_ON", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AUGER_REDSTONE_OFF", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THROTTLE_LEVER_BUTTON", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THROTTLE_LEVER_HANDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "THROTTLE_LEVER_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "VELOCITY_SENSOR_FAN", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "VELOCITY_SENSOR_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAV_TABLE_POINTER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAV_TABLE_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GIMBAL_SENSOR_GIMBAL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GIMBAL_SENSOR_COMPASS", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GIMBAL_SENSOR_NEEDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GIMBAL_SENSOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONTRAPTION_DIAGRAM_1x1", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONTRAPTION_DIAGRAM_2x2", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "CONTRAPTION_DIAGRAM_3x3", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SPRING_MIDDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TORSION_SPRING", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ROPE_KNOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER_KEY", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER_KEY_SPACEBAR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LASER_POINTER_LENS_OFF", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LASER_POINTER_LENS_ON", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_CORE_GLOW", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_CORE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_RING", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_SIGMA", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_INNER_CUBE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PHYSICS_STAFF_OUTER_CUBE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_MAIN_PISTON_BOTTOM", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_MAIN_PISTON_TOP", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_SIDE_PISTON_BOTTOM", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_SIDE_PISTON_TOP", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_FOOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ABSORBER_HAT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ABSORBER_PIVOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ABSORBER_ARM", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ABSORBER_SPONGE_DRY", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ABSORBER_SPONGE_WET", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIRECTIONAL_GEARSHIFT_CENTER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DIRECTIONAL_GEARSHIFT_BARREL_SHAFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LAUNCHED_PLUNGER_SPOOL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LAUNCHED_PLUNGER_JOINT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LAUNCHED_PLUNGER_BODY", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENGINE_PARTS", "Ldev/simulated_team/simulated/index/SimPartialModels$EngineParts;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENGINE_PARTS_HEATED", "Ldev/simulated_team/simulated/index/SimPartialModels$EngineParts;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ENGINE_PARTS_SUPERHEATED", "Ldev/simulated_team/simulated/index/SimPartialModels$EngineParts;", null, null);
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
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimPartialModels;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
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
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"entity/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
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
methodVisitor.visitLineNumber(83, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"item/\u0001"});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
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
methodVisitor.visitLineNumber(87, label0);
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
methodVisitor.visitLdcInsn("quarter_shaft");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "QUARTER_SHAFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(8, label1);
methodVisitor.visitLdcInsn("swivel_bearing/ironcog");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "SWIVEL_BEARING_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(9, label2);
methodVisitor.visitLdcInsn("modulating_linked_receiver/gold_plate");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "MODULATING_RECEIVER_PLATE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(10, label3);
methodVisitor.visitLdcInsn("rope_winch/shaft");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ROPE_WINCH_SHAFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(11, label4);
methodVisitor.visitLdcInsn("rope_winch/rope_coil");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ROPE_WINCH_ROPE_COIL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(12, label5);
methodVisitor.visitLdcInsn("rope_connector/knot");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ROPE_CONNECTOR_KNOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(13, label6);
methodVisitor.visitLdcInsn("physics_assembler/lever");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ASSEMBLER_LEVER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(14, label7);
methodVisitor.visitLdcInsn("redstone_inductor/redstone_indicator");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "REDSTONE_INDUCTOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(15, label8);
methodVisitor.visitLdcInsn("redstone_accumulator/diode");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "REDSTONE_ACCUMULATOR_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(16, label9);
methodVisitor.visitLdcInsn("altitude_sensor/radial_hand");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ALTITUDE_SENSOR_RADIAL_HAND", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(17, label10);
methodVisitor.visitLdcInsn("altitude_sensor/linear_hand");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ALTITUDE_SENSOR_LINEAR_HAND", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(18, label11);
methodVisitor.visitLdcInsn("altitude_sensor/radial_case");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ALTITUDE_SENSOR_RADIAL_CASE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(19, label12);
methodVisitor.visitLdcInsn("altitude_sensor/linear_case");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ALTITUDE_SENSOR_LINEAR_CASE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(20, label13);
methodVisitor.visitLdcInsn("altitude_sensor/indicator");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ALTITUDE_SENSOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(21, label14);
methodVisitor.visitLdcInsn("analog_transmission/gear");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ANALOG_TRANSMISSION_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(22, label15);
methodVisitor.visitLdcInsn("steering_wheel/wheel");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "STEERING_WHEEL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(23, label16);
methodVisitor.visitLdcInsn("pedal_shaft/shaft_sixteenth");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "SHAFT_SIXTEENTH", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(24, label17);
methodVisitor.visitLdcInsn("auger_shaft/cog");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "AUGER_COG", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(25, label18);
methodVisitor.visitLdcInsn("auger_shaft/redstone_top_on");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "AUGER_REDSTONE_ON", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(26, label19);
methodVisitor.visitLdcInsn("auger_shaft/redstone_top_off");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "AUGER_REDSTONE_OFF", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(27, label20);
methodVisitor.visitLdcInsn("throttle_lever/button");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "THROTTLE_LEVER_BUTTON", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(28, label21);
methodVisitor.visitLdcInsn("throttle_lever/handle");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "THROTTLE_LEVER_HANDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(29, label22);
methodVisitor.visitLdcInsn("throttle_lever/diode");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "THROTTLE_LEVER_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(30, label23);
methodVisitor.visitLdcInsn("velocity_sensor/fan");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "VELOCITY_SENSOR_FAN", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(31, label24);
methodVisitor.visitLdcInsn("velocity_sensor/diode");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "VELOCITY_SENSOR_DIODE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(32, label25);
methodVisitor.visitLdcInsn("navigation_table/nav_table_pointer");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "NAV_TABLE_POINTER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(33, label26);
methodVisitor.visitLdcInsn("navigation_table/redstone_indicator");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "NAV_TABLE_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(34, label27);
methodVisitor.visitLdcInsn("gimbal_sensor/gimbal");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "GIMBAL_SENSOR_GIMBAL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(35, label28);
methodVisitor.visitLdcInsn("gimbal_sensor/compass");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "GIMBAL_SENSOR_COMPASS", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(36, label29);
methodVisitor.visitLdcInsn("gimbal_sensor/needle");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "GIMBAL_SENSOR_NEEDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(37, label30);
methodVisitor.visitLdcInsn("gimbal_sensor/redstone_indicator");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "GIMBAL_SENSOR_INDICATOR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(38, label31);
methodVisitor.visitLdcInsn("contraption_diagram_small");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "entity", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "CONTRAPTION_DIAGRAM_1x1", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(39, label32);
methodVisitor.visitLdcInsn("contraption_diagram_medium");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "entity", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "CONTRAPTION_DIAGRAM_2x2", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(40, label33);
methodVisitor.visitLdcInsn("contraption_diagram_large");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "entity", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "CONTRAPTION_DIAGRAM_3x3", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(41, label34);
methodVisitor.visitLdcInsn("spring/middle");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "SPRING_MIDDLE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(42, label35);
methodVisitor.visitLdcInsn("torsion_spring/spring");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "TORSION_SPRING", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(43, label36);
methodVisitor.visitLdcInsn("rope/rope");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ROPE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(44, label37);
methodVisitor.visitLdcInsn("rope/knot");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ROPE_KNOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(45, label38);
methodVisitor.visitLdcInsn("linked_typewriter/key");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LINKED_TYPEWRITER_KEY", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(46, label39);
methodVisitor.visitLdcInsn("linked_typewriter/key_spacebar");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LINKED_TYPEWRITER_KEY_SPACEBAR", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(47, label40);
methodVisitor.visitLdcInsn("laser_pointer/lens_off");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LASER_POINTER_LENS_OFF", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(48, label41);
methodVisitor.visitLdcInsn("laser_pointer/lens_on");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LASER_POINTER_LENS_ON", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(49, label42);
methodVisitor.visitLdcInsn("creative_physics_staff/core_glow");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "PHYSICS_STAFF_CORE_GLOW", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(50, label43);
methodVisitor.visitLdcInsn("creative_physics_staff/core");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "PHYSICS_STAFF_CORE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(51, label44);
methodVisitor.visitLdcInsn("creative_physics_staff/ring");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "PHYSICS_STAFF_RING", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label45 = new Label();
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(52, label45);
methodVisitor.visitLdcInsn("creative_physics_staff/sigma");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "PHYSICS_STAFF_SIGMA", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLineNumber(53, label46);
methodVisitor.visitLdcInsn("creative_physics_staff/inner_cube");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "PHYSICS_STAFF_INNER_CUBE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label47 = new Label();
methodVisitor.visitLabel(label47);
methodVisitor.visitLineNumber(54, label47);
methodVisitor.visitLdcInsn("creative_physics_staff/outer_cube");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "PHYSICS_STAFF_OUTER_CUBE", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label48 = new Label();
methodVisitor.visitLabel(label48);
methodVisitor.visitLineNumber(55, label48);
methodVisitor.visitLdcInsn("docking_connector/main_piston_1");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DOCKING_CONNECTOR_MAIN_PISTON_BOTTOM", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label49 = new Label();
methodVisitor.visitLabel(label49);
methodVisitor.visitLineNumber(56, label49);
methodVisitor.visitLdcInsn("docking_connector/main_piston_2");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DOCKING_CONNECTOR_MAIN_PISTON_TOP", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label50 = new Label();
methodVisitor.visitLabel(label50);
methodVisitor.visitLineNumber(57, label50);
methodVisitor.visitLdcInsn("docking_connector/side_piston_1");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DOCKING_CONNECTOR_SIDE_PISTON_BOTTOM", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label51 = new Label();
methodVisitor.visitLabel(label51);
methodVisitor.visitLineNumber(58, label51);
methodVisitor.visitLdcInsn("docking_connector/side_piston_2");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DOCKING_CONNECTOR_SIDE_PISTON_TOP", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label52 = new Label();
methodVisitor.visitLabel(label52);
methodVisitor.visitLineNumber(59, label52);
methodVisitor.visitLdcInsn("docking_connector/foot");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DOCKING_CONNECTOR_FOOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label53 = new Label();
methodVisitor.visitLabel(label53);
methodVisitor.visitLineNumber(60, label53);
methodVisitor.visitLdcInsn("absorber/hat");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ABSORBER_HAT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label54 = new Label();
methodVisitor.visitLabel(label54);
methodVisitor.visitLineNumber(61, label54);
methodVisitor.visitLdcInsn("absorber/pivot");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ABSORBER_PIVOT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label55 = new Label();
methodVisitor.visitLabel(label55);
methodVisitor.visitLineNumber(62, label55);
methodVisitor.visitLdcInsn("absorber/arm");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ABSORBER_ARM", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label56 = new Label();
methodVisitor.visitLabel(label56);
methodVisitor.visitLineNumber(63, label56);
methodVisitor.visitLdcInsn("absorber/sponge_dry");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ABSORBER_SPONGE_DRY", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label57 = new Label();
methodVisitor.visitLabel(label57);
methodVisitor.visitLineNumber(64, label57);
methodVisitor.visitLdcInsn("absorber/sponge_wet");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ABSORBER_SPONGE_WET", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label58 = new Label();
methodVisitor.visitLabel(label58);
methodVisitor.visitLineNumber(65, label58);
methodVisitor.visitLdcInsn("directional_gearshift/barrel");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DIRECTIONAL_GEARSHIFT_CENTER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label59 = new Label();
methodVisitor.visitLabel(label59);
methodVisitor.visitLineNumber(66, label59);
methodVisitor.visitLdcInsn("directional_gearshift/barrel_shaft");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "block", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "DIRECTIONAL_GEARSHIFT_BARREL_SHAFT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label60 = new Label();
methodVisitor.visitLabel(label60);
methodVisitor.visitLineNumber(67, label60);
methodVisitor.visitLdcInsn("plunger_launcher/tether_spool");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LAUNCHED_PLUNGER_SPOOL", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label61 = new Label();
methodVisitor.visitLabel(label61);
methodVisitor.visitLineNumber(68, label61);
methodVisitor.visitLdcInsn("plunger_launcher/spool_joint");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LAUNCHED_PLUNGER_JOINT", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label62 = new Label();
methodVisitor.visitLabel(label62);
methodVisitor.visitLineNumber(69, label62);
methodVisitor.visitLdcInsn("plunger_launcher/plunger_tether");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "item", "(Ljava/lang/String;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "LAUNCHED_PLUNGER_BODY", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label63 = new Label();
methodVisitor.visitLabel(label63);
methodVisitor.visitLineNumber(70, label63);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimPartialModels$EngineParts");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimPartialModels$EngineParts", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ENGINE_PARTS", "Ldev/simulated_team/simulated/index/SimPartialModels$EngineParts;");
Label label64 = new Label();
methodVisitor.visitLabel(label64);
methodVisitor.visitLineNumber(71, label64);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimPartialModels$EngineParts");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("heated/");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimPartialModels$EngineParts", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ENGINE_PARTS_HEATED", "Ldev/simulated_team/simulated/index/SimPartialModels$EngineParts;");
Label label65 = new Label();
methodVisitor.visitLabel(label65);
methodVisitor.visitLineNumber(72, label65);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/SimPartialModels$EngineParts");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("superheated/");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/SimPartialModels$EngineParts", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimPartialModels", "ENGINE_PARTS_SUPERHEATED", "Ldev/simulated_team/simulated/index/SimPartialModels$EngineParts;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
