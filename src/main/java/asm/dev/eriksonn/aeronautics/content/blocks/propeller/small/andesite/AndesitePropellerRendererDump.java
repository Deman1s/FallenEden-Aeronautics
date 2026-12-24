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
public class AndesitePropellerRendererDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/SimplePropellerRenderer<Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;>;", "dev/eriksonn/aeronautics/content/blocks/propeller/small/SimplePropellerRenderer", null);

classWriter.visitSource("AndesitePropellerRenderer.java", null);

classWriter.visitInnerClass("net/minecraft/class_5614$class_5615", "net/minecraft/class_5614", "class_5615", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(12, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/SimplePropellerRenderer", "<init>", "(Lnet/minecraft/class_5614$class_5615;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(13, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_5614$class_5615;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getCurrentModel", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(16, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity", "method_11010", "()Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/propeller/small/BasePropellerBlock", "REVERSED", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "ANDESITE_PROPELLER_REVERSED", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroPartialModels", "ANDESITE_PROPELLER", "Ldev/engine_room/flywheel/lib/model/baked/PartialModel;");
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"dev/engine_room/flywheel/lib/model/baked/PartialModel"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("be", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getAngle", "(FLnet/minecraft/class_2350;Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;)F", null, null);
methodVisitor.visitParameter("partialTicks", 0);
methodVisitor.visitParameter("dir", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/SimplePropellerRenderer", "getAngle", "(FLnet/minecraft/class_2350;Ldev/eriksonn/aeronautics/content/blocks/propeller/small/BasePropellerBlockEntity;)F", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity", "method_11016", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10166", "()Lnet/minecraft/class_2350$class_2351;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer", "getRotationOffsetForPosition", "(Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350$class_2351;)F", false);
methodVisitor.visitInsn(FADD);
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("partialTicks", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("be", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "getAngle", "(FLnet/minecraft/class_2350;Ldev/eriksonn/aeronautics/content/blocks/propeller/small/BasePropellerBlockEntity;)F", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer", "getAngle", "(FLnet/minecraft/class_2350;Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;)F", false);
methodVisitor.visitInsn(FRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "getCurrentModel", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/small/BasePropellerBlockEntity;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", null, null);
methodVisitor.visitParameter(null, ACC_SYNTHETIC);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer", "getCurrentModel", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerBlockEntity;)Ldev/engine_room/flywheel/lib/model/baked/PartialModel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/small/andesite/AndesitePropellerRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
