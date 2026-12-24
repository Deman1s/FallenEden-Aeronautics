package asm.dev.eriksonn.aeronautics.content.ponder;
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
public class AeroPonderPluginDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin", null, "com/simibubi/create/foundation/ponder/CreatePonderPlugin", null);

classWriter.visitSource("AeroPonderPlugin.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/ponder/CreatePonderPlugin", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getModId", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerScenes", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;)V", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper<Lnet/minecraft/class_2960;>;)V", null);
methodVisitor.visitParameter("helper", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroPonderScenes", "register", "(Lnet/createmod/ponder/api/registration/PonderSceneRegistrationHelper;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label2, 0);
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
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/ponder/AeroPonderTags", "register", "(Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper<Lnet/minecraft/class_2960;>;", label0, label2, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registerSharedText", "(Lnet/createmod/ponder/api/registration/SharedTextRegistrationHelper;)V", null, null);
methodVisitor.visitParameter("helper", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/SharedTextRegistrationHelper;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "onPonderLevelRestore", "(Lnet/createmod/ponder/api/level/PonderLevel;)V", null, null);
methodVisitor.visitParameter("ponderLevel", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label1, 0);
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
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/ponder/AeroPonderPlugin;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/IndexExclusionHelper;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
