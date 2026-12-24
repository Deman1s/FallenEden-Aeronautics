import java.util.*;
import java.nio.file.*;
import java.util.zip.*;
import java.security.MessageDigest;
import jdk.internal.org.objectweb.asm.*;
import jdk.internal.org.objectweb.asm.tree.*;
import jdk.internal.org.objectweb.asm.tree.analysis.*;
import jdk.internal.org.objectweb.asm.commons.*;
import static jdk.internal.org.objectweb.asm.Opcodes.*;

public class Patch {
 static Map<String,ClassNode> classes=new HashMap<>();
 static Map<String,String> names=new HashMap<>();
 static Set<ClassNode> edited=new LinkedHashSet<>();
 static ClassNode target(String key){
    ClassNode n=Objects.requireNonNull(classes.get(key),key);
    edited.add(n);return n;
 }
 static MethodNode find(ClassNode n,String name,String desc){
    return n.methods.stream().filter(m->m.name.equals(name)&&(desc==null||desc.equals(m.desc))).findFirst().orElseThrow(()->new Error(n.name+"."+name+desc));
 }
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 static void transplant(String key,String... list)throws Exception{
    ClassNode dst=target(key),src=new ClassNode();
    new ClassReader(Files.readAllBytes(Path.of("out/Logic$"+key+".class")))
      .accept(new ClassRemapper(src,new SimpleRemapper(names)),0);
    for(FieldNode f:src.fields)if(f.name.startsWith("fe$"))dst.fields.add(f);
    Set<String> replace=new HashSet<>(Arrays.asList(list));
    for(MethodNode m:src.methods){
        if(m.name.startsWith("fe$")&&!m.name.equals("fe$apply"))dst.methods.add(m);
        if(!replace.remove(m.name))continue;
        MethodNode old=find(dst,m.name,m.desc);
        m.access=old.access;
        if(m.name.equals("receiveClientStrand"))old.name="fe$apply";
        else dst.methods.remove(old);
        dst.methods.add(m);
    }
    check(replace.isEmpty());
 }
 static void body(MethodNode m){
    m.instructions.clear();m.tryCatchBlocks.clear();m.localVariables=null;
    m.visibleLocalVariableAnnotations=null;m.invisibleLocalVariableAnnotations=null;
 }
 static void bore(String suffix){
    String outer="FabricOffroadMountedStorageService$SidedBoreheadStorage";
    ClassNode n=target(outer+"$BoreheadItem"+suffix);
    String owner=classes.get(outer).name;
    MethodNode cb=find(n,"lambda$extract$0",null);
    body(cb);cb.desc="()V";cb.signature=null;cb.parameters=null;
    cb.visitVarInsn(ALOAD,0);cb.visitFieldInsn(GETFIELD,n.name,"this$0","L"+owner+";");
    cb.visitMethodInsn(INVOKEVIRTUAL,owner,"invokeUnstall","()V",false);cb.visitInsn(RETURN);
    MethodNode m=find(n,"extract","(Lnet/fabricmc/fabric/api/transfer/v1/item/ItemVariant;JLnet/fabricmc/fabric/api/transfer/v1/transaction/TransactionContext;)J");
    int hits=0;
    for(var i:m.instructions.toArray())if(i instanceof MethodInsnNode a && a.name.equals("addOuterCloseCallback")){
        InvokeDynamicInsnNode indy=(InvokeDynamicInsnNode)i.getPrevious();
        indy.name="run";indy.desc="(L"+n.name+";)Ljava/lang/Runnable;";
        Handle impl=(Handle)indy.bsmArgs[1];
        indy.bsmArgs=new Object[]{Type.getMethodType("()V"),new Handle(impl.getTag(),n.name,cb.name,"()V",false),Type.getMethodType("()V")};
        m.instructions.insert(i,new InsnNode(POP));
        m.instructions.set(i,new MethodInsnNode(INVOKESTATIC,"falleneden/aero/CommitBridge","onSuccess","(L"+a.owner+";Ljava/lang/Runnable;)Ljava/lang/Runnable;",false));
        hits++;
    }
    check(hits==1);
 }
 static void edit()throws Exception{
    transplant("ContainerSlot","insertStack","extractStack");
    transplant("MultiSlotContainer","method_5448","read");
    transplant("LevititeCrystallizerManager","addTicker","addQueued","clearLevel","saveData");
    ClassNode lev=target("LevititeCrystallizerManager");
    // Also mark the removal of the last active ticker for saving.
    MethodNode tick=find(lev,"tick",null);
    for(var i:tick.instructions.toArray())if(i instanceof MethodInsnNode call && call.name.equals("removeIf")){
        check(i.getNext().getOpcode()==POP);
        var pop=i.getNext();var seq=new InsnList();seq.add(new VarInsnNode(ALOAD,0));
        seq.add(new MethodInsnNode(INVOKESTATIC,lev.name,"fe$removed","(ZLnet/minecraft/class_1937;)V",false));
        tick.instructions.insert(i,seq);tick.instructions.remove(pop);
    }
    transplant("Balloon");transplant("ServerBalloon");transplant("BalloonMap","mergeBalloons");
    ClassNode bm=target("BalloonMap");
    int count=0;
    for(var i:find(bm,"tick","()V").instructions)if(i instanceof MethodInsnNode a && a.name.equals("markDirty")){a.name="fe$dirty";count++;}
    check(count==1);
    transplant("RopeStrandHolderBehavior","receiveClientStrand");
    ClassNode rope=target("RopeStrandHolderBehavior");
    MethodNode read=find(rope,"read","(Lnet/minecraft/class_2487;Z)V");
    for(var i:read.instructions.toArray())if(i.getOpcode()==RETURN){
        read.instructions.insertBefore(i,new VarInsnNode(ALOAD,0));
        read.instructions.insertBefore(i,new VarInsnNode(ILOAD,2));
        read.instructions.insertBefore(i,new MethodInsnNode(INVOKEVIRTUAL,rope.name,"fe$sync","(Z)V",false));
    }
    bore("Storage");bore("View");
    MethodNode notify=find(target("SingleSlotContainer"),"onStackItemChange",null);
    body(notify);notify.visitInsn(RETURN);
    ClassNode h=target("ServerHandleHoldingHandler");
    MethodNode reset=new MethodNode(ACC_PUBLIC|ACC_STATIC,"fe$reset","()V",null,null);
    reset.visitInsn(ACONST_NULL);reset.visitFieldInsn(PUTSTATIC,h.name,"lastServer","Lnet/minecraft/server/MinecraftServer;");
    reset.visitInsn(ICONST_0);reset.visitFieldInsn(PUTSTATIC,h.name,"ticks","I");
    reset.visitInsn(ICONST_0);reset.visitFieldInsn(PUTSTATIC,h.name,"dirty","Z");
    String map="it/unimi/dsi/fastutil/objects/Object2IntMap";
    reset.visitFieldInsn(GETSTATIC,h.name,"holdingPlayers","L"+map+";");
    reset.visitMethodInsn(INVOKEINTERFACE,map,"clear","()V",true);reset.visitInsn(RETURN);h.methods.add(reset);
    MethodNode stop=find(target("SimulatedFabric"),"lambda$registerCommonEvents$7",null);
    stop.instructions.insert(new MethodInsnNode(INVOKESTATIC,h.name,"fe$reset","()V",false));
 }
 static final String SHA="0b2e8e3ec73210a67b9695dad0b360ae3eaa05de23324034b696bad21ca23189";
 static void bind(String k,String v){names.put("Logic$"+k,v);}
 public static void main(String[]args)throws Exception{
    Path input=Path.of(args[0]),output=Path.of(args[1]);
    check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(input))).equals(SHA));
    Map<String,byte[]> files=new LinkedHashMap<>();
    try(ZipFile z=new ZipFile(input.toFile())){
        for(var e:Collections.list(z.entries())){
            byte[] b=z.getInputStream(e).readAllBytes();
            files.put(e.getName(),b);
            if(!e.getName().endsWith(".class"))continue;
            ClassNode n=new ClassNode();new ClassReader(b).accept(n,0);
            String key=n.name.substring(n.name.lastIndexOf('/')+1);
            classes.put(key,n);bind(key,n.name);
        }
    }
    String[] mc={"Item:1792","Stack:1799","Registry:7225$class_7874","Tag:2487","TagList:2499","Pos:2338","WorldAccess:1936","World:1937","ServerWorld:3218"};
    for(String entry:mc){String[] p=entry.split(":");bind(p[0],"net/minecraft/class_"+p[1]);}
    bind("Box","dev/ryanhcode/sable/companion/math/BoundingBox3i");
    bind("BoxView","dev/ryanhcode/sable/companion/math/BoundingBox3ic");
    edit();
    for(ClassNode n:edited){
        ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        n.accept(w);
        byte[] bytes=w.toByteArray();
        ClassNode verify=new ClassNode();new ClassReader(bytes).accept(verify,0);
        for(MethodNode m:verify.methods)if((m.access&(ACC_ABSTRACT|ACC_NATIVE))==0)
            new Analyzer<>(new BasicVerifier()).analyze(n.name,m);
        check(!new String(bytes,java.nio.charset.StandardCharsets.ISO_8859_1).contains("Logic$"));
        files.put(n.name+".class",bytes);
        System.out.println("Verified "+n.name);
    }
    files.put("fabric.mod.json",new String(files.get("fabric.mod.json"),java.nio.charset.StandardCharsets.UTF_8).replace("dev10-local-rope","dev11-local").getBytes(java.nio.charset.StandardCharsets.UTF_8));
    try(var out=new ZipOutputStream(Files.newOutputStream(output,StandardOpenOption.CREATE_NEW))){
        for(var entry:files.entrySet()){
            var z=new ZipEntry(entry.getKey());z.setTimeLocal(java.time.LocalDateTime.of(2026,12,24,0,0));out.putNextEntry(z);out.write(entry.getValue());out.closeEntry();
        }
    }
 }
}
