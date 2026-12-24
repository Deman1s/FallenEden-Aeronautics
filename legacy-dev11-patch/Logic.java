import java.util.*;

// Only selected methods and fe$ fields are transplanted. Other members are
// compile-time signatures and deterministic fixtures used by Tests.java.
class Logic {
 static class Item {}
 static class Stack {
    static final Stack field_8037=new Stack(null,0,0,0);
    Item item; int count,variant,max;
    Stack(Item i,int n,int v,int m){item=i;count=n;variant=v;max=m;}
    static boolean method_31577(Stack a,Stack b){return a.item==b.item && a.variant==b.variant;}
    boolean method_7960(){return count==0;}
    int method_7947(){return count;}
    int method_7914(){return max;}
    Stack method_7972(){return new Stack(item,count,variant,max);}
    void method_7939(int n){count=n;}
    void method_7934(int n){count-=n;}
 }
 static class ItemInfoWrapper {
    Stack value;
    static Stack generateFromInfo(ItemInfoWrapper item){return item.value.method_7972();}
 }
 static class Registry {}
 static class TagList extends ArrayList<Object>{}
 static class Tag {
    int index; Stack stack; TagList entries=new TagList();
    TagList method_10554(String key,int type){return entries;}
    int method_10550(String key){return index;}
    boolean method_10545(String key){return true;}
 }
 interface AbstractContainer { int method_5444(); }
 static class ContainerSlot {
    AbstractContainer parent; Stack stack;
    static ContainerSlot of(int i,Stack s,AbstractContainer c){
        ContainerSlot slot=new ContainerSlot();slot.parent=c;slot.stack=s;return slot;
    }
    void read(Registry reg,Tag tag){stack=tag.stack;}
    Stack getStack(){return stack;}
    boolean canInsert(ItemInfoWrapper i){return true;}
    boolean canExtract(){return true;}
    void setStack(Stack value){stack=value;}
    public int insertStack(ItemInfoWrapper info,int requested,boolean simulate){
        if(requested<=0 || !canInsert(info))return 0;
        Stack incoming=ItemInfoWrapper.generateFromInfo(info);
        Stack old=getStack();
        if(incoming.method_7960() || (!old.method_7960() && !Stack.method_31577(old,incoming)))return 0;
        int room=Math.min(parent.method_5444(),incoming.method_7914())-old.method_7947();
        int moved=Math.min(requested,Math.max(0,room));
        if(!simulate && moved>0){
            incoming.method_7939(old.method_7947()+moved);
            setStack(incoming);
        }
        return moved;
    }
    public int extractStack(ItemInfoWrapper info,int requested,boolean simulate){
        Stack old=getStack();
        if(requested<=0 || !canExtract() || old.method_7960())return 0;
        if(info!=null && !Stack.method_31577(old,ItemInfoWrapper.generateFromInfo(info)))return 0;
        int moved=Math.min(requested,old.method_7947());
        if(!simulate){Stack copy=old.method_7972();copy.method_7934(moved);setStack(copy);}
        return moved;
    }
 }
 static class MultiSlotContainer implements AbstractContainer {
    List<ContainerSlot> inventory=new ArrayList<>();
    Map<Item,Set<ContainerSlot>> filteredSlots=new HashMap<>();
    Set<ContainerSlot> populatedSlots=new HashSet<>();
    int storedItemCount;
    public int method_5444(){return 64;}
    void method_5431(){}
    void populateFields(ContainerSlot s){
        filteredSlots.computeIfAbsent(s.stack.item,k->new HashSet<>()).add(s);
        if(!s.stack.method_7960())populatedSlots.add(s);
    }
    private void fe$reset(){
        populatedSlots.clear();
        filteredSlots.clear();
        storedItemCount=0;
        for(int i=0;i<inventory.size();i++)inventory.set(i,ContainerSlot.of(i,Stack.field_8037,this));
    }
    public void method_5448(){fe$reset();method_5431();}
    public void read(Registry reg,Tag nbt){
        fe$reset();
        TagList entries=nbt.method_10554("Items",10);
        for(int i=0;i<entries.size();i++){
            Tag tag=(Tag)entries.get(i);
            if(!tag.method_10545("index"))continue;
            int index=tag.method_10550("index");
            if(index>=0 && index<inventory.size())inventory.get(index).read(reg,tag);
        }
        // ContainerSlot.of also indexes the initial empty slot in Create.
        filteredSlots.clear();
        populatedSlots.clear();
        for(ContainerSlot s:inventory){
            populateFields(s);
            storedItemCount+=s.getStack().method_7947();
        }
    }
 }
 static class Pos {}
 interface WorldAccess {}
 static class World implements WorldAccess {}
 static class ServerWorld extends World {}
 interface CrystalPropagationContext {void onCrystallizationInitialize(World w,Pos p,boolean d);}
 static class LevititeBlendTicker {
    boolean isDormant; Pos pos; CrystalPropagationContext context;
    LevititeBlendTicker(int age,Pos p,World w,boolean c,boolean d,CrystalPropagationContext ctx){pos=p;context=ctx;isDormant=d;}
    Pos getPos(){return pos;}
    CrystalPropagationContext getContext(){return context;}
    Tag serialize(){return new Tag();}
 }
 static class CrystallizationWorldSaveData {
    static CrystallizationWorldSaveData get(ServerWorld w){return new CrystallizationWorldSaveData();}
    void method_80(){}
 }
 static class LevititeCrystallizerManager {
    static Map<WorldAccess,List<LevititeBlendTicker>> tickers=new HashMap<>();
    private static Map<WorldAccess,List<LevititeBlendTicker>> fe$pending;
    static void addTicker(World world,Pos pos,int delay,boolean catalyst,boolean dormant,CrystalPropagationContext ctx){
        if(fe$pending==null)fe$pending=new IdentityHashMap<>();
        List<LevititeBlendTicker> list=fe$pending.get(world);
        if(list==null){list=new ArrayList<>();fe$pending.put(world,list);}
        list.add(new LevititeBlendTicker(delay,pos,world,catalyst,dormant,ctx));
        CrystallizationWorldSaveData.get((ServerWorld)world).method_80();
    }
    private static void fe$removed(boolean changed,World w){if(changed)CrystallizationWorldSaveData.get((ServerWorld)w).method_80();}
    static void addQueued(World world){
        CrystallizationWorldSaveData data=CrystallizationWorldSaveData.get((ServerWorld)world);
        List<LevititeBlendTicker> active=tickers.get(world);
        if(active!=null && !active.isEmpty())data.method_80();
        List<LevititeBlendTicker> batch=fe$pending==null?null:fe$pending.remove(world);
        if(batch==null)return;
        if(active==null){active=new ArrayList<>();tickers.put(world,active);}
        Set<Pos> seen=new HashSet<>();
        for(LevititeBlendTicker t:active)seen.add(t.getPos());
        for(LevititeBlendTicker t:batch){
            if(!seen.add(t.getPos()))continue;
            active.add(t);
            t.getContext().onCrystallizationInitialize(world,t.getPos(),t.isDormant);
        }
        data.method_80();
    }
    static void saveData(TagList out,World world){
        Set<Pos> seen=new HashSet<>();
        List<LevititeBlendTicker> active=tickers.get(world);
        if(active!=null)for(LevititeBlendTicker t:active)if(seen.add(t.getPos()))out.add(t.serialize());
        List<LevititeBlendTicker> next=fe$pending==null?null:fe$pending.get(world);
        if(next!=null)for(LevititeBlendTicker t:next)if(seen.add(t.getPos()))out.add(t.serialize());
    }
    static void clearLevel(WorldAccess level){
        tickers.remove(level);
        if(fe$pending!=null)fe$pending.remove(level);
    }
 }
 static class ClientRopeStrand {
    UUID id;UUID getUuid(){return id;}
 }
 static class RopeStrandHolderBehavior {
    UUID attachedRopeID;
    boolean strandOwner;
    ClientRopeStrand ownedClientStrand;
    private UUID fe$id;
    private int fe$tick;
    private List<?> fe$points;
    private Pos fe$start,fe$end;
    void removeClientStrand(){ownedClientStrand=null;}
    void fe$apply(int tick,List<?> points,UUID id,Pos start,Pos end){
        if(ownedClientStrand==null){ownedClientStrand=new ClientRopeStrand();ownedClientStrand.id=id;}
    }
    public void receiveClientStrand(int tick,List<?> points,UUID id,Pos start,Pos end){
        if(!strandOwner || !id.equals(attachedRopeID)){
            // The tracking packet can arrive before the block entity update.
            fe$id=id;fe$tick=tick;fe$points=points;fe$start=start;fe$end=end;
            return;
        }
        if(ownedClientStrand!=null && !id.equals(ownedClientStrand.getUuid()))removeClientStrand();
        fe$apply(tick,points,id,start,end);
    }
    private void fe$sync(boolean client){
        if(!client)return;
        if(ownedClientStrand!=null && !ownedClientStrand.getUuid().equals(attachedRopeID))removeClientStrand();
        if(fe$id!=null && strandOwner && fe$id.equals(attachedRopeID))
            receiveClientStrand(fe$tick,fe$points,fe$id,fe$start,fe$end);
        fe$id=null;fe$points=null;fe$start=null;fe$end=null;
    }
 }
 interface BoxView {boolean intersects(BoxView b);}
 static class Box implements BoxView {
    int minX,minY,minZ,maxX,maxY,maxZ;
    public boolean intersects(BoxView v){
        Box b=(Box)v;
        return minX<=b.maxX && maxX>=b.minX && minZ<=b.maxZ && maxZ>=b.minZ && minY<=b.maxY && maxY>=b.minY;
    }
 }
 static class BalloonLayerData {}
 static class BalloonLayerGraph {
    BalloonLayerData getLayerAt(Pos p){return new BalloonLayerData();}
 }
 static class Balloon {
    Box bounds=new Box();
    Pos pos=new Pos();
    BoxView getBounds(){return bounds;}
    Pos getControllerPos(){return pos;}
    BalloonLayerGraph getGraph(){return new BalloonLayerGraph();}
    void onRemoved(){}
    void merge(Balloon b){}
    public Box fe$box(){return bounds;}
 }
 static class LiftingGasData {double target,amount,nudge;}
 static class ServerBalloon extends Balloon {
    Map<Object,LiftingGasData> gasAmounts=new HashMap<>();
    private int[] fe$bounds;
    private Pos fe$controller;
    private Object[] fe$types;
    private double[] fe$values;
    public boolean fe$changed(){
        Box b=fe$box();
        int[] a=fe$bounds;
        boolean changed=a==null || !Objects.equals(fe$controller,getControllerPos()) ||
            a[0]!=b.minX || a[1]!=b.maxX || a[2]!=b.minY || a[3]!=b.maxY || a[4]!=b.minZ || a[5]!=b.maxZ;
        if(changed){
            fe$controller=getControllerPos();
            fe$bounds=new int[]{b.minX,b.maxX,b.minY,b.maxY,b.minZ,b.maxZ};
        }
        if(fe$types==null || fe$types.length!=gasAmounts.size()){
            fe$types=new Object[gasAmounts.size()];
            fe$values=new double[3*fe$types.length];
            changed=true;
        }
        int i=0;
        for(Map.Entry<Object,LiftingGasData> entry:gasAmounts.entrySet()){
            LiftingGasData g=entry.getValue();
            int k=i*3;
            if(fe$types[i]!=entry.getKey() || fe$values[k]!=g.amount ||
               fe$values[k+1]!=g.target || fe$values[k+2]!=g.nudge){
                fe$types[i]=entry.getKey();fe$values[k]=g.amount;
                fe$values[k+1]=g.target;fe$values[k+2]=g.nudge;changed=true;
            }
            i++;
        }
        return changed;
    }
 }
 static class BalloonMap {
    List<Balloon> testList=new ArrayList<>();
    Collection<Object> testUnloaded=new ArrayList<>();
    Iterable<Balloon> getBalloons(){return testList;}
    Collection<Object> getUnloadedBalloons(){return testUnloaded;}
    int marks;
    void markDirty(){marks++;}
    private int fe$count;
    private List<Object> fe$unloaded;
    private void fe$dirty(){
        boolean changed=false;
        int count=0;
        for(Balloon b:getBalloons())if(b instanceof ServerBalloon s){
            ++count;
            changed|=s.fe$changed();
        }
        Collection<Object> unloaded=getUnloadedBalloons();
        boolean replaced=fe$unloaded==null ? !unloaded.isEmpty() : unloaded.size()!=fe$unloaded.size();
        if(!replaced && !unloaded.isEmpty()){
            int i=0;
            for(Object s:unloaded)if(fe$unloaded.get(i++)!=s){replaced=true;break;}
        }
        if(replaced)fe$unloaded=new ArrayList<>(unloaded);
        if(replaced || changed || count!=fe$count)markDirty();
        fe$count=count;
    }
    private static boolean fe$large(Box b){
        long x=(b.maxX>>5)-(b.minX>>5)+1L,z=(b.maxZ>>5)-(b.minZ>>5)+1L;
        return x<=0 || z<=0 || x*z>64;
    }
    private static long fe$key(int x,int z){return ((long)x<<32) ^ (z & 0xffffffffL);}
    private void mergeBalloons(){
        // Preserve scan order. After a merge, bounds may change, so fall back
        // to the exact scan for the remainder of this tick.
        Collection<Balloon> live=(Collection<Balloon>)getBalloons();
        int n=live.size();
        if(n<2)return;
        Balloon[] all=live.toArray(new Balloon[n]);
        boolean full=n<12;
        Map<Long,List<Integer>> cells=full?null:new HashMap<>();
        BitSet candidates=full?null:new BitSet(n);
        if(!full)for(int i=0;i<n;i++){
            Box b=all[i].fe$box();
            if(fe$large(b)){full=true;break;}
            for(int x=b.minX>>5;x<=(b.maxX>>5);x++)for(int z=b.minZ>>5;z<=(b.maxZ>>5);z++){
                Long key=fe$key(x,z);
                List<Integer> bucket=cells.get(key);
                if(bucket==null){bucket=new ArrayList<>();cells.put(key,bucket);}
                bucket.add(i);
            }
        }
        Iterator<Balloon> it=live.iterator();
        while(it.hasNext()){
            Balloon current=it.next();
            if(!full){
                candidates.clear();
                Box b=current.fe$box();
                for(int x=b.minX>>5;x<=(b.maxX>>5);x++)for(int z=b.minZ>>5;z<=(b.maxZ>>5);z++)
                    for(int index:cells.get(fe$key(x,z)))candidates.set(index);
            }
            for(int i=full?0:candidates.nextSetBit(0);i>=0 && i<n;i=full?i+1:candidates.nextSetBit(i+1)){
                Balloon other=all[i];
                if(other==current || (full && !live.contains(other)))continue;
                if(current.getBounds().intersects(other.getBounds()) &&
                    current.getGraph().getLayerAt(other.getControllerPos())!=null){
                    current.onRemoved();other.merge(current);it.remove();full=true;break;
                }
            }
        }
    }
 }
}
