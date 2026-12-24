package asm.dev.ryanhcode.offroad.content.ponder;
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
public class OffroadPonderTagsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/ryanhcode/offroad/content/ponder/OffroadPonderTags", null, "java/lang/Object", null);

classWriter.visitSource("OffroadPonderTags.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/ryanhcode/offroad/content/ponder/OffroadPonderTags;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "register", "(Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;)V", "(Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper<Lnet/minecraft/class_2960;>;)V", null);
methodVisitor.visitParameter("helper", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/createmod/catnip/registry/RegisteredObjectsHelper", "getKeyOrThrow", "(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2960;", false), Type.getType("(Lnet/minecraft/class_1935;)Lnet/minecraft/class_2960;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/createmod/ponder/api/registration/PonderTagRegistrationHelper", "withKeyFunction", "(Ljava/util/function/Function;)Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("helper", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper<Lnet/minecraft/class_2960;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("itemHelper", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper;", "Lnet/createmod/ponder/api/registration/PonderTagRegistrationHelper<Lnet/minecraft/class_1935;>;", label1, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
