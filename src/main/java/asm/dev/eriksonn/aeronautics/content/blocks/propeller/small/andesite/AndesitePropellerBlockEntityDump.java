package asm.dev.eriksonn.aeronautics.content.blocks.propeller.small.andesite;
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
public class AndesitePropellerBlockEntityDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity", null, "dev/eriksonn/aeronautics/content/blocks/propeller/small/BasePropellerBlockEntity", null);

classWriter.visitSource("AndesitePropellerBlockEntity.java", null);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", "(Lnet/minecraft/class_2591<*>;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", null);
methodVisitor.visitParameter("typeIn", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/BasePropellerBlockEntity", "<init>", "(Lnet/minecraft/class_2591;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("typeIn", "Lnet/minecraft/class_2591;", "Lnet/minecraft/class_2591<*>;", label0, label2, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getConfigThrust", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/AeroConfig", "server", "()Ldev/eriksonn/aeronautics/config/server/AeroServer;", true);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/config/server/AeroServer", "physics", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "andesitePropellerThrust", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigFloat", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Double");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Double", "doubleValue", "()D", false);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getConfigAirflow", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(21, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/config/AeroConfig", "server", "()Ldev/eriksonn/aeronautics/config/server/AeroServer;", true);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/config/server/AeroServer", "physics", "Ldev/eriksonn/aeronautics/config/server/AeroPhysics;");
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/config/server/AeroPhysics", "andesitePropellerAirflow", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigFloat", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Double");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Double", "doubleValue", "()D", false);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRadius", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getOffset", "()F", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitLdcInsn(Float.valueOf("0.1875"));
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
