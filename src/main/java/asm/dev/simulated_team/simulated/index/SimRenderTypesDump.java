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
public class SimRenderTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "dev/simulated_team/simulated/index/SimRenderTypes", null, "net/minecraft/class_1921", null);

classWriter.visitSource("SimRenderTypes.java", null);

classWriter.visitInnerClass("net/minecraft/class_293$class_5596", "net/minecraft/class_293", "class_5596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4688", "net/minecraft/class_1921", "class_4688", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4688$class_4689", "net/minecraft/class_1921$class_4688", "class_4689", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_5942", "net/minecraft/class_4668", "class_5942", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4683", "net/minecraft/class_4668", "class_4683", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_5939", "net/minecraft/class_4668", "class_5939", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4685", "net/minecraft/class_4668", "class_4685", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4676", "net/minecraft/class_4668", "class_4676", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4679", "net/minecraft/class_4668", "class_4679", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4687", "net/minecraft/class_1921", "class_4687", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4686", "net/minecraft/class_4668", "class_4686", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4672", "net/minecraft/class_4668", "class_4672", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4671", "net/minecraft/class_4668", "class_4671", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_293$class_9803", "net/minecraft/class_293", "class_9803", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "STAFF_OVERLAY", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LASER", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LENS", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SPRING_FORMAT", "Lnet/minecraft/class_293;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LOCK", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "ROPE", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SPRING", "Ljava/util/function/Function;", "Ljava/util/function/Function<Lnet/minecraft/class_2960;Lnet/minecraft/class_1921;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLjava/lang/Runnable;Ljava/lang/Runnable;)V", null, null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("format", 0);
methodVisitor.visitParameter("mode", 0);
methodVisitor.visitParameter("bufferSize", 0);
methodVisitor.visitParameter("affectsCrumbling", 0);
methodVisitor.visitParameter("sortOnUpload", 0);
methodVisitor.visitParameter("setupState", 0);
methodVisitor.visitParameter("clearState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(114, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_1921", "<init>", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLjava/lang/Runnable;Ljava/lang/Runnable;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(115, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimRenderTypes;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("format", "Lnet/minecraft/class_293;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("mode", "Lnet/minecraft/class_293$class_5596;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("bufferSize", "I", null, label0, label2, 4);
methodVisitor.visitLocalVariable("affectsCrumbling", "Z", null, label0, label2, 5);
methodVisitor.visitLocalVariable("sortOnUpload", "Z", null, label0, label2, 6);
methodVisitor.visitLocalVariable("setupState", "Ljava/lang/Runnable;", null, label0, label2, 7);
methodVisitor.visitLocalVariable("clearState", "Ljava/lang/Runnable;", null, label0, label2, 8);
methodVisitor.visitMaxs(9, 9);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "staffOverlay", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(118, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "STAFF_OVERLAY", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "laser", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(122, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "LASER", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "lens", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(126, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "LENS", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "lock", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "LOCK", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "rope", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(134, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "ROPE", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "itemGlowingSolid", "(Z)Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitParameter("shadersActive", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(138, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_4722", "method_24073", "()Lnet/minecraft/class_1921;", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/render/RenderTypes", "itemGlowingSolid", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_1921"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("shadersActive", "Z", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "itemGlowingTranslucent", "(Z)Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitParameter("shadersActive", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(142, label0);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_4722", "method_24076", "()Lnet/minecraft/class_1921;", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/foundation/render/RenderTypes", "itemGlowingTranslucent", "()Lnet/minecraft/class_1921;", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_1921"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("shadersActive", "Z", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "spring", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(146, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "SPRING", "Ljava/util/function/Function;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Function", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1921");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("texture", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitParameter("texture", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(100, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitLdcInsn("spring/spring");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(101, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_4668$class_4683");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_4668$class_4683", "<init>", "(Lnet/minecraft/class_2960;ZZ)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(102, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21364", "Lnet/minecraft/class_4668$class_4685;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23615", "(Lnet/minecraft/class_4668$class_4685;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21383", "Lnet/minecraft/class_4668$class_4676;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(104, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23608", "(Lnet/minecraft/class_4668$class_4676;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21385", "Lnet/minecraft/class_4668$class_4679;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(105, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23611", "(Lnet/minecraft/class_4668$class_4679;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_1);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(106, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(107, label7);
methodVisitor.visitLdcInsn("spring");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "SPRING_FORMAT", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("texture", "Lnet/minecraft/class_2960;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_1921$class_4688;", null, label7, label8, 1);
methodVisitor.visitMaxs(7, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitLdcInsn("simulated:staff_overlay/staff_overlay");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1576", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27380", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitLdcInsn("staff_overlay/staff_overlay");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21370", "Lnet/minecraft/class_4668$class_4685;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23615", "(Lnet/minecraft/class_4668$class_4685;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21350", "Lnet/minecraft/class_4668$class_4686;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(30, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23616", "(Lnet/minecraft/class_4668$class_4686;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21346", "Lnet/minecraft/class_4668$class_4672;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(31, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23604", "(Lnet/minecraft/class_4668$class_4672;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21344", "Lnet/minecraft/class_4668$class_4671;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(32, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23603", "(Lnet/minecraft/class_4668$class_4671;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_0);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(33, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(20, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "STAFF_OVERLAY", "Lnet/minecraft/class_1921;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(35, label9);
methodVisitor.visitLdcInsn("simulated:laser");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1575", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(42, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitLdcInsn("laser/laser");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(43, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21370", "Lnet/minecraft/class_4668$class_4685;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(44, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23615", "(Lnet/minecraft/class_4668$class_4685;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21345", "Lnet/minecraft/class_4668$class_4671;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(45, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23603", "(Lnet/minecraft/class_4668$class_4671;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_0);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(46, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(35, label15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "LASER", "Lnet/minecraft/class_1921;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(48, label16);
methodVisitor.visitLdcInsn("simulated:laser_pointer_lens");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1590", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(55, label17);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21383", "Lnet/minecraft/class_4668$class_4676;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(56, label18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23608", "(Lnet/minecraft/class_4668$class_4676;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_29445", "Lnet/minecraft/class_4668$class_5942;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(57, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21376", "Lnet/minecraft/class_4668$class_4683;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(58, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitLdcInsn("laser_pointer/lens");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(59, label21);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_1);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(60, label22);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(48, label23);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "LENS", "Lnet/minecraft/class_1921;");
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(62, label24);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_293", "method_60833", "()Lnet/minecraft/class_293$class_9803;", false);
methodVisitor.visitLdcInsn("Position");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_296", "field_52107", "Lnet/minecraft/class_296;");
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(63, label25);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60842", "(Ljava/lang/String;Lnet/minecraft/class_296;)Lnet/minecraft/class_293$class_9803;", false);
methodVisitor.visitLdcInsn("Stress");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_296", "field_52108", "Lnet/minecraft/class_296;");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(64, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60842", "(Ljava/lang/String;Lnet/minecraft/class_296;)Lnet/minecraft/class_293$class_9803;", false);
methodVisitor.visitLdcInsn("UV0");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_296", "field_52109", "Lnet/minecraft/class_296;");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(65, label27);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60842", "(Ljava/lang/String;Lnet/minecraft/class_296;)Lnet/minecraft/class_293$class_9803;", false);
methodVisitor.visitLdcInsn("UV2");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_296", "field_52112", "Lnet/minecraft/class_296;");
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(66, label28);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60842", "(Ljava/lang/String;Lnet/minecraft/class_296;)Lnet/minecraft/class_293$class_9803;", false);
methodVisitor.visitLdcInsn("Normal");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_296", "field_52113", "Lnet/minecraft/class_296;");
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(67, label29);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60842", "(Ljava/lang/String;Lnet/minecraft/class_296;)Lnet/minecraft/class_293$class_9803;", false);
methodVisitor.visitInsn(ICONST_1);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(68, label30);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60841", "(I)Lnet/minecraft/class_293$class_9803;", false);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(69, label31);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_293$class_9803", "method_60840", "()Lnet/minecraft/class_293;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "SPRING_FORMAT", "Lnet/minecraft/class_293;");
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(70, label32);
methodVisitor.visitLdcInsn("simulated:lock");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_20888", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(77, label33);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_29441", "Lnet/minecraft/class_4668$class_5942;");
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(78, label34);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21346", "Lnet/minecraft/class_4668$class_4672;");
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(79, label35);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23604", "(Lnet/minecraft/class_4668$class_4672;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21345", "Lnet/minecraft/class_4668$class_4671;");
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(80, label36);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23603", "(Lnet/minecraft/class_4668$class_4671;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_4668$class_4683");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("textures/gui/lock.png");
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(81, label37);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_4668$class_4683", "<init>", "(Lnet/minecraft/class_2960;ZZ)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_1);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(82, label38);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(70, label39);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "LOCK", "Lnet/minecraft/class_1921;");
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(84, label40);
methodVisitor.visitLdcInsn("simulated:rope");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1590", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(91, label41);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitLdcInsn("rope/rope");
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(92, label42);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_4668$class_4683");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("textures/block/rope_particle.png");
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(93, label43);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_4668$class_4683", "<init>", "(Lnet/minecraft/class_2960;ZZ)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21383", "Lnet/minecraft/class_4668$class_4676;");
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(94, label44);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23608", "(Lnet/minecraft/class_4668$class_4676;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "field_21344", "Lnet/minecraft/class_4668$class_4671;");
Label label45 = new Label();
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(95, label45);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23603", "(Lnet/minecraft/class_4668$class_4671;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitInsn(ICONST_0);
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLineNumber(96, label46);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23617", "(Z)Lnet/minecraft/class_1921$class_4688;", false);
Label label47 = new Label();
methodVisitor.visitLabel(label47);
methodVisitor.visitLineNumber(84, label47);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "ROPE", "Lnet/minecraft/class_1921;");
Label label48 = new Label();
methodVisitor.visitLabel(label48);
methodVisitor.visitLineNumber(98, label48);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "lambda$static$0", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;", false), Type.getType("(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_156", "method_34866", "(Ljava/util/function/Function;)Ljava/util/function/Function;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimRenderTypes", "SPRING", "Ljava/util/function/Function;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(12, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
