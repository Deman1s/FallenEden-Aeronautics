package asm.dev.simulated_team.simulated.index.ponder;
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
public class SimPonderPluginDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/ponder/SimPonderPlugin", null, "com/simibubi/create/foundation/ponder/CreatePonderPlugin", null);

classWriter.visitSource("SimPonderPlugin.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/ponder/CreatePonderPlugin", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getModId", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerScenes", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;)V", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;)V", null);
methodVisitor.visitParameter("helper", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPonderScenes", "register", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;", label0, label2, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerTags", "(Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;)V", "(Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper<Lnet/minecraft/class_2960;>;)V", null);
methodVisitor.visitParameter("helper", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimPonderTags", "register", "(Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(25, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper<Lnet/minecraft/class_2960;>;", label0, label2, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerSharedText", "(Lnet/createmod/ponder/api/registration/SharedTextRegistrationHelper;)V", null, null);
methodVisitor.visitParameter("helper", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("property_tooltip_always");
methodVisitor.visitLdcInsn("Detailed property information can be previewed in the item tooltip");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("property_tooltip_shift");
methodVisitor.visitLdcInsn("Detailed property information can be previewed in the item tooltip while pressing Shift");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(30, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("property_tooltip_goggles");
methodVisitor.visitLdcInsn("Detailed property information can be previewed in the item tooltip while wearing Goggles");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("property_tooltip_shift_goggles");
methodVisitor.visitLdcInsn("Detailed property information can be previewed in the item tooltip while wearing Goggles and pressing Shift");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(34, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("property_tooltip_never");
methodVisitor.visitLdcInsn("However, you can't preview these properties because you disabled the tooltip...");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(35, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("property_tooltip_how");
methodVisitor.visitLdcInsn("But the config was invalid...");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(36, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("rpm16");
methodVisitor.visitLdcInsn("16 RPM");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/SharedTextRegistrationHelper", "registerSharedText", "(Ljava/lang/String;Ljava/lang/String;)V", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(37, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/SharedTextRegistrationHelper;", null, label0, label8, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onPonderLevelRestore", "(Lnet/createmod/ponder/api/level/PonderLevel;)V", null, null);
methodVisitor.visitParameter("ponderLevel", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("ponderLevel", "Lnet/createmod/ponder/api/level/PonderLevel;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "indexExclusions", "(Lnet/createmod/ponder/api/registration/IndexExclusionHelper;)V", null, null);
methodVisitor.visitParameter("helper", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/ponder/SimPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/IndexExclusionHelper;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
