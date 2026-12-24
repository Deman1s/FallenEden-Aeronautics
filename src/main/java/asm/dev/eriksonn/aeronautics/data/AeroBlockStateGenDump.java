package asm.dev.eriksonn.aeronautics.data;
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
public class AeroBlockStateGenDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/data/AeroBlockStateGen", null, "java/lang/Object", null);

classWriter.visitSource("AeroBlockStateGen.java", null);

classWriter.visitInnerClass("com/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile", "com/simibubi/create/foundation/data/modelgen/ModelFile", "ExistingModelFile", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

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
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/data/AeroBlockStateGen;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "directionalPoweredAxisBlockstate", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", "<T:Lcom/simibubi/create/content/kinetics/base/DirectionalAxisKineticBlock;>(Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;)V", null);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroBlockStateGen", "lambda$directionalPoweredAxisBlockstate$0", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", false), Type.getType("(Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/data/BlockStateGen", "directionalAxisBlock", "(Lcom/tterrag/registrate/providers/DataGenContext;Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Ljava/util/function/BiFunction;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", "Lcom/tterrag/registrate/providers/DataGenContext<Lnet/minecraft/class_2248;TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$directionalPoweredAxisBlockstate$0", "(Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;Lcom/tterrag/registrate/providers/DataGenContext;Lnet/minecraft/class_2680;Ljava/lang/Boolean;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile;", null, null);
methodVisitor.visitParameter("prov", 0);
methodVisitor.visitParameter("ctx", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("vertical", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "models", "()Lcom/simibubi/create/foundation/data/modelgen/BlockModelProvider;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(19, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/DataGenContext", "getName", "()Ljava/lang/String;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitLdcInsn("vertical");
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 3, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String"});
methodVisitor.visitLdcInsn("horizontal");
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(22, label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label5);
methodVisitor.visitLdcInsn("_powered");
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 4, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String"});
methodVisitor.visitLdcInsn("");
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"com/tterrag/registrate/providers/RegistrateBlockstateProvider", "com/tterrag/registrate/providers/DataGenContext", "net/minecraft/class_2680", "java/lang/Boolean"}, 5, new Object[] {"com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "java/lang/String", "java/lang/String", "java/lang/String"});
methodVisitor.visitInvokeDynamicInsn("makeConcatWithConstants", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/StringConcatFactory", "makeConcatWithConstants", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite;", false), new Object[]{"block/\u0001/block_\u0001\u0001"});
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(17, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/providers/RegistrateBlockstateProvider", "modLoc", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(16, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/simibubi/create/foundation/data/modelgen/BlockModelProvider", "getExistingFile", "(Lnet/minecraft/class_2960;)Lcom/simibubi/create/foundation/data/modelgen/ModelFile$ExistingModelFile;", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(15, label9);
methodVisitor.visitInsn(ARETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("prov", "Lcom/tterrag/registrate/providers/RegistrateBlockstateProvider;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("ctx", "Lcom/tterrag/registrate/providers/DataGenContext;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label10, 2);
methodVisitor.visitLocalVariable("vertical", "Ljava/lang/Boolean;", null, label0, label10, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
