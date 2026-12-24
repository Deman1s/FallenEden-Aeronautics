package asm.dev.eriksonn.aeronautics.events;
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
public class AeronauticsCommonEventsDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/eriksonn/aeronautics/events/AeronauticsCommonEvents", null, "java/lang/Object", null);

classWriter.visitSource("AeronauticsCommonEvents.java", null);

classWriter.visitInnerClass("dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap$BalloonSubLevelObserver", "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "BalloonSubLevelObserver", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(15, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/eriksonn/aeronautics/events/AeronauticsCommonEvents;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "onServerTickEnd", "(Lnet/minecraft/class_3218;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(17, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeCrystallizerManager", "tick", "(Lnet/minecraft/class_1937;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(18, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "tick", "(Lnet/minecraft/class_1937;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(19, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "onBlockModifiedEvent", "(Lnet/minecraft/class_1936;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("blockPos", 0);
methodVisitor.visitParameter("oldState", 0);
methodVisitor.visitParameter("newState", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(22, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "MAP", "Lnet/createmod/catnip/data/WorldAttached;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/createmod/catnip/data/WorldAttached", "get", "(Lnet/minecraft/class_1936;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "updateNearbyBalloons", "(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(23, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1936;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("blockPos", "Lnet/minecraft/class_2338;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("oldState", "Lnet/minecraft/class_2680;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("newState", "Lnet/minecraft/class_2680;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "onSubLevelContainerReady", "(Lnet/minecraft/class_1937;Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;)V", null, null);
methodVisitor.visitParameter("level", 0);
methodVisitor.visitParameter("subLevelContainer", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(27, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(NEW, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap$BalloonSubLevelObserver");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap$BalloonSubLevelObserver", "<init>", "(Lnet/minecraft/class_1937;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer", "addObserver", "(Ldev/ryanhcode/sable/api/sublevel/SubLevelObserver;)V", false);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(29, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("serverContainer", "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;", null, label2, label1, 2);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_1937;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("subLevelContainer", "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;", null, label0, label3, 1);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "onServerStopped", "(Lnet/minecraft/server/MinecraftServer;)V", null, null);
methodVisitor.visitParameter("server", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "net/minecraft/server/MinecraftServer", "method_3738", "()Ljava/lang/Iterable;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/lang/Iterable", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "net/minecraft/class_3218");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(33, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/api/levitite_blend_crystallization/LevititeCrystallizerManager", "clearLevel", "(Lnet/minecraft/class_1936;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(34, label4);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label3, label4, 2);
methodVisitor.visitLocalVariable("server", "Lnet/minecraft/server/MinecraftServer;", null, label0, label5, 0);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "physicsTick", "(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;D)V", null, null);
methodVisitor.visitParameter("physicsSystem", 0);
methodVisitor.visitParameter("timeStep", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "dev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem", "getLevel", "()Lnet/minecraft/class_3218;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/eriksonn/aeronautics/content/blocks/hot_air/balloon/map/BalloonMap", "physicsTick", "(Lnet/minecraft/class_3218;D)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("physicsSystem", "Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("timeStep", "D", null, label0, label3, 1);
methodVisitor.visitLocalVariable("level", "Lnet/minecraft/class_3218;", null, label1, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
