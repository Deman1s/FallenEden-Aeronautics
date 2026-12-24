package asm.dev.simulated_team.simulated.registrate;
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
public class SimBlockEntityBuilderDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "dev/simulated_team/simulated/registrate/SimBlockEntityBuilder", "<T:Lnet/minecraft/class_2586;P:Ljava/lang/Object;>Lcom/simibubi/create/foundation/data/CreateBlockEntityBuilder<TT;TP;>;", "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", null);

classWriter.visitSource("SimBlockEntityBuilder.java", null);

classWriter.visitInnerClass("com/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory", "com/tterrag/registrate/builders/BlockEntityBuilder", "BlockEntityFactory", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/tterrag/registrate/AbstractRegistrate;Ljava/lang/Object;Ljava/lang/String;Lcom/tterrag/registrate/builders/BuilderCallback;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)V", "(Lcom/tterrag/registrate/AbstractRegistrate<*>;TP;Ljava/lang/String;Lcom/tterrag/registrate/builders/BuilderCallback;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory<TT;>;)V", null);
methodVisitor.visitParameter("owner", 0);
methodVisitor.visitParameter("parent", 0);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("callback", 0);
methodVisitor.visitParameter("factory", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(11, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/foundation/data/CreateBlockEntityBuilder", "<init>", "(Lcom/tterrag/registrate/AbstractRegistrate;Ljava/lang/Object;Ljava/lang/String;Lcom/tterrag/registrate/builders/BuilderCallback;Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(12, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/registrate/SimBlockEntityBuilder;", "Ldev/simulated_team/simulated/registrate/SimBlockEntityBuilder<TT;TP;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("owner", "Lcom/tterrag/registrate/AbstractRegistrate;", "Lcom/tterrag/registrate/AbstractRegistrate<*>;", label0, label2, 1);
methodVisitor.visitLocalVariable("parent", "Ljava/lang/Object;", "TP;", label0, label2, 2);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 3);
methodVisitor.visitLocalVariable("callback", "Lcom/tterrag/registrate/builders/BuilderCallback;", null, label0, label2, 4);
methodVisitor.visitLocalVariable("factory", "Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory;", "Lcom/tterrag/registrate/builders/BlockEntityBuilder$BlockEntityFactory<TT;>;", label0, label2, 5);
methodVisitor.visitMaxs(6, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
