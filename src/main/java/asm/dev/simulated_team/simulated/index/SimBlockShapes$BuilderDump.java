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
public class SimBlockShapes$BuilderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", null, "java/lang/Object", null);

classWriter.visitSource("SimBlockShapes.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/SimBlockShapes");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/SimBlockShapes$Builder", "dev/simulated_team/simulated/index/SimBlockShapes", "Builder", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "shape", "Lnet/minecraft/class_265;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_265;)V", null, null);
methodVisitor.visitParameter("shape", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(122, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(123, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(124, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("shape", "Lnet/minecraft/class_265;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "add", "(Lnet/minecraft/class_265;)Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, null);
methodVisitor.visitParameter("shape", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_259", "method_1084", "(Lnet/minecraft/class_265;Lnet/minecraft/class_265;)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(128, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("shape", "Lnet/minecraft/class_265;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "add", "(DDDDDD)Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, null);
methodVisitor.visitParameter("x1", 0);
methodVisitor.visitParameter("y1", 0);
methodVisitor.visitParameter("z1", 0);
methodVisitor.visitParameter("x2", 0);
methodVisitor.visitParameter("y2", 0);
methodVisitor.visitParameter("z2", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimBlockShapes", "cuboid", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "add", "(Lnet/minecraft/class_265;)Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x1", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("y1", "D", null, label0, label1, 3);
methodVisitor.visitLocalVariable("z1", "D", null, label0, label1, 5);
methodVisitor.visitLocalVariable("x2", "D", null, label0, label1, 7);
methodVisitor.visitLocalVariable("y2", "D", null, label0, label1, 9);
methodVisitor.visitLocalVariable("z2", "D", null, label0, label1, 11);
methodVisitor.visitMaxs(13, 13);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "erase", "(DDDDDD)Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, null);
methodVisitor.visitParameter("x1", 0);
methodVisitor.visitParameter("y1", 0);
methodVisitor.visitParameter("z1", 0);
methodVisitor.visitParameter("x2", 0);
methodVisitor.visitParameter("y2", 0);
methodVisitor.visitParameter("z2", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimBlockShapes", "cuboid", "(DDDDDD)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_247", "field_16886", "Lnet/minecraft/class_247;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_259", "method_1072", "(Lnet/minecraft/class_265;Lnet/minecraft/class_265;Lnet/minecraft/class_247;)Lnet/minecraft/class_265;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("x1", "D", null, label0, label2, 1);
methodVisitor.visitLocalVariable("y1", "D", null, label0, label2, 3);
methodVisitor.visitLocalVariable("z1", "D", null, label0, label2, 5);
methodVisitor.visitLocalVariable("x2", "D", null, label0, label2, 7);
methodVisitor.visitLocalVariable("y2", "D", null, label0, label2, 9);
methodVisitor.visitLocalVariable("z2", "D", null, label0, label2, 11);
methodVisitor.visitMaxs(14, 13);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "()Lnet/minecraft/class_265;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(141, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", "(Ljava/util/function/BiFunction<Lnet/minecraft/class_265;Lnet/minecraft/class_2350;Lnet/createmod/catnip/math/VoxelShaper;>;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", null);
methodVisitor.visitParameter("factory", 0);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(145, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/math/VoxelShaper");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("factory", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<Lnet/minecraft/class_265;Lnet/minecraft/class_2350;Lnet/createmod/catnip/math/VoxelShaper;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;", "(Ljava/util/function/BiFunction<Lnet/minecraft/class_265;Lnet/minecraft/class_2350$class_2351;Lnet/createmod/catnip/math/VoxelShaper;>;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;", null);
methodVisitor.visitParameter("factory", 0);
methodVisitor.visitParameter("axis", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "shape", "Lnet/minecraft/class_265;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/BiFunction", "apply", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/catnip/math/VoxelShaper");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("factory", "Ljava/util/function/BiFunction;", "Ljava/util/function/BiFunction<Lnet/minecraft/class_265;Lnet/minecraft/class_2350$class_2351;Lnet/createmod/catnip/math/VoxelShaper;>;", label0, label1, 1);
methodVisitor.visitLocalVariable("axis", "Lnet/minecraft/class_2350$class_2351;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "forAxis", "()Lnet/createmod/catnip/math/VoxelShaper;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/createmod/catnip/math/VoxelShaper", "forAxis", "(Lnet/minecraft/class_265;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;", false), Type.getType("(Lnet/minecraft/class_265;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11052", "Lnet/minecraft/class_2350$class_2351;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "build", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "forHorizontalAxis", "()Lnet/createmod/catnip/math/VoxelShaper;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(157, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/createmod/catnip/math/VoxelShaper", "forHorizontalAxis", "(Lnet/minecraft/class_265;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;", false), Type.getType("(Lnet/minecraft/class_265;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;")});
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11051", "Lnet/minecraft/class_2350$class_2351;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "build", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2350$class_2351;)Lnet/createmod/catnip/math/VoxelShaper;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "forHorizontal", "(Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", null, null);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(161, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/createmod/catnip/math/VoxelShaper", "forHorizontal", "(Lnet/minecraft/class_265;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", false), Type.getType("(Lnet/minecraft/class_265;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;")});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "build", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "forDirectional", "(Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", null, null);
methodVisitor.visitParameter("direction", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/createmod/catnip/math/VoxelShaper", "forDirectional", "(Lnet/minecraft/class_265;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", false), Type.getType("(Lnet/minecraft/class_265;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;")});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "build", "(Ljava/util/function/BiFunction;Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("direction", "Lnet/minecraft/class_2350;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "forDirectional", "()Lnet/createmod/catnip/math/VoxelShaper;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(169, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11036", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/SimBlockShapes$Builder", "forDirectional", "(Lnet/minecraft/class_2350;)Lnet/createmod/catnip/math/VoxelShaper;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimBlockShapes$Builder;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
