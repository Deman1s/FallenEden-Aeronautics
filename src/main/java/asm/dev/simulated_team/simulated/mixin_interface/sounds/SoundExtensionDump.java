package asm.dev.simulated_team.simulated.mixin_interface.sounds;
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
public class SoundExtensionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/simulated_team/simulated/mixin_interface/sounds/SoundExtension", null, "java/lang/Object", null);

classWriter.visitSource("SoundExtension.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "simulated$isSoundPlaying", "(Lnet/minecraft/class_1113;)Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "isSoundPlaying", "(Lnet/minecraft/class_1113;)Z", null, null);
methodVisitor.visitParameter("sound", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_1483", "()Lnet/minecraft/class_1144;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/mixin_interface/sounds/SoundExtension");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/simulated_team/simulated/mixin_interface/sounds/SoundExtension", "simulated$isSoundPlaying", "(Lnet/minecraft/class_1113;)Z", true);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sound", "Lnet/minecraft/class_1113;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
