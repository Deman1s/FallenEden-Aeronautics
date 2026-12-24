package asm.dev.ryanhcode.offroad.config;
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
public class OffroadConfigDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/ryanhcode/offroad/config/OffroadConfig", null, "java/lang/Object", null);

classWriter.visitSource("OffroadConfig.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/ryanhcode/offroad/config/OffroadConfig;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "server", "()Ldev/ryanhcode/offroad/config/server/OffroadServer;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/config/OffroadConfig", "INSTANCE", "Ldev/ryanhcode/offroad/config/OffroadConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/config/OffroadConfig", "getServerConfig", "()Ldev/ryanhcode/offroad/config/server/OffroadServer;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "client", "()Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/ryanhcode/offroad/config/OffroadConfig", "INSTANCE", "Ldev/ryanhcode/offroad/config/OffroadConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/offroad/config/OffroadConfig", "getClientConfig", "()Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getServerConfig", "()Ldev/ryanhcode/offroad/config/server/OffroadServer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getClientConfig", "()Ldev/ryanhcode/offroad/config/client/OffroadClientConfig;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/ryanhcode/offroad/config/OffroadConfig;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/service/ServiceUtil", "load", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/offroad/config/OffroadConfig");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/ryanhcode/offroad/config/OffroadConfig", "INSTANCE", "Ldev/ryanhcode/offroad/config/OffroadConfig;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
