package asm.dev.simulated_team.simulated.content.blocks.physics_assembler;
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
public class PhysicsAssemblerBlock$1Dump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_SUPER | ACC_SYNTHETIC, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock$1", null, "java/lang/Object", null);

classWriter.visitSource("PhysicsAssemblerBlock.java", null);

classWriter.visitNestHost("dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock");

classWriter.visitOuterClass("dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock", null, null);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "java/lang/NoSuchFieldError");
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
methodVisitor.visitTryCatchBlock(label3, label4, label5, "java/lang/NoSuchFieldError");
Label label6 = new Label();
Label label7 = new Label();
Label label8 = new Label();
methodVisitor.visitTryCatchBlock(label6, label7, label8, "java/lang/NoSuchFieldError");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(68, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2738", "values", "()[Lnet/minecraft/class_2738;", false);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitIntInsn(NEWARRAY, T_INT);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock$1", "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I");
methodVisitor.visitLabel(label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock$1", "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2738", "field_12473", "Lnet/minecraft/class_2738;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2738", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock$1", "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2738", "field_12475", "Lnet/minecraft/class_2738;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2738", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label4);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/blocks/physics_assembler/PhysicsAssemblerBlock$1", "$SwitchMap$net$minecraft$world$level$block$state$properties$AttachFace", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2738", "field_12471", "Lnet/minecraft/class_2738;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2738", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label7);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
