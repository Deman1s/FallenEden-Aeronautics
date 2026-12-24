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
public class AirPressureScenes$GyroBearingDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing", null, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PropellerBearing", new String[] { "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$HoveringPressureItem" });

classWriter.visitSource("AirPressureScenes.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PropellerBearing", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "PropellerBearing", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "WorldInstructions", ACC_PUBLIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate", "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction", "SetRotationRate", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "GyroBearing", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$HoveringPressureItem", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "HoveringPressureItem", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(188, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PropellerBearing", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSceneId", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(191, label0);
methodVisitor.visitLdcInsn("gyro_pressure");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getSceneTitle", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(196, label0);
methodVisitor.visitLdcInsn("Effect of Air Pressure on Gyroscopic Propeller Bearings");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getItemName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(201, label0);
methodVisitor.visitLdcInsn("Gyroscopic Propeller Bearings");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "increasePower", "(Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("util", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(206, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "world", "()Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SceneBuildingUtil", "select", "()Lnet/createmod/ponder/api/scene/SelectionUtil;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/scene/SelectionUtil", "everywhere", "()Lnet/createmod/ponder/api/scene/Selection;", true);
methodVisitor.visitLdcInsn(Float.valueOf("1.5"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder$WorldInstructions", "multiplyKineticSpeed", "(Lnet/createmod/ponder/api/scene/Selection;F)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(207, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing", "propellerRotate", "Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;");
methodVisitor.visitLdcInsn(Float.valueOf("48.0"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/ponder/instructions/ChangePropellerRotateInstruction$SetRotationRate", "<init>", "(Ldev/eriksonn/aeronautics/content/ponder/instructions/PropellerRotateInstruction;F)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/ponder/CreateSceneBuilder", "addInstruction", "(Lnet/createmod/ponder/foundation/instruction/PonderInstruction;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(208, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$GyroBearing;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("scene", "Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("util", "Lnet/createmod/ponder/api/scene/SceneBuildingUtil;", null, label0, label3, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
