package asm.dev.eriksonn.aeronautics.registry;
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
public class AeroRegistrateDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/registry/AeroRegistrate", null, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", null);

classWriter.visitSource("AeroRegistrate.java", null);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroRegistries$Keys", "dev/eriksonn/aeronautics/index/AeroRegistries", "Keys", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2960;Ljava/lang/String;)V", null, null);
methodVisitor.visitParameter("initialSection", 0);
methodVisitor.visitParameter("modId", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/registrate/SimulatedRegistrate", "<init>", "(Lnet/minecraft/class_2960;Ljava/lang/String;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/registry/AeroRegistrate;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("initialSection", "Lnet/minecraft/class_2960;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("modId", "Ljava/lang/String;", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "liftingGasType", "(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/util/entry/RegistryEntry;", "<T::Ldev/eriksonn/aeronautics/content/blocks/hot_air/lifting_gas/LiftingGasType;>(Ljava/lang/String;Lcom/tterrag/registrate/util/nullness/NonNullSupplier<TT;>;)Lcom/tterrag/registrate/util/entry/RegistryEntry<TT;>;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroRegistries$Keys", "LIFTING_GAS_TYPE", "Lnet/minecraft/class_5321;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/registry/AeroRegistrate", "simple", "(Ljava/lang/Object;Ljava/lang/String;Lnet/minecraft/class_5321;Lcom/tterrag/registrate/util/nullness/NonNullSupplier;)Lcom/tterrag/registrate/builders/NoConfigBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/builders/NoConfigBuilder", "register", "()Lcom/tterrag/registrate/util/entry/RegistryEntry;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/registry/AeroRegistrate;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("type", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier;", "Lcom/tterrag/registrate/util/nullness/NonNullSupplier<TT;>;", label0, label1, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
