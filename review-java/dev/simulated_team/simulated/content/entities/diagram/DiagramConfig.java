package dev.simulated_team.simulated.content.entities.diagram;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.simulated_team.simulated.util.SimCodecUtil;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.List;
import net.minecraft.class_2960;
import net.minecraft.class_9135;
import net.minecraft.class_9139;

public class DiagramConfig {
   public static final Codec<DiagramConfig> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
            Codec.list(class_2960.field_25139).fieldOf("enabled_force_groups").forGetter(DiagramConfig::enabledForceGroups),
            Codec.BOOL.fieldOf("display_center_of_mass").forGetter(DiagramConfig::displayCenterOfMass),
            Codec.BOOL.fieldOf("merge_forces").forGetter(DiagramConfig::mergeForces),
            Codec.DOUBLE.fieldOf("yaw").forGetter(DiagramConfig::yaw),
            Codec.DOUBLE.fieldOf("pitch").forGetter(DiagramConfig::pitch),
            DiagramConfig.NoteConfigs.NOTE_CONFIG_CODEC.fieldOf("note").forGetter(DiagramConfig::getNoteConfigs)
         )
         .apply(instance, DiagramConfig::new)
   );
   public static final class_9139<ByteBuf, DiagramConfig> STREAM_CODEC = class_9139.method_58025(
      class_2960.field_48267.method_56433(class_9135.method_56363()),
      DiagramConfig::enabledForceGroups,
      class_9135.field_48547,
      DiagramConfig::displayCenterOfMass,
      class_9135.field_48547,
      DiagramConfig::mergeForces,
      class_9135.field_48553,
      DiagramConfig::yaw,
      class_9135.field_48553,
      DiagramConfig::pitch,
      DiagramConfig.NoteConfigs.NOTE_CONFIG_STREAM_CODEC,
      DiagramConfig::getNoteConfigs,
      DiagramConfig::new
   );
   private final List<class_2960> enabledForceGroups;
   private boolean displayCenterOfMass;
   private boolean mergeForces;
   private double yaw;
   private double pitch;
   private final DiagramConfig.NoteConfigs noteConfig;

   public static DiagramConfig makeDefault(DiagramEntity entity) {
      ObjectList<class_2960> enabledForceGroups = new ObjectArrayList();

      for (class_2960 groupId : ForceGroups.REGISTRY.method_10235()) {
         if (((ForceGroup)ForceGroups.REGISTRY.method_10223(groupId)).defaultDisplayed()) {
            enabledForceGroups.add(groupId);
         }
      }

      DiagramConfig.NoteConfigs noteConfig = new DiagramConfig.NoteConfigs(new BoundingBox3d(), -entity.method_36454(), entity.method_36455(), false);
      return new DiagramConfig(enabledForceGroups, false, false, -entity.method_36454(), entity.method_36455(), noteConfig);
   }

   public DiagramConfig(
      List<class_2960> enabledForceGroups, boolean displayCenterOfMass, boolean mergeForces, double yaw, double pitch, DiagramConfig.NoteConfigs noteConfig
   ) {
      this.enabledForceGroups = enabledForceGroups;
      this.displayCenterOfMass = displayCenterOfMass;
      this.mergeForces = mergeForces;
      this.yaw = yaw;
      this.pitch = pitch;
      this.noteConfig = noteConfig;
   }

   public List<class_2960> enabledForceGroups() {
      return this.enabledForceGroups;
   }

   public boolean displayCenterOfMass() {
      return this.displayCenterOfMass;
   }

   public boolean mergeForces() {
      return this.mergeForces;
   }

   public double yaw() {
      return this.yaw;
   }

   public double pitch() {
      return this.pitch;
   }

   public void setDisplayCenterOfMass(boolean displayCenterOfMass) {
      this.displayCenterOfMass = displayCenterOfMass;
   }

   public void setMergeForces(boolean mergeForces) {
      this.mergeForces = mergeForces;
   }

   public void setYaw(double yaw) {
      this.yaw = yaw;
   }

   public void setPitch(double pitch) {
      this.pitch = pitch;
   }

   public DiagramConfig.NoteConfigs getNoteConfigs() {
      return this.noteConfig;
   }

   public static final class NoteConfigs {
      public static final Codec<DiagramConfig.NoteConfigs> NOTE_CONFIG_CODEC = RecordCodecBuilder.create(
         i -> i.group(
               BoundingBox3d.CODEC.fieldOf("note_scope").forGetter(DiagramConfig.NoteConfigs::getNoteScope),
               Codec.DOUBLE.fieldOf("note_yaw").forGetter(DiagramConfig.NoteConfigs::getNoteYaw),
               Codec.DOUBLE.fieldOf("note_pitch").forGetter(DiagramConfig.NoteConfigs::getNotePitch),
               Codec.BOOL.fieldOf("note_active").forGetter(DiagramConfig.NoteConfigs::isActive)
            )
            .apply(i, DiagramConfig.NoteConfigs::new)
      );
      public static final class_9139<ByteBuf, DiagramConfig.NoteConfigs> NOTE_CONFIG_STREAM_CODEC = class_9139.method_56905(
         SimCodecUtil.BOUNDING_BOX_3D_STREAM_CODEC,
         DiagramConfig.NoteConfigs::getNoteScope,
         class_9135.field_48553,
         DiagramConfig.NoteConfigs::getNoteYaw,
         class_9135.field_48553,
         DiagramConfig.NoteConfigs::getNotePitch,
         class_9135.field_48547,
         DiagramConfig.NoteConfigs::isActive,
         DiagramConfig.NoteConfigs::new
      );
      private final BoundingBox3d noteScope;
      private double noteYaw;
      private double notePitch;
      private boolean active;

      public NoteConfigs(BoundingBox3d noteScope, double noteYaw, double notePitch, boolean active) {
         this.noteScope = noteScope;
         this.noteYaw = noteYaw;
         this.notePitch = notePitch;
         this.active = active;
      }

      public BoundingBox3d getNoteScope() {
         return this.noteScope;
      }

      public double getNotePitch() {
         return this.notePitch;
      }

      public double getNoteYaw() {
         return this.noteYaw;
      }

      public boolean isActive() {
         return this.active;
      }

      public void setActive(boolean active) {
         this.active = active;
      }

      public void setNotePitch(double notePitch) {
         this.notePitch = notePitch;
      }

      public void setNoteYaw(double noteYaw) {
         this.noteYaw = noteYaw;
      }
   }
}
