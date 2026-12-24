package falleneden.aero;

import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext.CloseCallback;

public final class CommitBridge {
   public static Runnable onSuccess(TransactionContext var0, Runnable var1) {
      boolean[] var2 = new boolean[1];
      CloseCallback var3 = (var1x, var2x) -> {
         if (var2x.wasAborted()) {
            var2[0] = true;
         }
      };
      var0.addCloseCallback(var3);

      for (int var4 = 0; var4 < var0.nestingDepth(); var4++) {
         var0.getOpenTransaction(var4).addCloseCallback(var3);
      }

      var0.addOuterCloseCallback(var2x -> {
         if (var2x.wasCommitted() && !var2[0]) {
            var1.run();
         }
      });
      return var1;
   }
}
