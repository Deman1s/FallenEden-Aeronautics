package asm.dev.eriksonn.aeronautics.content.ponder.scenes;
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
public class AirPressureScenes$MinipropDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", null, "java/lang/Object", new String[] { "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem" });

classWriter.visitSource("AirPressureScenes.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes");

classWriter.visitInnerClass("com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "WorldInstructions", ACC_PUBLIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "Miniprop", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "PressureItem", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(0, "particles1", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "particles2", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSceneId", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(221, label0);
methodVisitor.visitLdcInsn("miniprop_pressure");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSceneTitle", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(226, label0);
methodVisitor.visitLdcInsn("Effect of Air Pressure on Propellers");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setup", "(Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(231, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "world", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(232, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SceneBuildingUtil", "select", "()Lnet/createmod/ponder/api/scene/SelectionUtil;", true);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(233, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "position", "(III)Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "showSection", "(Lnet/createmod/ponder/api/scene/Selection;Lnet/minecraft/class_2350;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(234, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "idle", "(I)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(235, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "position", "(III)Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "showSection", "(Lnet/createmod/ponder/api/scene/Selection;Lnet/minecraft/class_2350;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(236, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "position", "(III)Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "showSection", "(Lnet/createmod/ponder/api/scene/Selection;Lnet/minecraft/class_2350;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(237, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "idle", "(I)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(238, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "position", "(III)Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "showSection", "(Lnet/createmod/ponder/api/scene/Selection;Lnet/minecraft/class_2350;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(239, label8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "position", "(III)Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "showSection", "(Lnet/createmod/ponder/api/scene/Selection;Lnet/minecraft/class_2350;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(240, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_2338");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2338", "<init>", "(III)V", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitIntInsn(SIPUSH, 1000);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitLdcInsn(Float.valueOf("4.0"));
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFF)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "particles1", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(241, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_2338");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2338", "<init>", "(III)V", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitIntInsn(SIPUSH, 1000);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitLdcInsn(Float.valueOf("4.0"));
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction", "<init>", "(Lnet/createmod/ponder/api/element/ElementLink;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;IFFF)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "particles2", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(242, label11);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "particles1", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(243, label12);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "particles2", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(244, label13);
methodVisitor.visitInsn(RETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label14, 1);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label14, 2);
methodVisitor.visitLocalVariable("world", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions;", null, label1, label14, 3);
methodVisitor.visitLocalVariable("select", "Lnet/createmod/ponder/api/scene/SelectionUtil;", null, label2, label14, 4);
methodVisitor.visitMaxs(10, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getItemName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(248, label0);
methodVisitor.visitLdcInsn("Propellers");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getForceName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(253, label0);
methodVisitor.visitLdcInsn("Thrust");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPointingPos", "()Lnet/minecraft/class_243;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(258, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_243");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(Double.valueOf("3.5"));
methodVisitor.visitLdcInsn(Double.valueOf("2.5"));
methodVisitor.visitLdcInsn(Double.valueOf("5.5"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_243", "<init>", "(DDD)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSensorPos", "()Lnet/minecraft/class_2338;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(263, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_2338");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2338", "<init>", "(III)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "decreasePower", "(Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(268, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "world", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SceneBuildingUtil", "select", "()Lnet/createmod/ponder/api/scene/SelectionUtil;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "everywhere", "()Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "multiplyKineticSpeed", "(Lnet/createmod/ponder/api/scene/Selection;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(269, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/TickingStoppingInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "particles1", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/TickingStoppingInstruction", "<init>", "(Lnet/createmod/ponder/foundation/instruction/TickingInstruction;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(270, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/TickingStoppingInstruction");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop", "particles2", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerParticleSpawningInstruction;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/TickingStoppingInstruction", "<init>", "(Lnet/createmod/ponder/foundation/instruction/TickingInstruction;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(271, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$Miniprop;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label4, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
