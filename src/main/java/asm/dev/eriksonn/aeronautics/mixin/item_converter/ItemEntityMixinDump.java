package asm.dev.eriksonn.aeronautics.mixin.item_converter;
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
public class ItemEntityMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/eriksonn/aeronautics/mixin/item_converter/ItemEntityMixin", null, "java/lang/Object", null);

classWriter.visitSource("ItemEntityMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_1542;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "dev/eriksonn/aeronautics/index/AeroTags", "ItemTags", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_9326$class_9327", "net/minecraft/class_9326", "class_9327", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/item_converter/ItemEntityMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$tick", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "method_5773()V");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "TAIL");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(20, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_1542");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(21, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_6983", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7960", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_31481", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(22, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_6983", "()Lnet/minecraft/class_1799;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_37908", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(24, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "CONVERTER", "Lnet/minecraft/class_9331;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57826", "(Lnet/minecraft/class_9331;)Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(25, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "CONVERTER", "Lnet/minecraft/class_9331;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57824", "(Lnet/minecraft/class_9331;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/components/Converter");
methodVisitor.visitVarInsn(ASTORE, 5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(26, label8);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/components/Converter", "tick", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_1542;Lnet/minecraft/class_1799;Ldev/eriksonn/aeronautics/content/components/Converter;)V", false);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(29, label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"net/minecraft/class_1542", "net/minecraft/class_1799", "net/minecraft/class_1937"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_27983", "()Lnet/minecraft/class_5321;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_1937", "field_25179", "Lnet/minecraft/class_5321;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Object", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroTags$ItemTags", "CONVERTS_TO_CLOUD_SKIPPER", "Lnet/minecraft/class_6862;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(30, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_31573", "(Lnet/minecraft/class_6862;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(31, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_23318", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("192.0"));
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLT, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(32, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_23318", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("196.0"));
methodVisitor.visitInsn(DCMPG);
methodVisitor.visitJumpInsn(IFGT, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "CONVERTER", "Lnet/minecraft/class_9331;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(33, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57826", "(Lnet/minecraft/class_9331;)Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(34, label13);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_9326", "method_57841", "()Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "CONVERTER", "Lnet/minecraft/class_9331;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(35, label14);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/components/Converter", "cloudSkipper", "()Ldev/eriksonn/aeronautics/content/components/Converter;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroDataComponents", "LEVITATING", "Lnet/minecraft/class_9331;");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/components/Levitating", "DEFAULT", "Ldev/eriksonn/aeronautics/content/components/Levitating;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(36, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57854", "(Lnet/minecraft/class_9331;Ljava/lang/Object;)Lnet/minecraft/class_9326$class_9327;", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(37, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_9326$class_9327", "method_57852", "()Lnet/minecraft/class_9326;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(38, label17);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_57366", "(Lnet/minecraft/class_9326;)V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(39, label18);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_18798", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitLdcInsn(Double.valueOf("0.5"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_1021", "(D)Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1542", "method_18799", "(Lnet/minecraft/class_243;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLocalVariable("converter", "Ldev/eriksonn/aeronautics/content/components/Converter;", null, label8, label6, 5);
methodVisitor.visitLocalVariable("patch", "Lnet/minecraft/class_9326;", null, label17, label2, 5);
methodVisitor.visitLocalVariable("item", "Lnet/minecraft/class_1799;", null, label4, label2, 3);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label5, label2, 4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/item_converter/ItemEntityMixin;", null, label0, label19, 0);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label19, 1);
methodVisitor.visitLocalVariable("entity", "Lnet/minecraft/class_1542;", null, label1, label19, 2);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
