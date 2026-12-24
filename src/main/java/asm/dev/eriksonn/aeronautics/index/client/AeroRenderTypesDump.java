package asm.dev.eriksonn.aeronautics.index.client;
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
public class AeroRenderTypesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", null, "net/minecraft/class_1921", null);

classWriter.visitSource("AeroRenderTypes.java", null);

classWriter.visitNestMember("dev/eriksonn/aeronautics/index/client/AeroRenderTypes$LevititeShaderState");

classWriter.visitInnerClass("net/minecraft/class_293$class_5596", "net/minecraft/class_293", "class_5596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("net/minecraft/class_4668$class_5942", "net/minecraft/class_4668", "class_5942", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/index/client/AeroRenderTypes$LevititeShaderState", "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LevititeShaderState", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4678", "net/minecraft/class_4668", "class_4678", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4688", "net/minecraft/class_1921", "class_4688", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4688$class_4689", "net/minecraft/class_1921$class_4688", "class_4689", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4685", "net/minecraft/class_4668", "class_4685", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4671", "net/minecraft/class_4668", "class_4671", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4683", "net/minecraft/class_4668", "class_4683", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_5939", "net/minecraft/class_4668", "class_5939", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_4668$class_4676", "net/minecraft/class_4668", "class_4676", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_1921$class_4687", "net/minecraft/class_1921", "class_4687", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LEVITITE_SHADER", "Lnet/minecraft/class_2960;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LEVITITE_SHADER_SHARD", "Lnet/minecraft/class_4668$class_5942;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LEVITITE", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LEVITITE_GHOSTS", "Lnet/minecraft/class_1921;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLjava/lang/Runnable;Ljava/lang/Runnable;)V", null, null);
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
methodVisitor.visitLineNumber(71, label0);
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
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/client/AeroRenderTypes;", null, label0, label2, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "levitite", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "levititeGhosts", "()Lnet/minecraft/class_1921;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_GHOSTS", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$1", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "field_29443", "Lnet/minecraft/class_4668$class_5942;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4668$class_5942", "method_23518", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(27, label1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "colorMask", "(ZZZZ)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(28, label2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "depthMask", "(Z)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(29, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$static$0", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "field_29443", "Lnet/minecraft/class_4668$class_5942;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_4668$class_5942", "method_23516", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "colorMask", "(ZZZZ)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(24, label2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/mojang/blaze3d/systems/RenderSystem", "depthMask", "(Z)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(25, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitLdcInsn("levitite/levitite");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER", "Lnet/minecraft/class_2960;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes$LevititeShaderState");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER", "Lnet/minecraft/class_2960;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "shaderState", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_4668$class_5942;", true);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_4668$class_4678");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("disabled");
methodVisitor.visitInvokeDynamicInsn("run", "()Ljava/lang/Runnable;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "lambda$static$0", "()V", false), Type.getType("()V")});
methodVisitor.visitInvokeDynamicInsn("run", "()Ljava/lang/Runnable;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()V"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "lambda$static$1", "()V", false), Type.getType("()V")});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_4668$class_4678", "<init>", "(Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/Runnable;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes$LevititeShaderState", "<init>", "(Lnet/minecraft/class_4668;Lnet/minecraft/class_4668;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER_SHARD", "Lnet/minecraft/class_4668$class_5942;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(31, label3);
methodVisitor.visitLdcInsn("aeronautics:levitite");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1590", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(39, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER_SHARD", "Lnet/minecraft/class_4668$class_5942;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(40, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "field_21370", "Lnet/minecraft/class_4668$class_4685;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(41, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23615", "(Lnet/minecraft/class_4668$class_4685;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "field_21344", "Lnet/minecraft/class_4668$class_4671;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(42, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23603", "(Lnet/minecraft/class_4668$class_4671;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21377", "Lnet/minecraft/class_4668$class_4683;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(43, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668$class_4676", "field_21383", "Lnet/minecraft/class_4668$class_4676;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(44, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23608", "(Lnet/minecraft/class_4668$class_4676;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(38, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "create", "(Lnet/minecraft/class_1921$class_4688$class_4689;)Lfoundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder;", true);
methodVisitor.visitInsn(ICONST_4);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(46, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "patchState", "(I)Lnet/minecraft/class_4668;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder", "addLayer", "(Lnet/minecraft/class_4668;)Lfoundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder;", true);
methodVisitor.visitInsn(ICONST_0);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(47, label12);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder", "create", "(Z)Lnet/minecraft/class_1921$class_4688;", true);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(31, label13);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE", "Lnet/minecraft/class_1921;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(49, label14);
methodVisitor.visitLdcInsn("aeronautics:levitite_ghosts");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_290", "field_1590", "Lnet/minecraft/class_293;");
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_293$class_5596", "field_27382", "Lnet/minecraft/class_293$class_5596;");
methodVisitor.visitIntInsn(SIPUSH, 1536);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(57, label15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921$class_4688", "method_23598", "()Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER_SHARD", "Lnet/minecraft/class_4668$class_5942;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(58, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34578", "(Lnet/minecraft/class_4668$class_5942;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "field_21370", "Lnet/minecraft/class_4668$class_4685;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(59, label17);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23615", "(Lnet/minecraft/class_4668$class_4685;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "field_21345", "Lnet/minecraft/class_4668$class_4671;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(60, label18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23603", "(Lnet/minecraft/class_4668$class_4671;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668", "field_21377", "Lnet/minecraft/class_4668$class_4683;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(61, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_34577", "(Lnet/minecraft/class_4668$class_5939;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_4668$class_4676", "field_21383", "Lnet/minecraft/class_4668$class_4676;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(62, label20);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1921$class_4688$class_4689", "method_23608", "(Lnet/minecraft/class_4668$class_4676;)Lnet/minecraft/class_1921$class_4688$class_4689;", false);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(56, label21);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "create", "(Lnet/minecraft/class_1921$class_4688$class_4689;)Lfoundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder;", true);
methodVisitor.visitInsn(ICONST_4);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(64, label22);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "patchState", "(I)Lnet/minecraft/class_4668;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder", "addLayer", "(Lnet/minecraft/class_4668;)Lfoundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder;", true);
methodVisitor.visitInsn(ICONST_0);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(65, label23);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/client/render/rendertype/VeilRenderTypeBuilder", "create", "(Z)Lnet/minecraft/class_1921$class_4688;", true);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(49, label24);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_1921", "method_24049", "(Ljava/lang/String;Lnet/minecraft/class_293;Lnet/minecraft/class_293$class_5596;IZZLnet/minecraft/class_1921$class_4688;)Lnet/minecraft/class_1921$class_4687;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_GHOSTS", "Lnet/minecraft/class_1921;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(8, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
