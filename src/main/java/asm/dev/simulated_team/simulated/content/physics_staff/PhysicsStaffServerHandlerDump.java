package asm.dev.simulated_team.simulated.content.physics_staff;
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
public class PhysicsStaffServerHandlerDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", null, "net/minecraft/class_18", null);

classWriter.visitSource("PhysicsStaffServerHandler.java", null);

classWriter.visitNestMember("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");

classWriter.visitNestMember("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");

classWriter.visitInnerClass("foundry/veil/api/network/VeilPacketManager$PacketSink", "foundry/veil/api/network/VeilPacketManager", "PacketSink", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/util/Map$Entry", "java/util/Map", "Entry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "DragSession", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_18$class_8645", "net/minecraft/class_18", "class_8645", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "Lock", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("net/minecraft/class_7225$class_7874", "net/minecraft/class_7225", "class_7874", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/jetbrains/annotations/ApiStatus$Internal", "org/jetbrains/annotations/ApiStatus", "Internal", ACC_PUBLIC | ACC_STATIC | ACC_ANNOTATION | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ID", "Ljava/lang/String;", null, "simulated_physics_staff_lock_data");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "locks", "Ljava/util/Map;", "Ljava/util/Map<Ljava/util/UUID;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "draggingSessions", "Ljava/util/Map;", "Ljava/util/Map<Ljava/util/UUID;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "level", "Lnet/minecraft/class_3218;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "draggingSessionsDirty", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$assertionsDisabled", "Z", null, null);
fieldVisitor.visitEnd();
}
part0(classWriter);
part1(classWriter);
part2(classWriter);
part3(classWriter);
part4(classWriter);
part5(classWriter);
part6(classWriter);
part7(classWriter);
part8(classWriter);
part9(classWriter);
part10(classWriter);
part11(classWriter);
part12(classWriter);
part13(classWriter);
part14(classWriter);
part15(classWriter);
part16(classWriter);
part17(classWriter);
part18(classWriter);
part19(classWriter);
part20(classWriter);
part21(classWriter);
part22(classWriter);
part23(classWriter);
part24(classWriter);
part25(classWriter);
classWriter.visitEnd();

return classWriter.toByteArray();
}
private static void part0(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "<init>", "(Lnet/minecraft/class_1936;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(59, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part1(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lnet/minecraft/class_1936;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_18", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(52, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(53, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(55, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessionsDirty", "Z");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(62, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3218");
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(63, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1936;", null, label0, label6, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part2(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "sendAllData", "(Lnet/minecraft/class_1657;)V", null, null);
methodVisitor.visitParameter("player", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_5682", "()Lnet/minecraft/server/MinecraftServer;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(67, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "$assertionsDisabled", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(69, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/server/MinecraftServer"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/server/MinecraftServer", "method_3738", "()Ljava/lang/Iterable;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Iterable", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3218");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(70, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "get", "(Lnet/minecraft/class_3218;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(71, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3222");
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "player", "(Lnet/minecraft/class_3222;)Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", true);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_8710");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffLocksPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(72, label7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_27983", "()Lnet/minecraft/class_5321;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "keySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffLocksPacket", "<init>", "(Lnet/minecraft/class_5321;Ljava/util/Collection;)V", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "makeSessionsPacket", "(Lnet/minecraft/class_3218;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;)Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager$PacketSink", "sendPacket", "([Lnet/minecraft/class_8710;)V", true);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(73, label8);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(74, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("handler", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label6, label8, 4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label5, label8, 3);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("server", "Lnet/minecraft/server/MinecraftServer;", null, label1, label9, 1);
methodVisitor.visitMaxs(8, 5);
methodVisitor.visitEnd();
}
}

private static void part3(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "makeSessionsPacket", "(Lnet/minecraft/class_3218;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;)Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("handler", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(78, label0);
methodVisitor.visitTypeInsn(NEW, "it/unimi/dsi/fastutil/objects/ObjectArrayList");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "size", "()I", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "it/unimi/dsi/fastutil/objects/ObjectArrayList", "<init>", "(I)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(80, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "entrySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"java/util/List", "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Map$Entry");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(81, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getKey", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/UUID");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getValue", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "plotAnchor", "Lorg/joml/Vector3d;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/createmod/catnip/data/Pair", "of", "(Ljava/lang/Object;Ljava/lang/Object;)Lnet/createmod/catnip/data/Pair;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(82, label5);
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(84, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_27983", "()Lnet/minecraft/class_5321;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket", "<init>", "(Lnet/minecraft/class_5321;Ljava/util/List;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("entry", "Ljava/util/Map$Entry;", "Ljava/util/Map$Entry<Ljava/util/UUID;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;>;", label4, label5, 4);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("handler", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("sessions", "Ljava/util/List;", "Ljava/util/List<Lnet/createmod/catnip/data/Pair<Ljava/util/UUID;Lorg/joml/Vector3d;>;>;", label1, label6, 2);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
}

private static void part4(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "addConstraint", "(Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;Ldev/ryanhcode/sable/sublevel/ServerSubLevel;)Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;", null, null);
methodVisitor.visitParameter("container", 0);
methodVisitor.visitParameter("subLevel", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "physicsSystem", "()Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(89, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem", "getPipeline", "()Ldev/ryanhcode/sable/api/physics/PhysicsPipeline;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(90, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintConfiguration");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(93, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/ServerSubLevel", "logicalPose", "()Ldev/ryanhcode/sable/companion/math/Pose3d;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/companion/math/Pose3d", "position", "()Lorg/joml/Vector3d;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/ServerSubLevel", "logicalPose", "()Ldev/ryanhcode/sable/companion/math/Pose3d;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/companion/math/Pose3d", "rotationPoint", "()Lorg/joml/Vector3d;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/ServerSubLevel", "logicalPose", "()Ldev/ryanhcode/sable/companion/math/Pose3d;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/companion/math/Pose3d", "orientation", "()Lorg/joml/Quaterniond;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintConfiguration", "<init>", "(Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;Lorg/joml/Quaterniondc;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(90, label4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/api/physics/PhysicsPipeline", "addConstraint", "(Ldev/ryanhcode/sable/api/physics/PhysicsPipelineBody;Ldev/ryanhcode/sable/api/physics/PhysicsPipelineBody;Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintConfiguration;)Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle");
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("container", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("physicsSystem", "Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", null, label1, label5, 2);
methodVisitor.visitLocalVariable("pipeline", "Ldev/ryanhcode/sable/api/physics/PhysicsPipeline;", null, label2, label5, 3);
methodVisitor.visitMaxs(8, 4);
methodVisitor.visitEnd();
}
}

private static void part5(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "create", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("nbt", 0);
methodVisitor.visitParameter("registries", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(98, label0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "<init>", "(Lnet/minecraft/class_1936;)V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(99, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("simulated_physics_staff_lock_data");
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10554", "(Ljava/lang/String;I)Lnet/minecraft/class_2499;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "loadLocks", "(Lnet/minecraft/class_2499;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(100, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("nbt", "Lnet/minecraft/class_2487;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("registries", "Lnet/minecraft/class_7225$class_7874;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("sd", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label1, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
}

private static void part6(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "get", "(Lnet/minecraft/class_3218;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(104, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_14178", "()Lnet/minecraft/class_3215;", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(105, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3215", "method_17981", "()Lnet/minecraft/class_26;", false);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_18$class_8645");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;")});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lnet/minecraft/class_3218;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "lambda$get$0", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false), Type.getType("(Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;")});
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_18$class_8645", "<init>", "(Ljava/util/function/Supplier;Ljava/util/function/BiFunction;Lnet/minecraft/class_4284;)V", false);
methodVisitor.visitLdcInsn("simulated_physics_staff_lock_data");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(106, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_26", "method_17924", "(Lnet/minecraft/class_18$class_8645;Ljava/lang/String;)Lnet/minecraft/class_18;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(107, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(108, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("data", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label3, label5, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
}

private static void part7(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tick", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(112, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "entrySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(114, label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(115, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Map$Entry");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(116, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getValue", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(117, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getKey", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/UUID");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_18470", "(Ljava/util/UUID;)Lnet/minecraft/class_1657;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(118, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffItem", "isHolding", "(Lnet/minecraft/class_1657;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(119, label8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "tick", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(120, label9);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "isMarkedForRemoval", "()Z", false);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(121, label11);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "onRemoved", "()V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(122, label12);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "remove", "()V", true);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(123, label13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "markDraggingSessionsDirty", "()V", false);
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(126, label7);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"java/util/Map$Entry", "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "net/minecraft/class_1657"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "onRemoved", "()V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(127, label14);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "remove", "()V", true);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(128, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "markDraggingSessionsDirty", "()V", false);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(130, label10);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(132, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessionsDirty", "Z");
Label label16 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(133, label17);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "sendDragSessionsToClients", "()V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(134, label18);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessionsDirty", "Z");
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(136, label16);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLocalVariable("entry", "Ljava/util/Map$Entry;", "Ljava/util/Map$Entry<Ljava/util/UUID;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;>;", label4, label10, 2);
methodVisitor.visitLocalVariable("session", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;", null, label5, label10, 3);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label6, label10, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label19, 0);
methodVisitor.visitLocalVariable("iter", "Ljava/util/Iterator;", "Ljava/util/Iterator<Ljava/util/Map$Entry<Ljava/util/UUID;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;>;>;", label1, label19, 1);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
}

private static void part8(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "markDraggingSessionsDirty", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessionsDirty", "Z");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(140, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part9(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "physicsTick", "(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;)V", null, null);
methodVisitor.visitParameter("physicsSystem", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(143, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "values", "()Ljava/util/Collection;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Collection", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(144, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "physicsTick", "(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(145, label4);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(146, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("session", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;", null, label3, label4, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("physicsSystem", "Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", null, label0, label5, 1);
methodVisitor.visitMaxs(2, 4);
methodVisitor.visitEnd();
}
}

private static void part10(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toggleLock", "(Ljava/util/UUID;)V", null, null);
methodVisitor.visitParameter("uuid", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/api/sublevel/SubLevelContainer", "getContainer", "(Lnet/minecraft/class_3218;)Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(150, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "getSubLevel", "(Ljava/util/UUID;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/sublevel/ServerSubLevel");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(151, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(152, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(153, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(154, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(155, label8);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "remove", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(156, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "setLocksDirty", "()V", false);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(158, label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "dev/ryanhcode/sable/sublevel/ServerSubLevel", "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "addConstraint", "(Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;Ldev/ryanhcode/sable/sublevel/ServerSubLevel;)Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(159, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "<init>", "(Ljava/util/UUID;Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(160, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "setLocksDirty", "()V", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(163, label3);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLocalVariable("handle", "Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;", null, label10, label3, 5);
methodVisitor.visitLocalVariable("existingLock", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock;", null, label5, label3, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label12, 0);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label0, label12, 1);
methodVisitor.visitLocalVariable("container", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label1, label12, 2);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;", null, label2, label12, 3);
methodVisitor.visitMaxs(6, 6);
methodVisitor.visitEnd();
}
}

private static void part11(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "setLocksDirty", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(166, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "method_78", "(Z)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(167, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "sendLocksToClients", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(168, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part12(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "sendLocksToClients", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(171, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_8503", "()Lnet/minecraft/server/MinecraftServer;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "all", "(Lnet/minecraft/server/MinecraftServer;)Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", true);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_8710");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffLocksPacket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(172, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_27983", "()Lnet/minecraft/class_5321;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "keySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffLocksPacket", "<init>", "(Lnet/minecraft/class_5321;Ljava/util/Collection;)V", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager$PacketSink", "sendPacket", "([Lnet/minecraft/class_8710;)V", true);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(173, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label3, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
}

private static void part13(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "sendDragSessionsToClients", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(176, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_8503", "()Lnet/minecraft/server/MinecraftServer;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "foundry/veil/api/network/VeilPacketManager", "all", "(Lnet/minecraft/server/MinecraftServer;)Lfoundry/veil/api/network/VeilPacketManager$PacketSink;", true);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "net/minecraft/class_8710");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "makeSessionsPacket", "(Lnet/minecraft/class_3218;Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;)Ldev/simulated_team/simulated/network/packets/physics_staff/PhysicsStaffDragSessionsPacket;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "foundry/veil/api/network/VeilPacketManager$PacketSink", "sendPacket", "([Lnet/minecraft/class_8710;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(177, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label2, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
}

private static void part14(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "method_75", "(Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Lnet/minecraft/class_2487;", null, null);
methodVisitor.visitParameter("tag", 0);
methodVisitor.visitParameter("provider", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(181, label0);
methodVisitor.visitTypeInsn(NEW, "net/minecraft/class_2499");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "net/minecraft/class_2499", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(182, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "saveLocks", "(Lnet/minecraft/class_2499;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(183, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("simulated_physics_staff_lock_data");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2487", "method_10566", "(Ljava/lang/String;Lnet/minecraft/class_2520;)Lnet/minecraft/class_2520;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(184, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2487;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("provider", "Lnet/minecraft/class_7225$class_7874;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("tags", "Lnet/minecraft/class_2499;", null, label1, label4, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
}

private static void part15(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "loadLocks", "(Lnet/minecraft/class_2499;)V", null, null);
methodVisitor.visitParameter("list", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(188, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2499", "iterator", "()Ljava/util/Iterator;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_2520");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(189, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "net/minecraft/class_2512", "method_25930", "(Lnet/minecraft/class_2520;)Ljava/util/UUID;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(190, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "<init>", "(Ljava/util/UUID;Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(191, label5);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(192, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("uuid", "Ljava/util/UUID;", null, label4, label5, 4);
methodVisitor.visitLocalVariable("tag", "Lnet/minecraft/class_2520;", null, label3, label5, 3);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("list", "Lnet/minecraft/class_2499;", null, label0, label6, 1);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
}

private static void part16(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "saveLocks", "(Lnet/minecraft/class_2499;)V", null, null);
methodVisitor.visitParameter("list", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(195, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "keySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "stream", "()Ljava/util/stream/Stream;", true);
methodVisitor.visitInvokeDynamicInsn("apply", "()Ljava/util/function/Function;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "net/minecraft/class_2512", "method_25929", "(Ljava/util/UUID;)Lnet/minecraft/class_2495;", false), Type.getType("(Ljava/util/UUID;)Lnet/minecraft/class_2495;")});
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/stream/Stream", "map", "(Ljava/util/function/Function;)Ljava/util/stream/Stream;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/stream/Stream", "toList", "()Ljava/util/List;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_2499", "addAll", "(Ljava/util/Collection;)Z", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(196, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("list", "Lnet/minecraft/class_2499;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}

private static void part17(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isLocked", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)Z", null, null);
methodVisitor.visitParameter("subLevel", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(199, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/SubLevel", "getUniqueId", "()Ljava/util/UUID;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(200, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "handle", "Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;");
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "handle", "Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle", "isValid", "()Z", true);
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("lock", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock;", null, label1, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part18(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "applyLockIfNeeded", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)V", null, null);
methodVisitor.visitParameter("subLevel", 0);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/ApiStatus$Internal;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(205, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/SubLevel", "getUniqueId", "()Ljava/util/UUID;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(206, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "handle", "Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "handle", "Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle", "isValid", "()Z", true);
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(207, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/api/sublevel/SubLevelContainer", "getContainer", "(Lnet/minecraft/class_3218;)Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(208, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "$assertionsDisabled", "Z");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IFNONNULL, label5);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(209, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/sublevel/ServerSubLevel");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "addConstraint", "(Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;Ldev/ryanhcode/sable/sublevel/ServerSubLevel;)Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(210, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "subLevel", "()Ljava/util/UUID;", false);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "subLevel", "()Ljava/util/UUID;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "<init>", "(Ljava/util/UUID;Ldev/ryanhcode/sable/api/physics/constraint/PhysicsConstraintHandle;)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(212, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("container", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label4, label2, 3);
methodVisitor.visitLocalVariable("handle", "Ldev/ryanhcode/sable/api/physics/constraint/FixedConstraintHandle;", null, label6, label2, 4);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label7, 1);
methodVisitor.visitLocalVariable("lock", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock;", null, label1, label7, 2);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
}

private static void part19(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "removeLock", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)V", null, null);
methodVisitor.visitParameter("subLevel", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "locks", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/SubLevel", "getUniqueId", "()Ljava/util/UUID;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(216, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(217, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock", "remove", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(218, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "setLocksDirty", "()V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(220, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("removedLock", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$Lock;", null, label1, label5, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part20(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "drag", "(Ljava/util/UUID;Ljava/util/UUID;Lorg/joml/Vector3dc;Lorg/joml/Vector3dc;Lorg/joml/Quaterniondc;)V", null, null);
methodVisitor.visitParameter("playerUUID", 0);
methodVisitor.visitParameter("subLevelUUID", 0);
methodVisitor.visitParameter("globalAnchor", 0);
methodVisitor.visitParameter("localAnchor", 0);
methodVisitor.visitParameter("orientation", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(223, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_3218", "method_18470", "(Ljava/util/UUID;)Lnet/minecraft/class_1657;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(224, label1);
methodVisitor.visitVarInsn(ALOAD, 6);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffItem", "isHolding", "(Lnet/minecraft/class_1657;)Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNE, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(225, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"net/minecraft/class_1657"}, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(228, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "isFinite", "(Lorg/joml/Vector3dc;)Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "isFinite", "(Lorg/joml/Vector3dc;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "isFinite", "(Lorg/joml/Quaterniondc;)Z", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNE, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(229, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(232, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffItem", "RANGE", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(DSTORE, 7);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(233, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "lengthSquared", "()D", true);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DCMPL);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFLE, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(234, label8);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(237, label7);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.DOUBLE}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "level", "Lnet/minecraft/class_3218;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/ryanhcode/sable/api/sublevel/SubLevelContainer", "getContainer", "(Lnet/minecraft/class_3218;)Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(238, label9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "getSubLevel", "(Ljava/util/UUID;)Ldev/ryanhcode/sable/sublevel/SubLevel;", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(239, label10);
methodVisitor.visitVarInsn(ALOAD, 10);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label11);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(240, label12);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/SubLevel", "boundingBox", "()Ldev/ryanhcode/sable/companion/math/BoundingBox3dc;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "dev/ryanhcode/sable/companion/math/BoundingBox3dc", "toMojang", "()Lnet/minecraft/class_238;", true);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_1657", "method_33571", "()Lnet/minecraft/class_243;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/class_238", "method_49271", "(Lnet/minecraft/class_243;)D", false);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DCMPL);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFLE, label13);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(241, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "stopDragging", "(Ljava/util/UUID;)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(242, label15);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(245, label13);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "dev/ryanhcode/sable/sublevel/SubLevel"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "removeLock", "(Ldev/ryanhcode/sable/sublevel/SubLevel;)V", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(246, label16);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");
methodVisitor.visitVarInsn(ASTORE, 11);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(247, label17);
methodVisitor.visitVarInsn(ALOAD, 11);
Label label18 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label18);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(248, label19);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/sublevel/ServerSubLevel");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "<init>", "(Ljava/util/UUID;Ldev/ryanhcode/sable/sublevel/ServerSubLevel;)V", false);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ASTORE, 11);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(249, label20);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "markDraggingSessionsDirty", "()V", false);
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(252, label18);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "playerRelativeGoal", "Lorg/joml/Vector3d;");
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3d", "set", "(Lorg/joml/Vector3dc;)Lorg/joml/Vector3d;", false);
methodVisitor.visitInsn(POP);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(253, label21);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "plotAnchor", "Lorg/joml/Vector3d;");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Vector3d", "set", "(Lorg/joml/Vector3dc;)Lorg/joml/Vector3d;", false);
methodVisitor.visitInsn(POP);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(254, label22);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "orientation", "Lorg/joml/Quaterniond;");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/joml/Quaterniond", "set", "(Lorg/joml/Quaterniondc;)Lorg/joml/Quaterniond;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(256, label11);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLocalVariable("session", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;", null, label17, label11, 11);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label23, 0);
methodVisitor.visitLocalVariable("playerUUID", "Ljava/util/UUID;", null, label0, label23, 1);
methodVisitor.visitLocalVariable("subLevelUUID", "Ljava/util/UUID;", null, label0, label23, 2);
methodVisitor.visitLocalVariable("globalAnchor", "Lorg/joml/Vector3dc;", null, label0, label23, 3);
methodVisitor.visitLocalVariable("localAnchor", "Lorg/joml/Vector3dc;", null, label0, label23, 4);
methodVisitor.visitLocalVariable("orientation", "Lorg/joml/Quaterniondc;", null, label0, label23, 5);
methodVisitor.visitLocalVariable("player", "Lnet/minecraft/class_1657;", null, label1, label23, 6);
methodVisitor.visitLocalVariable("maxDistance", "D", null, label6, label23, 7);
methodVisitor.visitLocalVariable("container", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label9, label23, 9);
methodVisitor.visitLocalVariable("subLevel", "Ldev/ryanhcode/sable/sublevel/SubLevel;", null, label10, label23, 10);
methodVisitor.visitMaxs(6, 12);
methodVisitor.visitEnd();
}
}

private static void part21(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "isFinite", "(Lorg/joml/Vector3dc;)Z", null, null);
methodVisitor.visitParameter("vector", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(259, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "x", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "y", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Vector3dc", "z", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("vector", "Lorg/joml/Vector3dc;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part22(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "isFinite", "(Lorg/joml/Quaterniondc;)Z", null, null);
methodVisitor.visitParameter("quaternion", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(263, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Quaterniondc", "x", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(264, label2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Quaterniondc", "y", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(265, label3);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Quaterniondc", "z", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(266, label4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/joml/Quaterniondc", "w", "()D", true);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Double", "isFinite", "(D)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(263, label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("quaternion", "Lorg/joml/Quaterniondc;", null, label0, label6, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
}

private static void part23(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "stopDragging", "(Ljava/util/UUID;)V", null, null);
methodVisitor.visitParameter("playerUUID", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(270, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "draggingSessions", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(271, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(272, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "markDraggingSessionsDirty", "()V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(273, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession", "onRemoved", "()V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(275, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession"}, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("playerUUID", "Ljava/util/UUID;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("session", "Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler$DragSession;", null, label1, label5, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}

private static void part24(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$get$0", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("nbt", 0);
methodVisitor.visitParameter("lookup", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "create", "(Lnet/minecraft/class_3218;Lnet/minecraft/class_2487;Lnet/minecraft/class_7225$class_7874;)Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("nbt", "Lnet/minecraft/class_2487;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("lookup", "Lnet/minecraft/class_7225$class_7874;", null, label0, label1, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
}

private static void part25(ClassWriter classWriter) {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitLdcInsn(Type.getType("Ldev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler;"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "desiredAssertionStatus", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/content/physics_staff/PhysicsStaffServerHandler", "$assertionsDisabled", "Z");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
}
}
