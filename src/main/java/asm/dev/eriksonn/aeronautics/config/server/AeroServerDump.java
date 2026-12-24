package asm.dev.eriksonn.aeronautics.config.server;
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
public class AeroServerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/config/server/AeroServer", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("AeroServer.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/config/server/AeroServer$Comments");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/config/server/AeroServer$Comments", "dev/eriksonn/aeronautics/config/server/AeroServer", "Comments", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "physics", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "blocks", "Ldev/eriksonn/aeronautics/config/server/AeroBlockConfigs;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "kinetics", "Ldev/eriksonn/aeronautics/config/server/AeroKinetics;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(5, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/config/ConfigBase", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(6, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "<init>", "()V", false), Type.getType("()Ldev/eriksonn/aeronautics/config/server/AeroPhysics;")});
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroServer$Comments", "physics", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroServer", "nested", "(ILjava/util/function/Supplier;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/config/server/AeroPhysics");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroServer", "physics", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(7, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/config/server/AeroBlockConfigs", "<init>", "()V", false), Type.getType("()Ldev/eriksonn/aeronautics/config/server/AeroBlockConfigs;")});
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroServer$Comments", "blockConfig", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroServer", "nested", "(ILjava/util/function/Supplier;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/config/server/AeroBlockConfigs");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroServer", "blocks", "Ldev/eriksonn/aeronautics/config/server/AeroBlockConfigs;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(8, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/config/server/AeroKinetics", "<init>", "()V", false), Type.getType("()Ldev/eriksonn/aeronautics/config/server/AeroKinetics;")});
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/config/server/AeroServer$Comments", "kinetics", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/config/server/AeroServer", "nested", "(ILjava/util/function/Supplier;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/config/server/AeroKinetics");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/config/server/AeroServer", "kinetics", "Ldev/eriksonn/aeronautics/config/server/AeroKinetics;");
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/config/server/AeroServer;", null, label0, label4, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitLdcInsn("server");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/config/server/AeroServer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
