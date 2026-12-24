package asm.dev.eriksonn.aeronautics.content.blocks.hot_air.steam_vent;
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
public class SteamVentBlockEntity$SteamVentValueBehaviourDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBehaviour", null, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerValueBehaviour", null);

classWriter.visitSource("SteamVentBlockEntity.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBoxTransform", "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "SteamVentValueBoxTransform", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBehaviour", "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "SteamVentValueBehaviour", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_2561;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBoxTransform;)V", null, null);
methodVisitor.visitParameter("label", 0);
methodVisitor.visitParameter("be", 0);
methodVisitor.visitParameter("slot", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(341, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/hot_air_burner/HotAirBurnerValueBehaviour", "<init>", "(Lnet/minecraft/class_2561;Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;Lcom/simibubi/create/foundation/blockEntity/behaviour/ValueBoxTransform;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(342, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBoxTransform", "be", "Lnet/minecraft/class_2586;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(343, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBehaviour;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("label", "Lnet/minecraft/class_2561;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("be", "Lcom/simibubi/create/foundation/blockEntity/SmartBlockEntity;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("slot", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity$SteamVentValueBoxTransform;", null, label0, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
