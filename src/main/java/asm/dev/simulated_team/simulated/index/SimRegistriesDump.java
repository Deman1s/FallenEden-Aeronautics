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
public class SimRegistriesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimRegistries", null, "java/lang/Object", null);

classWriter.visitSource("SimRegistries.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/SimRegistries$Keys");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimRegistries$Keys", "dev/simulated_team/simulated/index/SimRegistries", "Keys", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry", "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "Entry", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAVIGATION_TARGET", "Lnet/minecraft/class_2378;", "Lnet/minecraft/class_2378<Ldev/simulated_team/simulated/content/blocks/nav_table/navigation_target/NavigationTarget;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PROPERTY_TOOLTIP", "Lnet/minecraft/class_2378;", "Lnet/minecraft/class_2378<Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Entry;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimRegistries;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registry", "(Lnet/minecraft/class_5321;)Lnet/minecraft/class_2378;", "<T:Ljava/lang/Object;>(Lnet/minecraft/class_5321<Lnet/minecraft/class_2378<TT;>;>;)Lnet/minecraft/class_2378<TT;>;", null);
methodVisitor.visitParameter("registryKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("simulated");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/platform/registry/RegistrationProvider", "get", "(Lnet/minecraft/class_5321;Ljava/lang/String;)Lfoundry/veil/platform/registry/RegistrationProvider;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistrationProvider", "asVanillaRegistry", "()Lnet/minecraft/class_2378;", true);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("registryKey", "Lnet/minecraft/class_5321;", "Lnet/minecraft/class_5321<Lnet/minecraft/class_2378<TT;>;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("provider", "Lfoundry/veil/platform/registry/RegistrationProvider;", "Lfoundry/veil/platform/registry/RegistrationProvider<TT;>;", label1, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRegistries$Keys", "NAVIGATION_TARGET", "Lnet/minecraft/class_5321;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRegistries", "registry", "(Lnet/minecraft/class_5321;)Lnet/minecraft/class_2378;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRegistries", "NAVIGATION_TARGET", "Lnet/minecraft/class_2378;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRegistries$Keys", "PROPERTY_TOOLTIP", "Lnet/minecraft/class_5321;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRegistries", "registry", "(Lnet/minecraft/class_5321;)Lnet/minecraft/class_2378;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRegistries", "PROPERTY_TOOLTIP", "Lnet/minecraft/class_2378;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
