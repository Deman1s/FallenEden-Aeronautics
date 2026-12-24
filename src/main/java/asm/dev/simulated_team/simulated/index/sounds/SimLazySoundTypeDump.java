package asm.dev.simulated_team.simulated.index.sounds;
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
public class SimLazySoundTypeDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", null, "net/minecraft/class_2498", null);

classWriter.visitSource("SimLazySoundType.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "LazySupplier", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "lazyBreak", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "lazyStep", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "lazyPlace", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "lazyHit", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "lazyFall", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(FFLjava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;Ljava/util/function/Supplier;)V", "(FFLjava/util/function/Supplier<Lnet/minecraft/class_3414;>;Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;)V", null);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitParameter("lazyBreak", 0);
methodVisitor.visitParameter("lazyStep", 0);
methodVisitor.visitParameter("lazyPlace", 0);
methodVisitor.visitParameter("lazyHit", 0);
methodVisitor.visitParameter("lazyFall", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2498", "<init>", "(FFLnet/minecraft/class_3414;Lnet/minecraft/class_3414;Lnet/minecraft/class_3414;Lnet/minecraft/class_3414;Lnet/minecraft/class_3414;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(24, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "of", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyBreak", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(25, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "of", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyStep", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "of", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyPlace", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(27, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "of", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyHit", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(28, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "of", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyFall", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(29, label6);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label7, 1);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label7, 2);
methodVisitor.visitLocalVariable("lazyBreak", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;", label0, label7, 3);
methodVisitor.visitLocalVariable("lazyStep", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;", label0, label7, 4);
methodVisitor.visitLocalVariable("lazyPlace", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;", label0, label7, 5);
methodVisitor.visitLocalVariable("lazyHit", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;", label0, label7, 6);
methodVisitor.visitLocalVariable("lazyFall", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Lnet/minecraft/class_3414;>;", label0, label7, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10595", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyBreak", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "cast", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10594", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyStep", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "cast", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10598", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyPlace", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "cast", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10596", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyHit", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "cast", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_10593", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "lazyFall", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "cast", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
