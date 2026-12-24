package dev.simulated_team.simulated.content.entities.diagram.screen;

import dev.engine_room.flywheel.lib.transform.PoseTransformStack;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.simulated_team.simulated.content.entities.diagram.DiagramConfig;
import dev.simulated_team.simulated.index.SimGUITextures;
import foundry.veil.api.client.render.VeilLevelPerspectiveRenderer;
import foundry.veil.api.client.render.framebuffer.AdvancedFbo;
import net.minecraft.class_1109;
import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector2d;
import org.joml.Vector2dc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class DiagramStickyNote extends DiagramButton {
   private static final SimGUITextures NOTE_TEXTURE = SimGUITextures.DIAGRAM_STICKY_NOTE;
   private static final int SUBLEVEL_RENDER_WIDTH_PIXELS = 88;
   private static final int SUBLEVEL_RENDER_HEIGHT_PIXELS = 88;
   private static final int SUBLEVEL_RENDER_X_OFFSET = 8;
   private static final int SUBLEVEL_RENDER_Y_OFFSET = 7;
   public static final int MAX_OFFSET = NOTE_TEXTURE.width;
   public static final int MIN_OFFSET = 9;
   private static final Vector3d NOTE_LOCAL_CAM_POS = new Vector3d();
   private static final Vector3d NOTE_CAMERA_POS = new Vector3d();
   private static final Matrix4f NOTE_PROJ_MAT = new Matrix4f();
   private static final Quaternionf NOTE_ORIENTATION = new Quaternionf();
   private DiagramScreen parent;
   private float lastOffset = 9.0F;
   private float currentOffset = 9.0F;
   private AdvancedFbo fbo;
   private AdvancedFbo outlineFbo;
   private AdvancedFbo finalFbo;
   private float renderTime = 0.0F;
   private final int renderXStart;

   public DiagramStickyNote(DiagramScreen parent, int diagramX, int diagramY, class_2561 message, Runnable onClick) {
      super(NOTE_TEXTURE, 0, diagramY + 5, message, onClick);
      this.renderXStart = diagramX + SimGUITextures.DIAGRAM.width - NOTE_TEXTURE.width + 9;
      this.method_46421(this.renderXStart);
      this.parent = parent;
   }

   public void tick() {
      this.lastOffset = this.currentOffset;
      float target = 9.0F;
      if (this.field_22763) {
         target = MAX_OFFSET - 8;
      }

      this.currentOffset = class_3532.method_16439(0.4F, this.currentOffset, target);
      this.method_46421((int)(this.renderXStart + this.currentOffset));
   }

   private float lerpedOffset(float pt) {
      return class_3532.method_16439(pt, this.lastOffset, this.currentOffset);
   }

   public void activate() {
      if (!this.field_22763) {
         class_310.method_1551().method_1483().method_4873(class_1109.method_4758(class_3417.field_17481, 1.0F));
         this.field_22763 = true;
      }
   }

   public void deactivate() {
      this.field_22763 = false;
   }

   public void create(DiagramConfig.NoteConfigs noteConfigs) {
      this.fbo = AdvancedFbo.withSize(88, 88).addColorTextureBuffer().setDepthTextureBuffer().build(true);
      this.outlineFbo = AdvancedFbo.withSize(88, 88).addColorTextureBuffer().build(true);
      this.finalFbo = AdvancedFbo.withSize(88, 88).addColorTextureBuffer().build(true);
      this.field_22763 = noteConfigs.isActive();
      this.updateOrientation();
      if (this.field_22763) {
         this.currentOffset = MAX_OFFSET - 8;
         this.lastOffset = this.currentOffset;
      }

      this.field_22764 = true;
   }

   public void free() {
      this.deactivate();
      NOTE_ORIENTATION.set(0.0F, 0.0F, 0.0F, 0.0F);
      if (this.fbo != null) {
         this.fbo.free();
         this.fbo = null;
         this.outlineFbo.free();
         this.outlineFbo = null;
         this.finalFbo.free();
         this.finalFbo = null;
      }

      this.parent = null;
   }

   public void updateCurrentScope(Vector2dc start, Vector2dc end, Vector3dc localPosition, Matrix4fc projMatrix) {
      this.updateOrientation();
      int width = DiagramScreen.DIAGRAM_TEXTURE.width;
      int height = DiagramScreen.DIAGRAM_TEXTURE.height;
      Vector3d startPlotSpace = DiagramScreen.getPlotCoords(start, NOTE_ORIENTATION, localPosition, projMatrix, width, height);
      Vector3d endPlotSpace = DiagramScreen.getPlotCoords(end, NOTE_ORIENTATION, localPosition, projMatrix, width, height);
      this.parent
         .config
         .getNoteConfigs()
         .getNoteScope()
         .set(startPlotSpace.x, startPlotSpace.y, startPlotSpace.z, endPlotSpace.x, endPlotSpace.y, endPlotSpace.z);
   }

   public void handleInternalUpdate(Vector2d magnifyingTarget, Vector2d inverseTarget) {
      magnifyingTarget.sub(this.getSublevelRenderX(), this.getSublevelRenderY());
      inverseTarget.sub(this.getSublevelRenderX(), this.getSublevelRenderY());
      int width = 88;
      int height = 88;
      Vector3d startPlotSpace = DiagramScreen.getPlotCoords(magnifyingTarget, NOTE_ORIENTATION, NOTE_LOCAL_CAM_POS, NOTE_PROJ_MAT, 88, 88);
      Vector3d endPlotSpace = DiagramScreen.getPlotCoords(inverseTarget, NOTE_ORIENTATION, NOTE_LOCAL_CAM_POS, NOTE_PROJ_MAT, 88, 88);
      this.parent
         .config
         .getNoteConfigs()
         .getNoteScope()
         .set(startPlotSpace.x, startPlotSpace.y, startPlotSpace.z, endPlotSpace.x, endPlotSpace.y, endPlotSpace.z);
   }

   private void updateOrientation() {
      this.renderTime = 100.0F;
      NOTE_ORIENTATION.identity()
         .rotateY((float)Math.toRadians(this.parent.config.getNoteConfigs().getNoteYaw()))
         .rotateX((float)Math.toRadians(this.parent.config.getNoteConfigs().getNotePitch()));
   }

   public boolean contains(double x, double y) {
      if (!this.field_22763) {
         return false;
      } else {
         x -= this.getSublevelRenderX();
         y -= this.getSublevelRenderY();
         return x > 0.0 && x < 88.0 && y > 0.0 && y < 88.0;
      }
   }

   public Vector2d clamp(Vector2d dest) {
      float minX = this.getSublevelRenderX();
      float minY = this.getSublevelRenderY();
      dest.max(new Vector2d(minX, minY));
      dest.min(new Vector2d(minX + 88.0F, minY + 88.0F));
      return dest;
   }

   private float getSublevelRenderX() {
      return this.renderXStart + this.currentOffset + 8.0F;
   }

   private float getSublevelRenderY() {
      return this.method_46427() + 7;
   }

   @Override
   protected void method_48579(class_332 guiGraphics, int mouseX, int mouseY, float partialTicks) {
      class_4587 ps = guiGraphics.method_51448();
      ps.method_22903();
      float currentX = this.renderXStart + this.lerpedOffset(partialTicks);
      int currentY = this.method_46427();
      ps.method_46416(currentX, currentY, 0.0F);
      SimGUITextures.DIAGRAM_STICKY_NOTE.render(guiGraphics, 0, 0);
      if (this.field_22763) {
         ps.method_22903();
         ps.method_46416(8.0F, 7.0F, 0.0F);
         if (!VeilLevelPerspectiveRenderer.isRenderingPerspective() && this.fbo != null) {
            this.populateFBO(partialTicks);
            DiagramScreen.renderFBO(guiGraphics, this.finalFbo, 88, 88);
         }

         this.parent.renderArrows(guiGraphics, mouseX, mouseY, (int)currentX + 8, currentY + 7, NOTE_ORIENTATION, NOTE_LOCAL_CAM_POS, NOTE_PROJ_MAT, 88, 88);
         class_4598 bufferSource = guiGraphics.method_51450();
         bufferSource.method_22993();
         this.renderCustomCOM(guiGraphics, ps);
         ps.method_22909();
      }

      ps.method_22909();
   }

   public void populateFBO(float partialTicks) {
      if (this.renderTime >= 1.6666666F) {
         this.renderTime = 0.0F;
         float zNear = 0.1F;
         LevelPlot plot = this.parent.subLevel.getPlot();
         BoundingBox3ic plotBounds = plot.getBoundingBox();
         float maxDistance = Math.max(
               Math.max(plotBounds.maxX() - plotBounds.minX(), plotBounds.maxY() - plotBounds.minY()), plotBounds.maxZ() - plotBounds.minZ()
            )
            + 1;
         BoundingBox3ic scopeBounds = new BoundingBox3i(this.parent.config.getNoteConfigs().getNoteScope());
         float radius = Math.max(
               Math.max(scopeBounds.maxX() - scopeBounds.minX(), scopeBounds.maxY() - scopeBounds.minY()), scopeBounds.maxZ() - scopeBounds.minZ()
            )
            + 1;
         radius *= 0.55F;
         radius = Math.max(radius, 1.0F);
         Vector3d plotBoundsCenter = new Vector3d(
            (scopeBounds.minX() + scopeBounds.maxX() + 1) / 2.0,
            (scopeBounds.minY() + scopeBounds.maxY() + 1) / 2.0,
            (scopeBounds.minZ() + scopeBounds.maxZ() + 1) / 2.0
         );
         float aspect = 1.0F;
         NOTE_PROJ_MAT.identity().ortho(-radius * 1.0F, radius * 1.0F, -radius, radius, 0.1F, maxDistance * 2.0F);
         NOTE_LOCAL_CAM_POS.set(plotBoundsCenter.add(NOTE_ORIENTATION.transform(new Vector3d(0.0, 0.0, maxDistance))));
         Pose3dc renderPose = this.parent.subLevel.renderPose(partialTicks);
         renderPose.transformPosition(NOTE_CAMERA_POS.set(NOTE_LOCAL_CAM_POS));
         DiagramScreen.draw(
            this.parent.subLevel,
            partialTicks,
            NOTE_ORIENTATION,
            NOTE_PROJ_MAT,
            NOTE_CAMERA_POS,
            88.0F,
            88.0F,
            this.fbo,
            this.outlineFbo,
            this.finalFbo,
            0.75F,
            1.15F,
            7235661,
            5854270
         );
      } else {
         this.renderTime = this.renderTime + class_310.method_1551().method_60646().method_60638();
      }
   }

   @Override
   public void method_25354(class_1144 handler) {
   }

   private void renderCustomCOM(class_332 guiGraphics, class_4587 stack) {
      if (this.parent.config.displayCenterOfMass()) {
         stack.method_22903();
         Vector3d centerOfMass = new Vector3d(this.parent.subLevel.logicalPose().rotationPoint());
         Vector2d screenCoords = DiagramScreen.getScreenCoords(centerOfMass, NOTE_ORIENTATION, NOTE_LOCAL_CAM_POS, NOTE_PROJ_MAT, 88, 88);
         SimGUITextures tex = SimGUITextures.DIAGRAM_ICON_COM_TINY;
         double comOffsetX = screenCoords.x - 8.0;
         double comOffsetY = screenCoords.y - 8.0;
         if (comOffsetY > 0.0 && comOffsetX > 0.0 && comOffsetY < 88.0 && comOffsetX < 88.0) {
            stack.method_22904(comOffsetX, comOffsetY, 0.0);
            guiGraphics.method_25291(tex.location, 0, 0, 5, tex.startX, tex.startY, tex.width, tex.height, tex.texWidth, tex.texHeight);
         } else {
            float centerX = 44.0F;
            float centerY = 44.0F;
            Vector2d target = new Vector2d(screenCoords.x() - 44.0, screenCoords.y - 44.0).normalize();
            ((PoseTransformStack)TransformStack.of(stack).translate(44.0F, 44.0F, 0.0F).rotate((float)Math.atan2(target.x, -target.y), class_2351.field_11051))
               .translate(-8.0F, -8.0F, 0.0F)
               .translate(0.0F, -40.0F, 0.0F);
            tex = SimGUITextures.DIAGRAM_ICON_COM_ARROW;
            guiGraphics.method_25291(tex.location, 0, 0, 5, tex.startX, tex.startY, tex.width, tex.height, tex.texWidth, tex.texHeight);
         }

         stack.method_22909();
      }
   }
}
