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
public class AeroSituationalMusicDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", null, "java/lang/Object", null);

classWriter.visitSource("AeroSituationalMusic.java", null);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition", "dev/eriksonn/aeronautics/api/CustomSituationalMusic", "Condition", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "CLEAR", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "RAIN", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;>;", null);
fieldVisitor.visitEnd();
}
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
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/client/AeroSituationalMusic;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "testClear", "(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/mixinterface/entity/entity_sublevel_collision/EntityMovementExtension");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/entity/entity_sublevel_collision/EntityMovementExtension", "sable$getTrackingSubLevel", "()Ldev/ryanhcode/sable/sublevel/SubLevel;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8419", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8546", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_746", "method_19538", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10214", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("100.0"));
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLE, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8409", "()Lnet/minecraft/class_5819;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_5819", "method_43057", "()F", true);
methodVisitor.visitLdcInsn(Float.valueOf("0.25"));
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFLE, label2);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/sable/sublevel/SubLevel"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_746;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label1, label4, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "testRain", "(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(24, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/mixinterface/entity/entity_sublevel_collision/EntityMovementExtension");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/mixinterface/entity/entity_sublevel_collision/EntityMovementExtension", "sable$getTrackingSubLevel", "()Ldev/ryanhcode/sable/sublevel/SubLevel;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(25, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8419", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8546", "()Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_746", "method_19538", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_243", "method_10214", "()D", false);
methodVisitor.visitLdcInsn(Double.valueOf("100.0"));
methodVisitor.visitInsn(DCMPL);
methodVisitor.visitJumpInsn(IFLE, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_638", "method_8409", "()Lnet/minecraft/class_5819;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "net/minecraft/class_5819", "method_43057", "()F", true);
methodVisitor.visitLdcInsn(Float.valueOf("0.25"));
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFLE, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/sable/sublevel/SubLevel"}, 0, null);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_638;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_746;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label1, label5, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject;", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;>;", null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("soundEntry", 0);
methodVisitor.visitParameter("condition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(29, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "create", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;IIZLdev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("id", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("soundEntry", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("condition", "Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;", null, label0, label1, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;IIZLdev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject;", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;IIZLdev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;>;", null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("soundEntry", 0);
methodVisitor.visitParameter("minDelayMinutes", 0);
methodVisitor.visitParameter("maxDelayMinutes", 0);
methodVisitor.visitParameter("replaceCurrent", 0);
methodVisitor.visitParameter("condition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/client/AeroClientRegistries", "CUSTOM_SITUATIONAL_MUSIC", "Lfoundry/veil/platform/registry/RegistrationProvider;");
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/Aeronautics", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInvokeDynamicInsn("get", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;IIZLdev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "lambda$create$0", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;IIZLdev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;", false), Type.getType("()Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;")});
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistrationProvider", "register", "(Lnet/minecraft/class_2960;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(35, label3);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("id", "Ljava/lang/String;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("soundEntry", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("minDelayMinutes", "I", null, label0, label4, 2);
methodVisitor.visitLocalVariable("maxDelayMinutes", "I", null, label0, label4, 3);
methodVisitor.visitLocalVariable("replaceCurrent", "Z", null, label0, label4, 4);
methodVisitor.visitLocalVariable("condition", "Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;", null, label0, label4, 5);
methodVisitor.visitMaxs(7, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$create$0", "(Ldev/simulated_team/simulated/api/sound/SimSoundEntry;IIZLdev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Ldev/eriksonn/aeronautics/api/CustomSituationalMusic;", null, null);
methodVisitor.visitParameter("soundEntry", 0);
methodVisitor.visitParameter("minDelayMinutes", 0);
methodVisitor.visitParameter("maxDelayMinutes", 0);
methodVisitor.visitParameter("replaceCurrent", 0);
methodVisitor.visitParameter("condition", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/api/CustomSituationalMusic");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_5195");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/api/sound/SimSoundEntry", "registryObject", "()Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistryObject", "asHolder", "()Lnet/minecraft/class_6880;", true);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitLdcInsn(Integer.valueOf(60000));
methodVisitor.visitInsn(IMUL);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn(Integer.valueOf(60000));
methodVisitor.visitInsn(IMUL);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_5195", "<init>", "(Lnet/minecraft/class_6880;IIZ)V", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/api/CustomSituationalMusic", "<init>", "(Lnet/minecraft/class_5195;Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(38, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("soundEntry", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("minDelayMinutes", "I", null, label0, label3, 1);
methodVisitor.visitLocalVariable("maxDelayMinutes", "I", null, label0, label3, 2);
methodVisitor.visitLocalVariable("replaceCurrent", "Z", null, label0, label3, 3);
methodVisitor.visitLocalVariable("condition", "Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;", null, label0, label3, 4);
methodVisitor.visitMaxs(8, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitLdcInsn("clear");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_AIRSHIP_CLEAR", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("test", "()Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "testClear", "(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z", false), Type.getType("(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "create", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "CLEAR", "Lfoundry/veil/platform/registry/RegistryObject;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(16, label1);
methodVisitor.visitLdcInsn("rain");
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroSoundEvents", "MUSIC_AIRSHIP_RAIN", "Ldev/simulated_team/simulated/api/sound/SimSoundEntry;");
methodVisitor.visitInvokeDynamicInsn("test", "()Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z"), new Handle(Opcodes.H_INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "testRain", "(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z", false), Type.getType("(Lnet/minecraft/class_638;Lnet/minecraft/class_746;)Z")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "create", "(Ljava/lang/String;Ldev/simulated_team/simulated/api/sound/SimSoundEntry;Ldev/eriksonn/aeronautics/api/CustomSituationalMusic$Condition;)Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/client/AeroSituationalMusic", "RAIN", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
