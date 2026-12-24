package net.fabricmc.fabric.api.transfer.v1.transaction;
public interface TransactionContext {
    enum Result { OK, ABORT;
        public boolean wasCommitted(){return this==OK;}
        public boolean wasAborted(){return this==ABORT;}
    }
    interface CloseCallback {void onClose(TransactionContext ctx,Result r);}
    interface OuterCloseCallback {void afterOuterClose(Result r);}
    void addCloseCallback(CloseCallback c);
    void addOuterCloseCallback(OuterCloseCallback c);
    int nestingDepth();
    Transaction getOpenTransaction(int depth);
}
