package asm.dev.simulated_team.simulated.fabric.service;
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
public class FabricSimMenuServiceDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/fabric/service/FabricSimMenuService", null, "java/lang/Object", new String[] { "dev/simulated_team/simulated/service/SimMenuService" });

classWriter.visitSource("FabricSimMenuService.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimMenuService;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLoaderLinkedTypewriter", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;", "<T:Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;>(Lnet/minecraft/class_3917<*>;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)TT;", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("inventory", 0);
methodVisitor.visitParameter("extraData", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "<init>", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Lnet/minecraft/class_9129;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimMenuService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_3917;", "Lnet/minecraft/class_3917<*>;", label0, label1, 1);
methodVisitor.visitLocalVariable("id", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("inventory", "Lnet/minecraft/class_1661;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("extraData", "Lnet/minecraft/class_9129;", null, label0, label1, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getLoaderLinkedTypewriter", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;)Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;", "<T:Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/screen/LinkedTypewriterMenuCommon;>(Lnet/minecraft/class_3917<*>;ILnet/minecraft/class_1661;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;)TT;", null);
methodVisitor.visitParameter("type", 0);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("inventory", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/linked_typewriter/LinkedTypewriterMenuImpl", "<init>", "(Lnet/minecraft/class_3917;ILnet/minecraft/class_1661;Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimMenuService;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("type", "Lnet/minecraft/class_3917;", "Lnet/minecraft/class_3917<*>;", label0, label1, 1);
methodVisitor.visitLocalVariable("id", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("inventory", "Lnet/minecraft/class_1661;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("be", "Ldev/simulated_team/simulated/content/blocks/redstone/linked_typewriter/LinkedTypewriterBlockEntity;", null, label0, label1, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openScreen", "(Lnet/minecraft/class_3222;Lnet/minecraft/class_3908;Ljava/util/function/Consumer;)V", "(Lnet/minecraft/class_3222;Lnet/minecraft/class_3908;Ljava/util/function/Consumer<Lnet/minecraft/class_9129;>;)V", null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("provider", 0);
methodVisitor.visitParameter("extraData", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3222", "method_17355", "(Lnet/minecraft/class_3908;)Ljava/util/OptionalInt;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/fabric/service/FabricSimMenuService;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_3222;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_3908;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("extraData", "Ljava/util/function/Consumer;", "Ljava/util/function/Consumer<Lnet/minecraft/class_9129;>;", label0, label2, 3);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
