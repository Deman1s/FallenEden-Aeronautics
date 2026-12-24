package asm.dev.simulated_team.simulated.index;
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
public class SimDisplaySourcesDump implements Opcodes {

public static byte[] dump () throws Exception {

ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V21, ACC_PUBLIC | ACC_SUPER, "dev/simulated_team/simulated/index/SimDisplaySources", null, "java/lang/Object", null);

classWriter.visitSource("SimDisplaySources.java", null);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "AUGER_DISPLAY", "Lcom/simibubi/create/content/redstone/displayLink/source/ItemThroughputDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "VELO_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/VelocitySensorDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "GIMBAL_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "OPTICAL_SENSOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/OpticalSensorDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LASER_SENSOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/LaserSensorDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "ALTITUDE_SENSOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/AltitudeSensorDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "PORTABLE_ENGINE_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/PortableEngineDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "DOCKING_CONNECTOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "LINKED_TYPEWRITER__DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/LinkedTypewriterDisplaySource;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NAV_TABLE_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/NavigationTableDisplaySource;", null, null);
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
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Ldev/simulated_team/simulated/index/SimDisplaySources;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", "<T:Lcom/simibubi/create/api/behaviour/display/DisplaySource;>(Ljava/lang/String;Ljava/util/function/Supplier<TT;>;)TT;", null);
methodVisitor.visitParameter("name", 0);
methodVisitor.visitParameter("supplier", 0);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/function/Supplier", "get", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/api/behaviour/display/DisplaySource");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(46, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/Simulated", "path", "(Ljava/lang/String;)Lnet/minecraft/class_2960;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "falleneden/aero/RegistryBridge", "register", "(Lnet/minecraft/class_2960;Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(47, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("supplier", "Ljava/util/function/Supplier;", "Ljava/util/function/Supplier<TT;>;", label0, label3, 1);
methodVisitor.visitLocalVariable("source", "Lcom/simibubi/create/api/behaviour/display/DisplaySource;", "TT;", label1, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(19, label0);
methodVisitor.visitLdcInsn("auger_throughput");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "com/simibubi/create/content/redstone/displayLink/source/ItemThroughputDisplaySource", "<init>", "()V", false), Type.getType("()Lcom/simibubi/create/content/redstone/displayLink/source/ItemThroughputDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/simibubi/create/content/redstone/displayLink/source/ItemThroughputDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "AUGER_DISPLAY", "Lcom/simibubi/create/content/redstone/displayLink/source/ItemThroughputDisplaySource;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(20, label1);
methodVisitor.visitLdcInsn("velocity_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/VelocitySensorDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/VelocitySensorDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/VelocitySensorDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "VELO_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/VelocitySensorDisplaySource;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(21, label2);
methodVisitor.visitLdcInsn("gimbal_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "GIMBAL_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/GimbalSensorDisplaySource;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(22, label3);
methodVisitor.visitLdcInsn("optical_sensor_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/OpticalSensorDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/OpticalSensorDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/OpticalSensorDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "OPTICAL_SENSOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/OpticalSensorDisplaySource;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(25, label4);
methodVisitor.visitLdcInsn("laser_sensor_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/LaserSensorDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/LaserSensorDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/LaserSensorDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "LASER_SENSOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/LaserSensorDisplaySource;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(28, label5);
methodVisitor.visitLdcInsn("altitude_sensor_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/AltitudeSensorDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/AltitudeSensorDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/AltitudeSensorDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "ALTITUDE_SENSOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/AltitudeSensorDisplaySource;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(31, label6);
methodVisitor.visitLdcInsn("portable_engine_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/PortableEngineDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/PortableEngineDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/PortableEngineDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "PORTABLE_ENGINE_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/PortableEngineDisplaySource;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(34, label7);
methodVisitor.visitLdcInsn("docking_connector_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "DOCKING_CONNECTOR_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/DockingConnectorDisplaySource;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(37, label8);
methodVisitor.visitLdcInsn("linked_typewriter_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/LinkedTypewriterDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/LinkedTypewriterDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/LinkedTypewriterDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "LINKED_TYPEWRITER__DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/LinkedTypewriterDisplaySource;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(40, label9);
methodVisitor.visitLdcInsn("nav_table_display");
methodVisitor.visitInvokeDynamicInsn("get", "()Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "dev/simulated_team/simulated/content/display_sources/NavigationTableDisplaySource", "<init>", "()V", false), Type.getType("()Ldev/simulated_team/simulated/content/display_sources/NavigationTableDisplaySource;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "simple", "(Ljava/lang/String;Ljava/util/function/Supplier;)Lcom/simibubi/create/api/behaviour/display/DisplaySource;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "dev/simulated_team/simulated/content/display_sources/NavigationTableDisplaySource");
methodVisitor.visitFieldInsn(PUTSTATIC, "dev/simulated_team/simulated/index/SimDisplaySources", "NAV_TABLE_DISPLAY", "Ldev/simulated_team/simulated/content/display_sources/NavigationTableDisplaySource;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
