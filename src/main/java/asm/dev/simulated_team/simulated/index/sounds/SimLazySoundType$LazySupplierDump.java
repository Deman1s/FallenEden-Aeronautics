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
public class SimLazySoundType$LazySupplierDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "<T:Ljava/lang/Object;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("SimLazySoundType.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/index/sounds/SimLazySoundType");

classWriter.visitInnerClass("dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "dev/simulated_team/simulated/index/sounds/SimLazySoundType", "LazySupplier", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(0, "nullableLazy", "Ljava/lang/Object;", "TT;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(0, "lazyGetter", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<TT;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "of", "(Ljava/util/function/Supplier;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "<T:Ljava/lang/Object;>(Ljava/util/function/Supplier<TT;>;)Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<TT;>;", null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "<init>", "(Ljava/util/function/Supplier;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/util/function/Supplier;)V", "(Ljava/util/function/Supplier<TT;>;)V", null);
methodVisitor.visitParameter("getter", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(60, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "lazyGetter", "Ljava/util/function/Supplier;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(61, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<TT;>;", label0, label3, 0);
methodVisitor.visitLocalVariable("getter", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<TT;>;", label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "cast", "()Ljava/lang/Object;", "()TT;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "nullableLazy", "Ljava/lang/Object;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(65, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "lazyGetter", "Ljava/util/function/Supplier;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "nullableLazy", "Ljava/lang/Object;");
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(68, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier", "nullableLazy", "Ljava/lang/Object;");
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier;", "Ldev/simulated_team/simulated/index/sounds/SimLazySoundType$LazySupplier<TT;>;", label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
