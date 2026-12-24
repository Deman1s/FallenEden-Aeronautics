package asm.dev.eriksonn.aeronautics.mixin.render.sodium;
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
public class SodiumWorldRendererMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/mixin/render/sodium/SodiumWorldRendererMixin", null, "java/lang/Object", null);

classWriter.visitSource("SodiumWorldRendererMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/caffeinemc/mods/sodium/client/render/SodiumWorldRenderer;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("priority", Integer.valueOf(990));
annotationVisitor0.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/render/sodium/SodiumWorldRendererMixin;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "aeronautics$setupLevititeShaders", "(Lnet/minecraft/class_1921;Lnet/caffeinemc/mods/sodium/client/render/chunk/ChunkRenderMatrices;DDDLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("renderType", 0);
methodVisitor.visitParameter("matrices", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "drawChunkLayer");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "HEAD");
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "levitite", "()Lnet/minecraft/class_1921;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(23, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER", "Lnet/minecraft/class_2960;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderSystem", "setShader", "(Lnet/minecraft/class_2960;)Lfoundry/veil/api/client/render/shader/program/ShaderProgram;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(24, label3);
methodVisitor.visitVarInsn(ALOAD, 10);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(25, label5);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(28, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"foundry/veil/api/client/render/shader/program/ShaderProgram"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitLdcInsn("time");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/client/render/shader/program/ShaderProgram", "getUniform", "(Ljava/lang/CharSequence;)Lfoundry/veil/api/client/render/shader/uniform/ShaderUniform;", true);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(29, label6);
methodVisitor.visitVarInsn(ALOAD, 11);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(30, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitFieldInsn(GETFIELD, "net/minecraft/class_310", "field_1687", "Lnet/minecraft/class_638;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8510", "()J", false);
methodVisitor.visitVarInsn(LSTORE, 12);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(31, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_310", "method_1551", "()Lnet/minecraft/class_310;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_310", "method_60646", "()Lnet/minecraft/class_9779;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_9779", "method_60637", "(Z)F", true);
methodVisitor.visitVarInsn(FSTORE, 14);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(32, label10);
methodVisitor.visitVarInsn(LLOAD, 12);
methodVisitor.visitLdcInsn(Long.valueOf(100000L));
methodVisitor.visitInsn(LREM);
methodVisitor.visitVarInsn(LSTORE, 12);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(33, label11);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitVarInsn(LLOAD, 12);
methodVisitor.visitInsn(L2F);
methodVisitor.visitVarInsn(FLOAD, 14);
methodVisitor.visitInsn(FADD);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/client/render/shader/uniform/ShaderUniform", "setFloat", "(F)V", true);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(36, label7);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"foundry/veil/api/client/render/shader/uniform/ShaderUniform"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "toShaderInstance", "(Lfoundry/veil/api/client/render/shader/program/ShaderProgram;)Lnet/minecraft/class_5944;", true);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/levitite/LevititeShaderManager", "prepareShaderForWorld", "(Lnet/minecraft/class_5944;DDD)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("ticks", "J", null, label9, label7, 12);
methodVisitor.visitLocalVariable("pt", "F", null, label10, label7, 14);
methodVisitor.visitLocalVariable("shader", "Lfoundry/veil/api/client/render/shader/program/ShaderProgram;", null, label3, label1, 10);
methodVisitor.visitLocalVariable("time", "Lfoundry/veil/api/client/render/shader/uniform/ShaderUniform;", null, label6, label1, 11);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/render/sodium/SodiumWorldRendererMixin;", null, label0, label12, 0);
methodVisitor.visitLocalVariable("renderType", "Lnet/minecraft/class_1921;", null, label0, label12, 1);
methodVisitor.visitLocalVariable("matrices", "Lnet/caffeinemc/mods/sodium/client/render/chunk/ChunkRenderMatrices;", null, label0, label12, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label12, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label12, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label12, 7);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label12, 9);
methodVisitor.visitMaxs(7, 15);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "aeronautics$cleanupLevititeShaders", "(Lnet/minecraft/class_1921;Lnet/caffeinemc/mods/sodium/client/render/chunk/ChunkRenderMatrices;DDDLorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V", null, null);
methodVisitor.visitParameter("renderLayer", 0);
methodVisitor.visitParameter("matrices", 0);
methodVisitor.visitParameter("x", 0);
methodVisitor.visitParameter("y", 0);
methodVisitor.visitParameter("z", 0);
methodVisitor.visitParameter("ci", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "drawChunkLayer");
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
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "levitite", "()Lnet/minecraft/class_1921;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroRenderTypes", "LEVITITE_SHADER", "Lnet/minecraft/class_2960;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderSystem", "setShader", "(Lnet/minecraft/class_2960;)Lfoundry/veil/api/client/render/shader/program/ShaderProgram;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(44, label3);
methodVisitor.visitVarInsn(ALOAD, 10);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(45, label5);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(48, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"foundry/veil/api/client/render/shader/program/ShaderProgram"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/client/render/VeilRenderBridge", "toShaderInstance", "(Lfoundry/veil/api/client/render/shader/program/ShaderProgram;)Lnet/minecraft/class_5944;", true);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/levitite/LevititeShaderManager", "prepareShaderForWorld", "(Lnet/minecraft/class_5944;DDD)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("shader", "Lfoundry/veil/api/client/render/shader/program/ShaderProgram;", null, label3, label1, 10);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/render/sodium/SodiumWorldRendererMixin;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("renderLayer", "Lnet/minecraft/class_1921;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("matrices", "Lnet/caffeinemc/mods/sodium/client/render/chunk/ChunkRenderMatrices;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("x", "D", null, label0, label6, 3);
methodVisitor.visitLocalVariable("y", "D", null, label0, label6, 5);
methodVisitor.visitLocalVariable("z", "D", null, label0, label6, 7);
methodVisitor.visitLocalVariable("ci", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;", null, label0, label6, 9);
methodVisitor.visitMaxs(7, 11);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
