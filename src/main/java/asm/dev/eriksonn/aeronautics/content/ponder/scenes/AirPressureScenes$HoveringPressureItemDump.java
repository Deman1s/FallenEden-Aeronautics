package asm.dev.eriksonn.aeronautics.content.ponder.scenes;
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
public class AirPressureScenes$HoveringPressureItemDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$HoveringPressureItem", null, "java/lang/Object", new String[] { "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem" });

classWriter.visitSource("AirPressureScenes.java", null);

classWriter.visitNestHost("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes");

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$HoveringPressureItem", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "HoveringPressureItem", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes$PressureItem", "dev/eriksonn/aeronautics/content/ponder/scenes/AirPressureScenes", "PressureItem", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "increasePower", "(Lcom/simibubi/create/foundation/ponder/CreateSceneBuilder;Lnet/createmod/ponder/api/scene/SceneBuildingUtil;)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
