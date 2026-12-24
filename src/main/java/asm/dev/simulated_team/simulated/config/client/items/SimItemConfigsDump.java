package asm.dev.simulated_team.simulated.config.client.items;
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
public class SimItemConfigsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", null, "net/createmod/catnip/config/ConfigBase", null);

classWriter.visitSource("SimItemConfigs.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments");

classWriter.visitInnerClass("dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "dev/simulated_team/simulated/client/BlockPropertiesTooltip", "Condition", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "Comments", ACC_PUBLIC | ACC_STATIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigEnum", "net/createmod/catnip/config/ConfigBase", "ConfigEnum", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigFloat", "net/createmod/catnip/config/ConfigBase", "ConfigFloat", ACC_PUBLIC);

classWriter.visitInnerClass("net/createmod/catnip/config/ConfigBase$ConfigBool", "net/createmod/catnip/config/ConfigBase", "ConfigBool", ACC_PUBLIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "displayProperties", "Lnet/createmod/catnip/config/ConfigBase$ConfigEnum;", "Lnet/createmod/catnip/config/ConfigBase$ConfigEnum<Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "physicsStaffScrollSensitivity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "physicsStaffRotateSensitivity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "showNewPonderTag", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(9, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/createmod/catnip/config/ConfigBase", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(10, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition", "GOGGLES", "Ldev/simulated_team/simulated/client/BlockPropertiesTooltip$Condition;");
methodVisitor.visitLdcInsn("displayProperties");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "displayProperties", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "e", "(Ljava/lang/Enum;Ljava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigEnum;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "displayProperties", "Lnet/createmod/catnip/config/ConfigBase$ConfigEnum;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(13, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.6"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("physics_staff_scroll_sensitivity");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "physicsStaffScrollSensitivity", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "physicsStaffScrollSensitivity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(16, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn(Float.valueOf("0.35"));
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitLdcInsn(Float.valueOf("3.4028235E38"));
methodVisitor.visitLdcInsn("physics_staff_rotate_sensitivity");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "physicsStaffRotateSensitivity", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "f", "(FFFLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "physicsStaffRotateSensitivity", "Lnet/createmod/catnip/config/ConfigBase$ConfigFloat;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(19, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("show_new_ponders");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/config/client/items/SimItemConfigs$Comments", "showNewPonderTag", "Ljava/lang/String;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "b", "(ZLjava/lang/String;[Ljava/lang/String;)Lnet/createmod/catnip/config/ConfigBase$ConfigBool;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/config/client/items/SimItemConfigs", "showNewPonderTag", "Lnet/createmod/catnip/config/ConfigBase$ConfigBool;");
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/client/items/SimItemConfigs;", null, label0, label5, 0);
methodVisitor.visitMaxs(10, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getName", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitLdcInsn("items");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/config/client/items/SimItemConfigs;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
