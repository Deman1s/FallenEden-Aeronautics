package asm.dev.simulated_team.simulated.content.navigation_targets.lodestone_compass_compatability;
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
public class ClientLodestonePositionsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", null, "java/lang/Object", null);

classWriter.visitSource("ClientLodestonePositions.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "clientPositions", "Lnet/createmod/catnip/data/WorldAttached;", "Lnet/createmod/catnip/data/WorldAttached<Ldev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "CLIENT_LODESTONE_MAP", "Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;", "Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap<Ljava/util/UUID;Lorg/joml/Vector3d;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(8, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(10, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "CLIENT_LODESTONE_MAP", "Lit/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap;");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions;", null, label0, label2, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "(Ljava/lang/Object;)Ljava/lang/Object;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "<init>", "()V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("level", "Ljava/lang/Object;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitTypeInsn(NEW, "net/createmod/catnip/data/WorldAttached");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "lambda$static$0", "(Ljava/lang/Object;)Ljava/lang/Object;", false), Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/data/WorldAttached", "<init>", "(Ljava/util/function/Function;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/navigation_targets/lodestone_compass_compatability/ClientLodestonePositions", "clientPositions", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
