package asm.dev.eriksonn.aeronautics.content.blocks.propeller.bearing.gyroscopic_propeller_bearing;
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
public class GyroActorBehaviourDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour", "<T:Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlockEntity;>Ldev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour;", "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour", null);

classWriter.visitSource("GyroActorBehaviour.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlockEntity;)V", "(TT;)V", null);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/propeller/behaviour/PropellerActorBehaviour", "<init>", "(Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Ldev/ryanhcode/sable/api/block/propeller/BlockEntityPropeller;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(15, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour;", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour<TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("be", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroscopicPropellerBearingBlockEntity;", "TT;", label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "additionalTooltipInfo", "(Ljava/util/List;Z)V", "(Ljava/util/List<Lnet/minecraft/class_2561;>;Z)V", null);
methodVisitor.visitParameter("tooltip", 0);
methodVisitor.visitParameter("isPlayerSneaking", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour", "getWorld", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour", "getPos", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_46558", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/companion/math/JOMLConversion", "toJOML", "(Lnet/minecraft/class_2374;)Lorg/joml/Vector3d;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/physics/config/dimension_physics/DimensionPhysicsData", "getGravity", "(Lnet/minecraft/class_1937;Lorg/joml/Vector3dc;)Lorg/joml/Vector3d;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3d", "length", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour", "propeller", "Ldev/ryanhcode/sable/api/block/propeller/BlockEntityPropeller;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/api/block/propeller/BlockEntityPropeller", "getScaledThrust", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "abs", "(D)D", false);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "kilopixelGram", "(D)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1075", "Lnet/minecraft/class_124;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(22, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "component", "()Lnet/minecraft/class_5250;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(23, label4);
methodVisitor.visitLdcInsn("propeller.can_lift");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/data/AeroLang", "translate", "(Ljava/lang/String;[Ljava/lang/Object;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_124", "field_1080", "Lnet/minecraft/class_124;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "style", "(Lnet/minecraft/class_124;)Lnet/createmod/catnip/lang/LangBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/lang/LangBuilder", "forGoggles", "(Ljava/util/List;I)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(24, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour;", "Ldev/eriksonn/aeronautics/content/blocks/propeller/bearing/gyroscopic_propeller_bearing/GyroActorBehaviour<TT;>;", label0, label6, 0);
methodVisitor.visitLocalVariable("tooltip", "Ljava/util/List;", "Ljava/util/List<Lnet/minecraft/class_2561;>;", label0, label6, 1);
methodVisitor.visitLocalVariable("isPlayerSneaking", "Z", null, label0, label6, 2);
methodVisitor.visitLocalVariable("gravStrength", "D", null, label1, label6, 3);
methodVisitor.visitLocalVariable("canLiftComponent", "Lnet/minecraft/class_5250;", null, label4, label6, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
