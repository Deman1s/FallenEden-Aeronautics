import java.util.*;
import java.lang.reflect.*;
class Tests extends Logic {
 static void expect(boolean b){if(!b)throw new AssertionError();}
 static void invoke(Object obj,String name)throws Exception{
    Method m=obj.getClass().getDeclaredMethod(name);m.setAccessible(true);m.invoke(obj);
 }
 static void inventory(){
    Item item=new Item(); MultiSlotContainer inv=new MultiSlotContainer();
    ContainerSlot s=ContainerSlot.of(0,new Stack(item,3,5,8),inv);
    ItemInfoWrapper info=new ItemInfoWrapper();
    info.value=new Stack(item,1,6,8);
    expect(s.insertStack(info,12,false)==0 && s.extractStack(info,2,false)==0);
    info.value.variant=5;
    expect(s.insertStack(info,12,true)==5 && s.stack.count==3);
    expect(s.insertStack(info,12,false)==5 && s.stack.count==8);
    expect(s.extractStack(info,12,false)==8 && s.stack.count==0);
    inv.inventory.add(s);inv.inventory.add(null);
    Tag saved=new Tag();
    for(int i:new int[]{0,1,-5,50}){
        Tag t=new Tag();t.index=i;t.stack=i==1?new Stack(item,3,6,8):Stack.field_8037;saved.entries.add(t);
    }
    inv.read(null,saved);inv.read(null,saved);
    expect(inv.populatedSlots.size()==1&&inv.storedItemCount==3&&inv.filteredSlots.get(item).size()==1);
    inv.method_5448();
    expect(inv.inventory.get(0)!=inv.inventory.get(1)&&inv.storedItemCount==0&&inv.populatedSlots.isEmpty());
    expect(inv.inventory.get(1).parent==inv);
    System.out.println("PASS component identity, limits, simulation, slot reload/reset");
 }
 static void levels(){
    ServerWorld a=new ServerWorld(),b=new ServerWorld();
    List<World> events=new ArrayList<>();Pos p=new Pos();
    CrystalPropagationContext test=(w,pos,d)->events.add(w);
    for(World w:List.of(b,a,b))LevititeCrystallizerManager.addTicker(w,p,1,false,false,test);
    TagList tags=new TagList();LevititeCrystallizerManager.saveData(tags,b);
    expect(tags.size()==1);
    LevititeCrystallizerManager.addQueued(a);expect(events.equals(List.of(a)));
    LevititeCrystallizerManager.addQueued(b);expect(events.equals(List.of(a,b)));
    LevititeCrystallizerManager.addTicker(b,new Pos(),1,false,false,test);
    LevititeCrystallizerManager.clearLevel(b);LevititeCrystallizerManager.addQueued(b);
    expect(events.size()==2 && !LevititeCrystallizerManager.tickers.containsKey(b));
    System.out.println("PASS two dimensions, duplicate position, pending save and cleanup");
 }
 static void rope()throws Exception{
    RopeStrandHolderBehavior r=new RopeStrandHolderBehavior();
    UUID a=UUID.randomUUID(),b=UUID.randomUUID();
    r.attachedRopeID=a;r.strandOwner=true;
    r.receiveClientStrand(1,List.of(),a,null,null);
    r.receiveClientStrand(2,List.of(),b,null,null);
    expect(r.ownedClientStrand.id.equals(a));
    r.attachedRopeID=b;
    Method sync=r.getClass().getDeclaredMethod("fe$sync",boolean.class);sync.setAccessible(true);
    sync.invoke(r,true);expect(r.ownedClientStrand.id.equals(b));
    r.receiveClientStrand(3,List.of(),a,null,null);
    expect(r.ownedClientStrand.id.equals(b));
    r.attachedRopeID=null;sync.invoke(r,true);expect(r.ownedClientStrand==null);
    System.out.println("PASS early, replacement, stale and detached rope");
 }
 static class Sample extends Balloon {
    int number;
    Sample(int id,int x,int z,int width){number=id;bounds.minX=x;bounds.minZ=z;bounds.maxX=x+width;bounds.maxZ=z+width;}
    public void merge(Balloon b){
        bounds.minX=Math.min(bounds.minX,b.bounds.minX);bounds.maxX=Math.max(bounds.maxX,b.bounds.maxX);
        bounds.minZ=Math.min(bounds.minZ,b.bounds.minZ);bounds.maxZ=Math.max(bounds.maxZ,b.bounds.maxZ);
    }
 }
 static void balloons()throws Exception{
    Random rng=new Random(33);
    for(int round=0;round<500;round++){
        BalloonMap test=new BalloonMap();
        List<Balloon> ref=new ArrayList<>();
        int n=rng.nextInt(80);
        for(int i=0;i<n;i++){
            int x=rng.nextInt(-200,200),z=rng.nextInt(-200,200),w=round%50==0?600:rng.nextInt(34);
            ref.add(new Sample(i,x,z,w));test.testList.add(new Sample(i,x,z,w));
        }
        Iterator<Balloon> it=ref.iterator();
        while(it.hasNext()){
            Balloon a=it.next();
            for(Balloon b:ref)if(a!=b && a.bounds.intersects(b.bounds)){
                b.merge(a);it.remove();break;
            }
        }
        invoke(test,"mergeBalloons");
        expect(test.testList.size()==ref.size());
        for(int i=0;i<ref.size();i++)expect(((Sample)ref.get(i)).number==((Sample)test.testList.get(i)).number);
    }
    BalloonMap m=new BalloonMap();ServerBalloon b=new ServerBalloon();
    m.testList.add(b);invoke(m,"fe$dirty");invoke(m,"fe$dirty");expect(m.marks==1);
    LiftingGasData d=new LiftingGasData();b.gasAmounts.put("test",d);invoke(m,"fe$dirty");
    d.nudge=2;invoke(m,"fe$dirty");invoke(m,"fe$dirty");expect(m.marks==3);
    m.testList.clear();invoke(m,"fe$dirty");expect(m.marks==4);
    System.out.println("PASS 500 spatial comparisons with original scan, gas change and removal");
 }
 public static void main(String[] args)throws Exception{inventory();levels();rope();balloons();}
}
