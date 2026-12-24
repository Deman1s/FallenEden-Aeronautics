package asm.dev.eriksonn.aeronautics.index;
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
public class AeroLevititeBlendPropagationContextsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", null, "java/lang/Object", null);

classWriter.visitSource("AeroLevititeBlendPropagationContexts.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "STANDARD_CONTEXT", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_STATIC, "SOUL_CONTEXT", "Lfoundry/veil/platform/registry/RegistryObject;", "Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "create", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", "(Ljava/lang/String;Ljava/util/function/Supplier<Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;>;)Lfoundry/veil/platform/registry/RegistryObject<Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;>;", null);
methodVisitor.visitParameter("id", 0);
methodVisitor.visitParameter("context", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(14, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/index/AeroRegistries", "LEVITITE_CRYSTAL_PROPAGATION_CONTEXT", "Lfoundry/veil/platform/registry/RegistrationProvider;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/platform/registry/RegistrationProvider", "register", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("id", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;>;", label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "init", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(0, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(10, label0);
methodVisitor.visitLdcInsn("standard");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/levitite/LevititeCrystalPropagationContext", "<init>", "()V", false), Type.getType("()Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", "create", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", "STANDARD_CONTEXT", "Lfoundry/veil/platform/registry/RegistryObject;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(11, label1);
methodVisitor.visitLdcInsn("soul");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/levitite/LevititeSoulCrystalPropagationContext", "<init>", "()V", false), Type.getType("()Ldev/eriksonn/aeronautics/api/levitite_blend_crystallization/CrystalPropagationContext;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", "create", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lfoundry/veil/platform/registry/RegistryObject;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/eriksonn/aeronautics/index/AeroLevititeBlendPropagationContexts", "SOUL_CONTEXT", "Lfoundry/veil/platform/registry/RegistryObject;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
