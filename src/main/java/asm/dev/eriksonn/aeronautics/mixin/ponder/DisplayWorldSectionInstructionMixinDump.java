package asm.dev.eriksonn.aeronautics.mixin.ponder;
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
public class DisplayWorldSectionInstructionMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin", "Lnet/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", "net/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction", null);

classWriter.visitSource("DisplayWorldSectionInstructionMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/createmod/ponder/foundation/instruction/DisplayWorldSectionInstruction;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "mergeOnto", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/createmod/ponder/api/element/WorldSectionElement;>;", null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Final;", true);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Ljavax/annotation/Nullable;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(ILnet/minecraft/class_2350;Lnet/createmod/ponder/api/element/WorldSectionElement;)V", null, null);
methodVisitor.visitParameter("fadeInTicks", 0);
methodVisitor.visitParameter("fadeInFrom", 0);
methodVisitor.visitParameter("element", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/ponder/foundation/instruction/FadeIntoSceneInstruction", "<init>", "(ILnet/minecraft/class_2350;Lnet/createmod/ponder/api/element/AnimatedSceneElement;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(28, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("fadeInTicks", "I", null, label0, label2, 1);
methodVisitor.visitLocalVariable("fadeInFrom", "Lnet/minecraft/class_2350;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("element", "Lnet/createmod/ponder/api/element/WorldSectionElement;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "firstTick", "(Lnet/createmod/ponder/foundation/PonderScene;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("scene", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "firstTick(Lnet/createmod/ponder/foundation/PonderScene;)V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Ljava/util/Optional;ofNullable(Ljava/lang/Object;)Ljava/util/Optional;");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin", "mergeOnto", "Ljava/util/function/Supplier;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Optional", "ofNullable", "(Ljava/lang/Object;)Ljava/util/Optional;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("accept", "(Ldev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin;)Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin", "lambda$firstTick$0", "(Ljava/util/function/Supplier;)V", false), Type.getType("(Ljava/util/function/Supplier;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/util/Optional", "ifPresent", "(Ljava/util/function/Consumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("scene", "Lnet/createmod/ponder/foundation/PonderScene;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label2, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_SYNTHETIC, "lambda$firstTick$0", "(Ljava/util/function/Supplier;)V", null, null);
methodVisitor.visitParameter("wse", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/ponder/api/element/WorldSectionElement");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin", "element", "Lnet/createmod/ponder/api/element/AnimatedSceneElement;");
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/ponder/api/element/WorldSectionElement");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "getAnimatedRotation", "()Lnet/minecraft/class_243;", true);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "setAnimatedRotation", "(Lnet/minecraft/class_243;Z)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "net/createmod/ponder/foundation/element/WorldSectionElementImpl");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/ponder/foundation/element/WorldSectionElementImpl");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(36, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin", "element", "Lnet/createmod/ponder/api/element/AnimatedSceneElement;");
methodVisitor.visitTypeInsn(CHECKCAST, "net/createmod/ponder/api/element/WorldSectionElement");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/mixin/ponder/WorldSectionElementImplAccessor");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/eriksonn/aeronautics/mixin/ponder/WorldSectionElementImplAccessor", "getCenterOfRotation", "()Lnet/minecraft/class_243;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/element/WorldSectionElement", "setCenterOfRotation", "(Lnet/minecraft/class_243;)V", true);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(38, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/createmod/ponder/api/element/WorldSectionElement"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("impl", "Lnet/createmod/ponder/foundation/element/WorldSectionElementImpl;", null, label4, label3, 3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/ponder/DisplayWorldSectionInstructionMixin;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("wse", "Ljava/util/function/Supplier;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("e", "Lnet/createmod/ponder/api/element/WorldSectionElement;", null, label1, label5, 2);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
