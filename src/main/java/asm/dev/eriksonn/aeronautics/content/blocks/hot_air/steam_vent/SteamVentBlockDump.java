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
public class SteamVentBlockDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "Lnet/minecraft/class_2248;Lcom/simibubi/create/foundation/block/IBE<Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;>;Lnet/minecraft/class_3737;Lcom/simibubi/create/content/equipment/wrench/IWrenchable;", "net/minecraft/class_2248", new String[] { "com/simibubi/create/foundation/block/IBE", "net/minecraft/class_3737", "com/simibubi/create/content/equipment/wrench/IWrenchable" });

classWriter.visitSource("SteamVentBlock.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant");

classWriter.visitInnerClass("net/minecraft/class_4970$class_2251", "net/minecraft/class_4970", "class_2251", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_2689$class_2690", "net/minecraft/class_2689", "class_2690", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant", "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "Variant", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_2350$class_2351", "net/minecraft/class_2350", "class_2351", ACC_PUBLIC | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "POWERED", "Lnet/minecraft/class_2746;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "FACING", "Lnet/minecraft/class_2753;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "VARIANT", "Lnet/minecraft/class_2754;", "Lnet/minecraft/class_2754<Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", null, null);
methodVisitor.visitParameter("pProperties", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2248", "<init>", "(Lnet/minecraft/class_4970$class_2251;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "field_10647", "Lnet/minecraft/class_2689;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2689", "method_11664", "()Lnet/minecraft/class_2688;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12508", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(52, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "method_9590", "(Lnet/minecraft/class_2680;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(55, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("pProperties", "Lnet/minecraft/class_4970$class_2251;", null, label0, label5, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", "(Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;)V", null);
methodVisitor.visitParameter("builder", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_2769");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12508", "Lnet/minecraft/class_2746;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "VARIANT", "Lnet/minecraft/class_2754;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "FACING", "Lnet/minecraft/class_2753;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2689$class_2690", "method_11667", "([Lnet/minecraft/class_2769;)Lnet/minecraft/class_2689$class_2690;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2248", "method_9515", "(Lnet/minecraft/class_2689$class_2690;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(59, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("builder", "Lnet/minecraft/class_2689$class_2690;", "Lnet/minecraft/class_2689$class_2690<Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;>;", label0, label2, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "method_55765", "(Lnet/minecraft/class_1799;Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_9062;", null, null);
methodVisitor.visitParameter("itemStack", 0);
methodVisitor.visitParameter("blockState", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("blockPos", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitParameter("interactionHand", 0);
methodVisitor.visitParameter("blockHitResult", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369426432, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369491968, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(7, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(6, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1799", "method_7909", "()Lnet/minecraft/class_1792;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant", "getConversionFromItem", "(Lnet/minecraft/class_1792;)Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitVarInsn(ALOAD, 8);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(73, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "VARIANT", "Lnet/minecraft/class_2754;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant");
methodVisitor.visitVarInsn(ASTORE, 9);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(74, label4);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitJumpInsn(IF_ACMPEQ, label2);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(75, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "VARIANT", "Lnet/minecraft/class_2754;");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8501", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)Z", false);
methodVisitor.visitInsn(POP);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(76, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10263", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10264", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10260", "()I", false);
methodVisitor.visitInsn(I2D);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3417", "field_26962", "Lnet/minecraft/class_3414;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15245", "Lnet/minecraft/class_3419;");
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8486", "(DDDLnet/minecraft/class_3414;Lnet/minecraft/class_3419;FFZ)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(77, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9062", "field_47728", "Lnet/minecraft/class_9062;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(81, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_9062", "field_47731", "Lnet/minecraft/class_9062;");
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("current", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant;", null, label4, label2, 9);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("itemStack", "Lnet/minecraft/class_1799;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("blockState", "Lnet/minecraft/class_2680;", null, label0, label8, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label8, 3);
methodVisitor.visitLocalVariable("blockPos", "Lnet/minecraft/class_2338;", null, label0, label8, 4);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label8, 5);
methodVisitor.visitLocalVariable("interactionHand", "Lnet/minecraft/class_1268;", null, label0, label8, 6);
methodVisitor.visitLocalVariable("blockHitResult", "Lnet/minecraft/class_3965;", null, label0, label8, 7);
methodVisitor.visitLocalVariable("conversion", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant;", null, label1, label8, 8);
methodVisitor.visitMaxs(12, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9615", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("pLevel", 0);
methodVisitor.visitParameter("pPos", 0);
methodVisitor.visitParameter("pOldState", 0);
methodVisitor.visitParameter("pIsMoving", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(85, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/fluids/tank/FluidTankBlock", "updateBoilerState", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "getAndCacheTank", "()V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(87, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "lambda$onPlace$0", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(92, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("pLevel", "Lnet/minecraft/class_1937;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("pPos", "Lnet/minecraft/class_2338;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("pOldState", "Lnet/minecraft/class_2680;", null, label0, label4, 4);
methodVisitor.visitLocalVariable("pIsMoving", "Z", null, label0, label4, 5);
methodVisitor.visitMaxs(4, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9536", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Z)V", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("newState", 0);
methodVisitor.visitParameter("pIsMoving", 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(5, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "lambda$onRemove$1", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(96, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_31709", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_26204", "()Lnet/minecraft/class_2248;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_27852", "(Lnet/minecraft/class_2248;)Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_31709", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(97, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8544", "(Lnet/minecraft/class_2338;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(100, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/createmod/catnip/data/Iterate", "directions", "[Lnet/minecraft/class_2350;");
methodVisitor.visitVarInsn(ASTORE, 6);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 7);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 8);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lnet/minecraft/class_2350;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitVarInsn(ILOAD, 7);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label5);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ILOAD, 8);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(101, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8321", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label7);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity");
methodVisitor.visitVarInsn(ASTORE, 10);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(102, label8);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "signalSync", "()V", false);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(100, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(8, 1);
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(106, label5);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2338", "method_10093", "(Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/fluids/tank/FluidTankBlock", "updateBoilerState", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(107, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("vent", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;", null, label8, label7, 10);
methodVisitor.visitLocalVariable("dir", "Lnet/minecraft/class_2350;", null, label6, label7, 9);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label10, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label10, 3);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label0, label10, 4);
methodVisitor.visitLocalVariable("pIsMoving", "Z", null, label0, label10, 5);
methodVisitor.visitMaxs(4, 12);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", null, null);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8045", "()Lnet/minecraft/class_1937;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(111, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8037", "()Lnet/minecraft/class_2338;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(112, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2248", "method_9605", "(Lnet/minecraft/class_1750;)Lnet/minecraft/class_2680;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "POWERED", "Lnet/minecraft/class_2746;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_49803", "(Lnet/minecraft/class_2338;)Z", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12508", "Lnet/minecraft/class_2746;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(113, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1937", "method_8316", "(Lnet/minecraft/class_2338;)Lnet/minecraft/class_3610;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3610", "method_15772", "()Lnet/minecraft/class_3611;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3612", "field_15910", "Lnet/minecraft/class_3609;");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label4);
methodVisitor.visitInsn(ICONST_1);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "net/minecraft/class_1750", "net/minecraft/class_1937", "net/minecraft/class_2338"}, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2746"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "net/minecraft/class_1750", "net/minecraft/class_1937", "net/minecraft/class_2338"}, 3, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2746", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "FACING", "Lnet/minecraft/class_2753;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(114, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8036", "()Lnet/minecraft/class_1657;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5715", "()Z", false);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8042", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2350", "method_10153", "()Lnet/minecraft/class_2350;", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "net/minecraft/class_1750", "net/minecraft/class_1937", "net/minecraft/class_2338"}, 2, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2753"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1750", "method_8042", "()Lnet/minecraft/class_2350;", false);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "net/minecraft/class_1750", "net/minecraft/class_1937", "net/minecraft/class_2338"}, 3, new Object[] {"net/minecraft/class_2680", "net/minecraft/class_2753", "net/minecraft/class_2350"});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11657", "(Lnet/minecraft/class_2769;Ljava/lang/Comparable;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2680");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(112, label9);
methodVisitor.visitInsn(ARETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("context", "Lnet/minecraft/class_1750;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label1, label10, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label2, label10, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9612", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lnet/minecraft/class_2248;Lnet/minecraft/class_2338;Z)V", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("blockIn", 0);
methodVisitor.visitParameter("fromPos", 0);
methodVisitor.visitParameter("isMoving", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(118, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_1937", "field_9236", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(119, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInvokeDynamicInsn("accept", "()Ljava/util/function/Consumer;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)V"), new Handle(Opcodes.H_INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "updateRawSignal", "()Z", false), Type.getType("(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "withBlockEntityDo", "(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Ljava/util/function/Consumer;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(121, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label3, 3);
methodVisitor.visitLocalVariable("blockIn", "Lnet/minecraft/class_2248;", null, label0, label3, 4);
methodVisitor.visitLocalVariable("fromPos", "Lnet/minecraft/class_2338;", null, label0, label3, 5);
methodVisitor.visitLocalVariable("isMoving", "Z", null, label0, label3, 6);
methodVisitor.visitMaxs(4, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9558", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;)Z", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("pLevel", 0);
methodVisitor.visitParameter("pPos", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(124, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350", "field_11033", "Lnet/minecraft/class_2350;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/content/kinetics/steamEngine/SteamEngineBlock", "canAttach", "(Lnet/minecraft/class_4538;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pLevel", "Lnet/minecraft/class_4538;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pPos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9530", "(Lnet/minecraft/class_2680;Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_3726;)Lnet/minecraft/class_265;", null, null);
methodVisitor.visitParameter("pState", 0);
methodVisitor.visitParameter("pLevel", 0);
methodVisitor.visitParameter("pPos", 0);
methodVisitor.visitParameter("pContext", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockShapes", "STEAM_VENT", "Lnet/createmod/catnip/math/VoxelShaper;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2350$class_2351", "field_11052", "Lnet/minecraft/class_2350$class_2351;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/math/VoxelShaper", "get", "(Lnet/minecraft/class_2350$class_2351;)Lnet/minecraft/class_265;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("pState", "Lnet/minecraft/class_2680;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("pLevel", "Lnet/minecraft/class_1922;", null, label0, label1, 2);
methodVisitor.visitLocalVariable("pPos", "Lnet/minecraft/class_2338;", null, label0, label1, 3);
methodVisitor.visitLocalVariable("pContext", "Lnet/minecraft/class_3726;", null, label0, label1, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_9545", "(Lnet/minecraft/class_2680;)Lnet/minecraft/class_3610;", null, null);
methodVisitor.visitParameter("state", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12508", "Lnet/minecraft/class_2746;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2680", "method_11654", "(Lnet/minecraft/class_2769;)Ljava/lang/Comparable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Boolean");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Boolean", "booleanValue", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3612", "field_15910", "Lnet/minecraft/class_3609;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3609", "method_15729", "(Z)Lnet/minecraft/class_3610;", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3612", "field_15906", "Lnet/minecraft/class_3611;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3611", "method_15785", "()Lnet/minecraft/class_3610;", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"net/minecraft/class_3610"});
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("state", "Lnet/minecraft/class_2680;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getBlockEntityType", "()Lnet/minecraft/class_2591;", "()Lnet/minecraft/class_2591<+Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(140, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroBlockEntityTypes", "STEAM_VENT", "Lcom/tterrag/registrate/util/entry/BlockEntityEntry;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/tterrag/registrate/util/entry/BlockEntityEntry", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2591");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$onRemove$1", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "rawSignalStrength", "I");
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$onPlace$0", "(Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;)V", null, null);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "updateRawSignal", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(89, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity", "signalSync", "()V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(91, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("x", "Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlockEntity;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12484", "Lnet/minecraft/class_2746;");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "POWERED", "Lnet/minecraft/class_2746;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_2741", "field_12481", "Lnet/minecraft/class_2753;");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "FACING", "Lnet/minecraft/class_2753;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(48, label2);
methodVisitor.visitLdcInsn("variant");
methodVisitor.visitLdcInsn(Type.getType("Ldev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock$Variant;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2754", "method_11850", "(Ljava/lang/String;Ljava/lang/Class;)Lnet/minecraft/class_2754;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/steam_vent/SteamVentBlock", "VARIANT", "Lnet/minecraft/class_2754;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
