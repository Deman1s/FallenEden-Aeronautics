package asm.falleneden.aero.compat.event.client;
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
public class FogEvents$RenderFogDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "falleneden/aero/compat/event/client/FogEvents$RenderFog", null, "java/lang/Object", null);

classWriter.visitSource("FogEvents.java", null);

classWriter.visitNestHost("falleneden/aero/compat/event/client/FogEvents");

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$RenderFog", "falleneden/aero/compat/event/client/FogEvents", "RenderFog", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("net/minecraft/class_758$class_4596", "net/minecraft/class_758", "class_4596", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("falleneden/aero/compat/event/client/FogEvents$FogData", "falleneden/aero/compat/event/client/FogEvents", "FogData", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onFogRender", "(Lnet/minecraft/class_758$class_4596;Lnet/minecraft/class_5636;Lnet/minecraft/class_4184;FFFFLnet/minecraft/class_6854;Lfalleneden/aero/compat/event/client/FogEvents$FogData;)Z", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
