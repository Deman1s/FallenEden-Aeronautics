package dev.ryanhcode.offroad.service;

import com.simibubi.create.content.contraptions.MountedStorageManager;
import dev.ryanhcode.offroad.content.blocks.borehead_bearing.BoreheadAttachedStorage;
import dev.simulated_team.simulated.service.ServiceUtil;

public interface OffroadMountedStorageService {
   OffroadMountedStorageService INSTANCE = ServiceUtil.load(OffroadMountedStorageService.class);

   <T extends MountedStorageManager & BoreheadAttachedStorage> T getSidedBoreheadContraptionMountedStorage();
}
