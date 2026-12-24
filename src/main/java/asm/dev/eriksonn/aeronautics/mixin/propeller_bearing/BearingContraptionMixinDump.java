package asm.dev.eriksonn.aeronautics.mixin.propeller_bearing;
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
public class BearingContraptionMixinDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", null, "java/lang/Object", new String[] { "dev/eriksonn/aeronautics/content/blocks/propeller/bearing/propeller_bearing/BearingContraptionExtension" });

classWriter.visitSource("BearingContraptionMixin.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lcom/simibubi/create/content/contraptions/bearing/BearingContraption;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigInt", "net/createmod/catnip/config/ConfigBase", "ConfigInt", ACC_PUBLIC);

classWriter.visitInnerClass("org/spongepowered/asm/mixin/injection/At$Shift", "org/spongepowered/asm/mixin/injection/At", "Shift", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "sailBlocks", "I", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "isWindmill", "Z", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Shadow;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PROTECTED, "aeronautics$tempSailStrength", "F", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "aeronautics$isPropeller", "Z", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(18, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(25, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$isPropeller", "Z");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$addSailsWithTempSails", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V", "(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;)V", new String[] { "com/simibubi/create/content/contraptions/AssemblyException" });
methodVisitor.visitParameter("world", 0);
methodVisitor.visitParameter("pos", 0);
methodVisitor.visitParameter("cir", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/injection/Inject;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("method");
annotationVisitor1.visit(null, "assemble(Lnet/minecraft/class_1937;Lnet/minecraft/class_2338;)Z");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("at");
{
AnnotationVisitor annotationVisitor2 = annotationVisitor1.visitAnnotation(null, "Lorg/spongepowered/asm/mixin/injection/At;");
annotationVisitor2.visit("value", "INVOKE");
annotationVisitor2.visit("target", "Lcom/simibubi/create/content/contraptions/bearing/BearingContraption;expandBoundsAroundAxis(Lnet/minecraft/class_2350$class_2351;)V");
annotationVisitor2.visitEnum("shift", "Lorg/spongepowered/asm/mixin/injection/At$Shift;", "AFTER");
annotationVisitor2.visit("remap", Boolean.TRUE);
annotationVisitor2.visitEnd();
}
annotationVisitor1.visitEnd();
}
annotationVisitor0.visit("remap", Boolean.FALSE);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tryCustomFailAssembly", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tryFailAssembly", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "sailBlocks", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tempSailStrength", "F");
methodVisitor.visitInsn(F2I);
methodVisitor.visitInsn(IADD);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "sailBlocks", "I");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(42, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("world", "Lnet/minecraft/class_1937;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("pos", "Lnet/minecraft/class_2338;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("cir", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;", "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable<Ljava/lang/Boolean;>;", label0, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "aeronautics$setPropeller", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$isPropeller", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$tryFailAssembly", "()V", null, new String[] { "com/simibubi/create/content/contraptions/AssemblyException" });
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$isPropeller", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "sailBlocks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tempSailStrength", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitInsn(FCMPG);
methodVisitor.visitJumpInsn(IFGE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(52, label2);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/contraptions/AssemblyException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("not_enough_sails");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "sailBlocks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tempSailStrength", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/AssemblyException", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(54, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin;", null, label0, label3, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "aeronautics$tryCustomFailAssembly", "()V", null, new String[] { "com/simibubi/create/content/contraptions/AssemblyException" });
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/Unique;", true);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "isWindmill", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "sailBlocks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tempSailStrength", "F");
methodVisitor.visitInsn(FADD);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(59, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/infrastructure/config/AllConfigs", "server", "()Lcom/simibubi/create/infrastructure/config/CServer;", false);
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/infrastructure/config/CServer", "kinetics", "Lcom/simibubi/create/infrastructure/config/CKinetics;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/infrastructure/config/CKinetics", "minimumWindmillSails", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigInt", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/lang/Integer");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FCMPG);
methodVisitor.visitJumpInsn(IFGE, label1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(60, label3);
methodVisitor.visitTypeInsn(NEW, "com/simibubi/create/content/contraptions/AssemblyException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("not_enough_sails");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "sailBlocks", "I");
methodVisitor.visitInsn(I2F);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin", "aeronautics$tempSailStrength", "F");
methodVisitor.visitInsn(FADD);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(61, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/simibubi/create/infrastructure/config/AllConfigs", "server", "()Lcom/simibubi/create/infrastructure/config/CServer;", false);
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/infrastructure/config/CServer", "kinetics", "Lcom/simibubi/create/infrastructure/config/CKinetics;");
methodVisitor.visitFieldInsn(GETFIELD, "com/simibubi/create/infrastructure/config/CKinetics", "minimumWindmillSails", "Lnet/createmod/catnip/config/ConfigBase$ConfigInt;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/config/ConfigBase$ConfigInt", "get", "()Ljava/lang/Object;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/simibubi/create/content/contraptions/AssemblyException", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(64, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/mixin/propeller_bearing/BearingContraptionMixin;", null, label0, label5, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
