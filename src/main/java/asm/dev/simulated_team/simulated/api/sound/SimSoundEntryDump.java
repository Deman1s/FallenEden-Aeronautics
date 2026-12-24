package asm.dev.simulated_team.simulated.api.sound;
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
public class SimSoundEntryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_RECORD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", null, "java/lang/Record", null);

classWriter.visitSource("SimSoundEntry.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
recordComponentVisitor = classWriter.visitRecordComponent("id", "Lnet/minecraft/class_2960;", null);
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Lnet/minecraft/class_3414;>;");
recordComponentVisitor.visitEnd();
}
{
recordComponentVisitor = classWriter.visitRecordComponent("category", "Lnet/minecraft/class_3419;", null);
recordComponentVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "id", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "category", "Lnet/minecraft/class_3419;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2960;Lfoundry/veil/platform/registry/RegistryObject;Lnet/minecraft/class_3419;)V", "(Lnet/minecraft/class_2960;Lfoundry/veil/platform/registry/RegistryObject<Lnet/minecraft/class_3414;>;Lnet/minecraft/class_3419;)V", null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("registryObject", 0);
methodVisitor.visitParameter("category", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Record", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "id", "Lnet/minecraft/class_2960;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("id", "Lnet/minecraft/class_2960;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Lnet/minecraft/class_3414;>;", label0, label1, 2);
methodVisitor.visitLocalVariable("category", "Lnet/minecraft/class_3419;", null, label0, label1, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "event", "()Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "()Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3414");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "playFrom", "(Lnet/minecraft/class_1297;)V", null, null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "playFrom", "(Lnet/minecraft/class_1297;FF)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "playFrom", "(Lnet/minecraft/class_1297;FF)V", null, null);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(23, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_5701", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1297", "method_24515", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "play", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_2382;FF)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(26, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1297;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label3, 2);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label3, 3);
methodVisitor.visitMaxs(6, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "play", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_2382;FF)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_10263", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_10264", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_10260", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "play", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;DDDFF)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(30, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1657;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2382;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 4);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 5);
methodVisitor.visitMaxs(11, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "play", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_243;FF)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10216", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10214", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10215", "()D", false);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "play", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;DDDFF)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1657;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_243;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 4);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 5);
methodVisitor.visitMaxs(11, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "playAt", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2382;FFZ)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitParameter("fade", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_10263", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_10264", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2382", "method_10260", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "playAt", "(Lnet/minecraft/class_1937;DDDFFZ)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2382;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 3);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 4);
methodVisitor.visitLocalVariable("fade", "Z", null, label0, label2, 5);
methodVisitor.visitMaxs(11, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "playAt", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_243;FFZ)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitParameter("fade", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10216", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10214", "()D", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10215", "()D", false);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "playAt", "(Lnet/minecraft/class_1937;DDDFFZ)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_243;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 3);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 4);
methodVisitor.visitLocalVariable("fade", "Z", null, label0, label2, 5);
methodVisitor.visitMaxs(11, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "play", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;DDDFF)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("entity", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;");
methodVisitor.visitVarInsn(FLOAD, 9);
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_43128", "(Lnet/minecraft/class_1657;DDDLnet/minecraft/class_3414;Lnet/minecraft/class_3419;FF)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1657;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label2, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label2, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label2, 7);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 9);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 10);
methodVisitor.visitMaxs(12, 11);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "playAt", "(Lnet/minecraft/class_1937;DDDFFZ)V", null, null);
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("volume", 0);
methodVisitor.visitParameter("pitch", 0);
methodVisitor.visitParameter("fade", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 2);
methodVisitor.visitVarInsn(DLOAD, 4);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "event", "()Lnet/minecraft/class_3414;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;");
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitVarInsn(FLOAD, 9);
methodVisitor.visitVarInsn(ILOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8486", "(DDDLnet/minecraft/class_3414;Lnet/minecraft/class_3419;FFZ)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("x", "D", null, label0, label2, 2);
methodVisitor.visitLocalVariable("y", "D", null, label0, label2, 4);
methodVisitor.visitLocalVariable("z", "D", null, label0, label2, 6);
methodVisitor.visitLocalVariable("volume", "F", null, label0, label2, 8);
methodVisitor.visitLocalVariable("pitch", "F", null, label0, label2, 9);
methodVisitor.visitLocalVariable("fade", "Z", null, label0, label2, 10);
methodVisitor.visitMaxs(12, 11);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("toString", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)Ljava/lang/String;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/api/sound/SimSoundEntry;"), "id;registryObject;category", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "id", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;", false)});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("hashCode", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;)I", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/api/sound/SimSoundEntry;"), "id;registryObject;category", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "id", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitParameter("o", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("equals", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ljava/lang/Object;)Z", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/runtime/ObjectMethods", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/TypeDescriptor;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/invoke/MethodHandle;)Ljava/lang/Object;", false), new Object[]{Type.getType("Ldev/simulated_team/simulated/api/sound/SimSoundEntry;"), "id;registryObject;category", new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "id", "Lnet/minecraft/class_2960;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", false), new Handle(Opcodes.H_GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;", false)});
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("o", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "id", "()Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "id", "Lnet/minecraft/class_2960;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "registryObject", "()Lfoundry/veil/platform/registry/RegistryObject;", "()Lfoundry/veil/platform/registry/RegistryObject<Lnet/minecraft/class_3414;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "category", "()Lnet/minecraft/class_3419;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(13, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "category", "Lnet/minecraft/class_3419;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
