package dev.ryanhcode.offroad.content.blocks.borehead_bearing;

public interface BoreheadAttachedStorage {
   void attachBlockEntity(BoreheadBearingBlockEntity var1);

   void setInsertAllowed(boolean var1);

   void invokeUnstall();

   boolean hasItems();
}
