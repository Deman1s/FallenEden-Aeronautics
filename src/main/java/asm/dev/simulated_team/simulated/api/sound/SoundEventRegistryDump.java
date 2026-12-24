package asm.dev.simulated_team.simulated.api.sound;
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
public class SoundEventRegistryDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", null, "java/lang/Object", null);

classWriter.visitSource("SoundEventRegistry.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder");

classWriter.visitNestMember("dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder");

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "DefinitionBuilder", ACC_PUBLIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/api/sound/SoundEventRegistry$SoundBuilder", "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "SoundBuilder", ACC_PUBLIC);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "definitions", "Ljava/util/Map;", "Ljava/util/Map<Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SoundDefinition;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "subtitles", "Ljava/util/Map;", "Ljava/util/Map<Ljava/lang/String;Ljava/lang/String;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "registry", "Lfoundry/veil/platform/registry/RegistrationProvider;", "Lfoundry/veil/platform/registry/RegistrationProvider<Lnet/minecraft/class_3414;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "modId", "Ljava/lang/String;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/lang/String;)V", null, null);
methodVisitor.visitParameter("modId", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(25, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/util/LinkedHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/LinkedHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "definitions", "Ljava/util/Map;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/util/LinkedHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/LinkedHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "subtitles", "Ljava/util/Map;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(26, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "modId", "Ljava/lang/String;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(27, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_7923", "field_41172", "Lnet/minecraft/class_2378;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "modId", "Ljava/lang/String;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/platform/registry/RegistrationProvider", "get", "(Lnet/minecraft/class_2378;Ljava/lang/String;)Lfoundry/veil/platform/registry/RegistrationProvider;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "registry", "Lfoundry/veil/platform/registry/RegistrationProvider;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(28, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("modId", "Ljava/lang/String;", null, label0, label6, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;>;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("category", 0);
methodVisitor.visitParameter("operator", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(32, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "definitions", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "<init>", "(Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;Ljava/lang/String;)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/UnaryOperator", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder", "build", "()Ldev/simulated_team/simulated/api/sound/SoundDefinition;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(33, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "registry", "Lfoundry/veil/platform/registry/RegistrationProvider;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInvokeDynamicInsn("get", "(Lnet/minecraft/class_2960;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "lambda$create$0", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_3414;", false), Type.getType("()Lnet/minecraft/class_3414;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistrationProvider", "register", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(34, label3);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SimSoundEntry");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "<init>", "(Lnet/minecraft/class_2960;Lfoundry/veil/platform/registry/RegistryObject;Lnet/minecraft/class_3419;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("category", "Lnet/minecraft/class_3419;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("operator", "Ljava/util/function/UnaryOperator;", "Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;>;", label0, label4, 3);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2960;", null, label1, label4, 4);
methodVisitor.visitLocalVariable("registryObject", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Lnet/minecraft/class_3414;>;", label3, label4, 5);
methodVisitor.visitMaxs(7, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "create", "(Ljava/lang/String;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", "(Ljava/lang/String;Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;>;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("operator", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "net/minecraft/class_3419", "field_15245", "Lnet/minecraft/class_3419;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "create", "(Ljava/lang/String;Lnet/minecraft/class_3419;Ljava/util/function/UnaryOperator;)Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("operator", "Ljava/util/function/UnaryOperator;", "Ljava/util/function/UnaryOperator<Ldev/simulated_team/simulated/api/sound/SoundEventRegistry$DefinitionBuilder;>;", label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getProvider", "(Lnet/minecraft/class_7784;)Ldev/simulated_team/simulated/api/sound/SoundsProvider;", null, null);
methodVisitor.visitParameter("output", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(42, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/api/sound/SoundsProvider");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "modId", "Ljava/lang/String;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "definitions", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/api/sound/SoundsProvider", "<init>", "(Ljava/lang/String;Lnet/minecraft/class_7784;Ljava/util/Map;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("output", "Lnet/minecraft/class_7784;", null, label0, label1, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", null, null);
methodVisitor.visitParameter("path", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "modId", "Ljava/lang/String;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2960", "method_60655", "(Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("path", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "provideLang", "(Ljava/util/function/BiConsumer;)V", "(Ljava/util/function/BiConsumer<Ljava/lang/String;Ljava/lang/String;>;)V", null);
methodVisitor.visitParameter("consumer", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/api/sound/SoundEventRegistry", "subtitles", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "forEach", "(Ljava/util/function/BiConsumer;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(51, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/api/sound/SoundEventRegistry;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("consumer", "Ljava/util/function/BiConsumer;", "Ljava/util/function/BiConsumer<Ljava/lang/String;Ljava/lang/String;>;", label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$create$0", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_3414;", null, null);
methodVisitor.visitParameter("location", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_3414", "method_47908", "(Lnet/minecraft/class_2960;)Lnet/minecraft/class_3414;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("location", "Lnet/minecraft/class_2960;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
