package asm.dev.eriksonn.aeronautics.index.client;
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
public class AeroClientRegistriesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/client/AeroClientRegistries", null, "java/lang/Object", null);

classWriter.visitSource("AeroClientRegistries.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/index/client/AeroClientRegistries$Keys");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/client/AeroClientRegistries$Keys", "dev/eriksonn/aeronautics/index/client/AeroClientRegistries", "Keys", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CUSTOM_SITUATIONAL_MUSIC", "Lfoundry/veil/platform/registry/RegistrationProvider;", "Lfoundry/veil/platform/registry/RegistrationProvider<Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/client/AeroClientRegistries;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registry", "(Lnet/minecraft/class_5321;)Lfoundry/veil/platform/registry/RegistrationProvider;", "<T:Ljava/lang/Object;>(Lnet/minecraft/class_5321<Lnet/minecraft/class_2378<TT;>;>;)Lfoundry/veil/platform/registry/RegistrationProvider<TT;>;", null);
methodVisitor.visitParameter("registryKey", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("aeronautics");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/platform/registry/RegistrationProvider", "get", "(Lnet/minecraft/class_5321;Ljava/lang/String;)Lfoundry/veil/platform/registry/RegistrationProvider;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("registryKey", "Lnet/minecraft/class_5321;", "Lnet/minecraft/class_5321<Lnet/minecraft/class_2378<TT;>;>;", label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroClientRegistries$Keys", "CUSTOM_SITUATIONAL_MUSIC", "Lnet/minecraft/class_5321;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroClientRegistries", "registry", "(Lnet/minecraft/class_5321;)Lfoundry/veil/platform/registry/RegistrationProvider;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroClientRegistries", "CUSTOM_SITUATIONAL_MUSIC", "Lfoundry/veil/platform/registry/RegistrationProvider;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
