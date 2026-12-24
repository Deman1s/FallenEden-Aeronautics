package asm.dev.eriksonn.aeronautics.config;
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
public class AeroConfigDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/eriksonn/aeronautics/config/AeroConfig", null, "java/lang/Object", null);

classWriter.visitSource("AeroConfig.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/eriksonn/aeronautics/config/AeroConfig;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "server", "()Ldev/eriksonn/aeronautics/config/server/AeroServer;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/AeroConfig", "INSTANCE", "Ldev/eriksonn/aeronautics/config/AeroConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/config/AeroConfig", "getServerConfig", "()Ldev/eriksonn/aeronautics/config/server/AeroServer;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "client", "()Ldev/eriksonn/aeronautics/config/client/AeroClient;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/AeroConfig", "INSTANCE", "Ldev/eriksonn/aeronautics/config/AeroConfig;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/config/AeroConfig", "getClientConfig", "()Ldev/eriksonn/aeronautics/config/client/AeroClient;", true);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getServerConfig", "()Ldev/eriksonn/aeronautics/config/server/AeroServer;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "getClientConfig", "()Ldev/eriksonn/aeronautics/config/client/AeroClient;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/eriksonn/aeronautics/config/AeroConfig;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/service/ServiceUtil", "load", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/config/AeroConfig");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/config/AeroConfig", "INSTANCE", "Ldev/eriksonn/aeronautics/config/AeroConfig;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
