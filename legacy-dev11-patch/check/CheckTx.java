import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import falleneden.aero.CommitBridge;
public class CheckTx implements Transaction {
    CheckTx[] levels;
    int depth;
    CloseCallback close;
    OuterCloseCallback outer;
    public void addCloseCallback(CloseCallback c){close=c;}
    public void addOuterCloseCallback(OuterCloseCallback c){levels[0].outer=c;}
    public int nestingDepth(){return depth;}
    public Transaction getOpenTransaction(int i){return levels[i];}
    public static void main(String[] args){
        for(int mask=0;mask<8;mask++){
            CheckTx[] tx={new CheckTx(),new CheckTx(),new CheckTx()};
            for(int i=0;i<3;i++){tx[i].levels=tx;tx[i].depth=i;}
            int[] events={0};
            CommitBridge.onSuccess(tx[2],()->events[0]++);
            for(int i=2;i>=0;i--)tx[i].close.onClose(tx[i],(mask>>i&1)==0?Result.OK:Result.ABORT);
            tx[0].outer.afterOuterClose((mask&1)==0?Result.OK:Result.ABORT);
            if(events[0]!=(mask==0?1:0))throw new AssertionError();
        }
        System.out.println("PASS 8 commit/abort combinations using the JAR CommitBridge");
    }
}
