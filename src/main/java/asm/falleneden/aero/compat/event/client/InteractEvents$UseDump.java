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
public class InteractEvents$UseDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "falleneden/aero/compat/event/client/InteractEvents$Use", null, "java/lang/Object", null);

classWriter.visitSource("InteractEvents.java", null);

classWriter.visitNestHost("falleneden/aero/compat/event/client/InteractEvents");

classWriter.visitInnerClass("falleneden/aero/compat/event/client/InteractEvents$Use", "falleneden/aero/compat/event/client/InteractEvents", "Use", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onUse", "(Lnet/minecraft/class_310;Lnet/minecraft/class_239;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
