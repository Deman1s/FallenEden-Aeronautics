package asm.dev.ryanhcode.offroad.handlers;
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
public class ClientMultiMiningBridge$InboundHandlerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler", null, "java/lang/Object", null);

classWriter.visitSource("ClientMultiMiningBridge.java", null);

classWriter.visitNestHost("dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge");

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge$InboundHandler", "dev/ryanhcode/offroad/handlers/ClientMultiMiningBridge", "InboundHandler", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress", "dev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync", "InboundProgress", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "accept", "(Lnet/minecraft/class_1937;Ljava/util/Map;I)V", "(Lnet/minecraft/class_1937;Ljava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/network/borehead_bearing/ClientboundMultiMiningSync$InboundProgress;>;I)V", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
