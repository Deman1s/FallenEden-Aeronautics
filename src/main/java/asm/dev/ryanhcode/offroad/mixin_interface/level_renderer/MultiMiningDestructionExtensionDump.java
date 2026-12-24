package asm.dev.ryanhcode.offroad.mixin_interface.level_renderer;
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
public class MultiMiningDestructionExtensionDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/ryanhcode/offroad/mixin_interface/level_renderer/MultiMiningDestructionExtension", null, "java/lang/Object", null);

classWriter.visitSource("MultiMiningDestructionExtension.java", null);

classWriter.visitInnerClass("dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData", "dev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler", "ClientBlockBreakingData", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "offroad$manuallyAddMultiDestructionProgress", "(ILjava/util/Map;)V", "(ILjava/util/Map<Lnet/minecraft/class_2338;Ldev/ryanhcode/offroad/handlers/client/MultiMiningClientHandler$ClientBlockBreakingData;>;)V", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
