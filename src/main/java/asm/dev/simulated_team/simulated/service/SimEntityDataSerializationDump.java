package asm.dev.simulated_team.simulated.service;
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
public class SimEntityDataSerializationDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/service/SimEntityDataSerialization", null, "java/lang/Object", null);

classWriter.visitSource("SimEntityDataSerialization.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "INSTANCE", "Ldev/simulated_team/simulated/service/SimEntityDataSerialization;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "registerDataSerializer", "(Ljava/lang/String;Lnet/minecraft/class_2941;)V", "<A:Ljava/lang/Object;T::Lnet/minecraft/class_2941<TA;>;>(Ljava/lang/String;TT;)V", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(6, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/service/SimEntityDataSerialization;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/service/ServiceUtil", "load", "(Ljava/lang/Class;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/service/SimEntityDataSerialization");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/service/SimEntityDataSerialization", "INSTANCE", "Ldev/simulated_team/simulated/service/SimEntityDataSerialization;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
