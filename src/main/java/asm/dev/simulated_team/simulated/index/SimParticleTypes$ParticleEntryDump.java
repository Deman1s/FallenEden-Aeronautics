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
public class SimParticleTypes$ParticleEntryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "<D::Lnet/minecraft/class_2394;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("SimParticleTypes.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimParticleTypes");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "dev/simulated_team/simulated/index/SimParticleTypes", "ParticleEntry", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "typeFactory", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<+Lcom/simibubi/create/foundation/particle/ICustomParticleData<TD;>;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "object", "Lnet/minecraft/class_2396;", "Lnet/minecraft/class_2396<TD;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/function/Supplier;)V", "(Ljava/util/function/Supplier<+Lcom/simibubi/create/foundation/particle/ICustomParticleData<TD;>;>;)V", null);
methodVisitor.visitParameter("typeFactory", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "typeFactory", "Ljava/util/function/Supplier;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "typeFactory", "Ljava/util/function/Supplier;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/foundation/particle/ICustomParticleData");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/simibubi/create/foundation/particle/ICustomParticleData", "createType", "()Lnet/minecraft/class_2396;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "object", "Lnet/minecraft/class_2396;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(43, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry;", "Ldev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry<TD;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("typeFactory", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<+Lcom/simibubi/create/foundation/particle/ICustomParticleData<TD;>;>;", label0, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getTypeFactory", "()Ljava/util/function/Supplier;", "()Ljava/util/function/Supplier<+Lcom/simibubi/create/foundation/particle/ICustomParticleData<TD;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "typeFactory", "Ljava/util/function/Supplier;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry;", "Ldev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry<TD;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getObject", "()Lnet/minecraft/class_2396;", "()Lnet/minecraft/class_2396<TD;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry", "object", "Lnet/minecraft/class_2396;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry;", "Ldev/simulated_team/simulated/index/SimParticleTypes$ParticleEntry<TD;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
