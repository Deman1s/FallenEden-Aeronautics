package dev.simulated_team.simulated.content.entities.diagram.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.foundation.gui.RemovedGuiUtils;
import dev.ryanhcode.sable.api.math.OrientedBoundingBox3d;
import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.ForceGroups;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup.PointForce;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.simulated_team.simulated.Simulated;
import dev.simulated_team.simulated.content.entities.diagram.DiagramConfig;
import dev.simulated_team.simulated.content.entities.diagram.DiagramEntity;
import dev.simulated_team.simulated.data.SimLang;
import dev.simulated_team.simulated.index.SimGUITextures;
import dev.simulated_team.simulated.index.SimResourceManagers;
import dev.simulated_team.simulated.network.packets.contraption_diagram.DiagramDataPacket;
import dev.simulated_team.simulated.network.packets.contraption_diagram.DiagramSaveConfigPacket;
import dev.simulated_team.simulated.network.packets.contraption_diagram.RequestDiagramDataPacket;
import dev.simulated_team.simulated.util.SimpleSubLevelGroupRenderer;
import foundry.veil.api.client.render.VeilLevelPerspectiveRenderer;
import foundry.veil.api.client.render.VeilRenderSystem;
import foundry.veil.api.client.render.framebuffer.AdvancedFbo;
import foundry.veil.api.client.render.post.PostPipeline;
import foundry.veil.api.client.render.post.PostProcessingManager;
import foundry.veil.api.client.render.post.PostPipeline.Context;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.createmod.catnip.gui.AbstractSimiScreen;
import net.createmod.catnip.lang.LangBuilder;
import net.createmod.catnip.theme.Color;
import net.minecraft.class_1109;
import net.minecraft.class_1921;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_4068;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5348;
import net.minecraft.class_5819;
import net.minecraft.class_757;
import net.minecraft.class_8710;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4597.class_4598;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector2d;
import org.joml.Vector2dc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class DiagramScreen extends AbstractSimiScreen {
   public static int UPDATE_REQUEST_INTERVAL = 10;
   public static final Color TEXT_COLOR = new Color(79, 82, 87);
   public static final Color BUTTON_COLOR = new Color(109, 113, 119);
   public static final Color DULL_BUTTON_COLOR = new Color(181, 177, 168);
   public static final Color BG_COLOR = new Color(247, 240, 221);
   private static final int TOOLTIP_LABEL_COLOR = -4025475;
   private static final int MIN_ARROW_SIZE_PX = 6;
   public static final float PAPER_SLIDE_SPEED = 0.4F;
   public static final float TAB_SLIDE_SPEED = 0.1F;
   public static final int MAX_PAPER_OFFSET = SimGUITextures.DIAGRAM_PAPER.width + 3;
   public static final int MIN_PAPER_OFFSET = 10;
   private static final Vector3d LOCAL_CAMERA_POSITION = new Vector3d();
   private static final Vector3d CAMERA_POSITION = new Vector3d();
   private static final Matrix4f PROJECTION_MAT = new Matrix4f();
   public static final Quaternionf LOCAL_ORIENTATION = new Quaternionf();
   private static final Vector2d MAGNIFYING_CENTER = new Vector2d();
   private static final Vector2d MAGNIFYING_MAX = new Vector2d();
   private static final Vector2d MAGNIFYING_MIN = new Vector2d();
   private static final int MIN_MAGNIFICATION_PIXELS = 3;
   public static final SimGUITextures DIAGRAM_TEXTURE = SimGUITextures.DIAGRAM;
   public static final float FPS = 12.0F;
   private final DiagramEntity diagram;
   public final ClientSubLevel subLevel;
   protected DiagramConfig config;
   private boolean configDirty = false;
   private final List<DiagramForceGroupToggle> forceToggleWidgets = new ObjectArrayList();
   private AdvancedFbo fbo;
   private AdvancedFbo outlineFbo;
   private AdvancedFbo finalFbo;
   private float renderTime = 12.0F;
   private boolean paperVisible = false;
   private float lastPaperOffset = 10.0F;
   private float paperOffset = 10.0F;
   private float lastTabOffset = 0.0F;
   private float tabOffset = 0.0F;
   public final List<class_5348> tooltipList = new ArrayList<>();
   @Nullable
   private DiagramDataPacket serverData = null;
   private float viewportRadius;
   private int ticksWithoutUpdate = 0;
   private DiagramButton turnUpButton;
   private DiagramButton turnDownButton;
   private DiagramButton mergeButton;
   private boolean magnifying = false;
   private DiagramStickyNote note;

   public DiagramScreen(DiagramEntity diagramEntity, ClientSubLevel subLevel) {
      this.diagram = diagramEntity;
      this.subLevel = subLevel;
   }

   public static void open(DiagramEntity diagramEntity, DiagramConfig config, SubLevel subLevel) {
      class_310 minecraft = class_310.method_1551();
      DiagramScreen screen = new DiagramScreen(diagramEntity, (ClientSubLevel)subLevel);
      screen.config = config;
      screen.updateViewportOrientation();
      minecraft.method_1507(screen);
      minecraft.method_1483().method_4873(class_1109.method_4758(class_3417.field_20671, 1.0F));
   }

   private void updateViewportOrientation() {
      this.renderTime = Float.MAX_VALUE;
      LOCAL_ORIENTATION.identity().rotateY((float)Math.toRadians(this.config.yaw())).rotateX((float)Math.toRadians(this.config.pitch()));
   }

   private void freeFramebuffers() {
      if (this.note != null) {
         this.note.free();
      }

      if (this.fbo != null) {
         this.fbo.free();
         this.fbo = null;
         this.outlineFbo.free();
         this.outlineFbo = null;
         this.finalFbo.free();
         this.finalFbo = null;
      }
   }

   public void method_25419() {
      super.method_25419();
      this.freeFramebuffers();
   }

   protected void method_25426() {
      super.method_25426();
      this.freeFramebuffers();
      this.fbo = AdvancedFbo.withSize(DIAGRAM_TEXTURE.width, DIAGRAM_TEXTURE.height).addColorTextureBuffer().setDepthTextureBuffer().build(true);
      this.outlineFbo = AdvancedFbo.withSize(DIAGRAM_TEXTURE.width, DIAGRAM_TEXTURE.height).addColorTextureBuffer().build(true);
      this.finalFbo = AdvancedFbo.withSize(DIAGRAM_TEXTURE.width, DIAGRAM_TEXTURE.height).addColorTextureBuffer().build(true);
      int diagramX = this.field_22789 / 2 - DIAGRAM_TEXTURE.width / 2;
      int diagramY = this.field_22790 / 2 - DIAGRAM_TEXTURE.height / 2;
      this.note = new DiagramStickyNote(this, diagramX, diagramY, class_2561.method_43473(), () -> {});
      this.note.create(this.config.getNoteConfigs());
      if (this.subLevel.isRemoved()) {
         this.method_25419();
      } else {
         this.renderContents(this.subLevel, 0.0F);

         for (int i = 0; i < 1; i++) {
            this.addGreebles(diagramX, diagramY);
         }

         DiagramButton forceButton = new DiagramButton(SimGUITextures.DIAGRAM_ICON_FORCES, diagramX + 9, diagramY + 9, class_2561.method_43473(), () -> {
            this.paperVisible = !this.paperVisible;
            this.field_22787.method_1483().method_4873(class_1109.method_4758(class_3417.field_17481, 1.0F));
         }).setDiagramTooltip(() -> SimLang.translate("contraption_diagram.toggle_paper").component());
         this.mergeButton = new DiagramButton(this.getMergeIcon(), diagramX + 9, diagramY + 9 + 20, class_2561.method_43473(), () -> {
               this.config.setMergeForces(!this.config.mergeForces());
               this.mergeButton.setTexture(this.getMergeIcon());
               this.setConfigDirty();
            })
            .setDiagramTooltip(
               () -> SimLang.translate("contraption_diagram.merge_forces")
                  .color(-4025475)
                  .add(SimLang.translate(this.config.mergeForces() ? "contraption_diagram.merged" : "contraption_diagram.unmerged").color(-1))
                  .component()
            );
         DiagramButton centerOfMassButton = new DiagramButton(
               SimGUITextures.DIAGRAM_ICON_COM_TOGGLE, diagramX + 9, diagramY + 9 + 40, class_2561.method_43473(), () -> {
                  this.config.setDisplayCenterOfMass(!this.config.displayCenterOfMass());
                  this.setConfigDirty();
               }
            )
            .setDiagramTooltip(
               () -> SimLang.translate("contraption_diagram.center_of_mass")
                  .color(-4025475)
                  .add(SimLang.translate(this.config.displayCenterOfMass() ? "contraption_diagram.shown" : "contraption_diagram.hidden").color(-1))
                  .component()
            );
         DiagramButton massButton = new DiagramButton(SimGUITextures.DIAGRAM_ICON_MASS, diagramX + 9, diagramY + 9 + 60, class_2561.method_43473(), () -> {})
            .setDiagramTooltip(
               () -> {
                  String massString = this.serverData != null ? String.format("%,.2f", this.serverData.mass()) : "---";
                  return SimLang.translate("contraption_diagram.total_mass")
                     .color(-4025475)
                     .add(SimLang.translate("contraption_diagram.mass", massString).color(-1))
                     .component();
               }
            );
         massButton.field_22763 = false;
         this.method_37063(forceButton);
         this.method_37063(centerOfMassButton);
         this.method_37063(massButton);
         this.method_37063(this.mergeButton);
         this.addRotationGizmo(diagramX, diagramY);
         this.addForceToggleWidgets(diagramX, diagramY);
         this.method_25429(this.note);
      }
   }

   private void addRotationGizmo(int diagramX, int diagramY) {
      this.turnUpButton = new DiagramButton(
         SimGUITextures.DIAGRAM_ICON_TURN_UP, diagramX + 236, diagramY + 8, class_2561.method_43473(), () -> this.rotateDiagram(0, -1)
      );
      this.turnDownButton = new DiagramButton(
         SimGUITextures.DIAGRAM_ICON_TURN_DOWN, diagramX + 236, diagramY + 8 + 14, class_2561.method_43473(), () -> this.rotateDiagram(0, 1)
      );
      DiagramButton turnLeftButton = new DiagramButton(
         SimGUITextures.DIAGRAM_ICON_TURN_LEFT, diagramX + 228, diagramY + 12, class_2561.method_43473(), () -> this.rotateDiagram(1, 0)
      );
      DiagramButton turnRightButton = new DiagramButton(
         SimGUITextures.DIAGRAM_ICON_TURN_RIGHT, diagramX + 243, diagramY + 12, class_2561.method_43473(), () -> this.rotateDiagram(-1, 0)
      );
      this.method_37063(this.turnUpButton);
      this.method_37063(this.turnDownButton);
      this.method_37063(turnLeftButton);
      this.method_37063(turnRightButton);
   }

   private void rotateDiagram(int yawSteps, int pitchSteps) {
      if (this.config.pitch() > 45.0) {
         yawSteps = -yawSteps;
      }

      this.config.setYaw(this.config.yaw() + yawSteps * 90.0F);
      this.config.setPitch(class_3532.method_15350(this.config.pitch() + pitchSteps * 90.0F, -90.0, 90.0));
      this.field_22787.method_1483().method_4873(class_1109.method_4758(class_3417.field_20671, 1.0F));
      this.updateViewportOrientation();
      this.setConfigDirty();
   }

   private void addForceToggleWidgets(int diagramX, int diagramY) {
      Iterable<ForceGroup> forceGroups = ForceGroups.REGISTRY;
      this.forceToggleWidgets.clear();
      int i = 0;

      for (ForceGroup forceGroup : forceGroups) {
         int yOffset = 11 * (i + 1) - 1;
         int xOffset = -MAX_PAPER_OFFSET - 6;
         DiagramForceGroupToggle widget = new DiagramForceGroupToggle(this, forceGroup, diagramX + xOffset, diagramY + yOffset);
         this.method_25429(widget);
         this.forceToggleWidgets.add(widget);
         i++;
      }
   }

   private HashMap<class_2960, class_3545<Greeble, ArrayList<Greeble.TextureSlice>>> genGreebleSet(class_5819 random) {
      HashMap<class_2960, class_3545<Greeble, ArrayList<Greeble.TextureSlice>>> greebleSet = new HashMap<>();

      for (Entry<class_2960, Greeble> entry : SimResourceManagers.GREEBLE.entrySet()) {
         greebleSet.put(entry.getKey(), new class_3545(entry.getValue(), entry.getValue().shuffled()));
      }

      return greebleSet;
   }

   private class_2960 randomGreeble(class_5819 random) {
      float weightSum = 0.0F;

      for (Greeble greeble : SimResourceManagers.GREEBLE.entries()) {
         weightSum += greeble.weight();
      }

      float weight = random.method_43057() * weightSum;

      for (Entry<class_2960, Greeble> greeble : SimResourceManagers.GREEBLE.entrySet()) {
         weight -= greeble.getValue().weight();
         if (weight <= 0.0F) {
            return greeble.getKey();
         }
      }

      throw new RuntimeException();
   }

   private void addGreebles(int diagramX, int diagramY) {
      class_5819 random = this.subLevel.getLevel().method_8409();
      HashMap<class_2960, class_3545<Greeble, ArrayList<Greeble.TextureSlice>>> greebleSet = this.genGreebleSet(random);
      List<class_238> placed = new ObjectArrayList();
      placed.add(new class_238(0.0, 0.0, 0.0, 26.0, 66.0, 1.0));
      placed.add(new class_238(227.0, 8.0, 0.0, 250.0, 28.0, 1.0));
      int padding = 10;
      int greebles = 8;
      this.finalFbo.bindRead();

      for (int i = 0; i < 8; i++) {
         class_2960 greebleID = this.randomGreeble(random);
         Greeble greeble = SimResourceManagers.GREEBLE.get(greebleID);
         ArrayList<Greeble.TextureSlice> slices = (ArrayList<Greeble.TextureSlice>)greebleSet.get(greebleID).method_15441();
         if (!slices.isEmpty()) {
            Greeble.TextureSlice slice = slices.removeFirst();
            int x = random.method_43051(10, DIAGRAM_TEXTURE.width - slice.width() - 10);
            int y = random.method_43051(10, DIAGRAM_TEXTURE.height - slice.height() - 10);
            class_238 box = new class_238(x, y, 0.0, x + slice.width(), y + slice.height(), 1.0);
            boolean intersects = false;

            for (class_238 aabb : placed) {
               if (box.method_994(aabb)) {
                  intersects = true;
                  break;
               }
            }

            if (!intersects && !this.aabbInFramebuffer(box)) {
               placed.add(box);
               this.method_37060(new DiagramScreen.GreebleRenderable(x + diagramX, y + diagramY, greeble.width(), greeble.height(), greeble.texture(), slice));
            }
         }
      }

      AdvancedFbo.unbind();
   }

   private boolean aabbInFramebuffer(class_238 aabb) {
      int minX = (int)aabb.field_1323;
      int minY = (int)(DIAGRAM_TEXTURE.height - aabb.field_1322);
      int maxX = (int)aabb.field_1320;
      int maxY = (int)(DIAGRAM_TEXTURE.height - aabb.field_1325);
      int width = Math.abs(maxX - minX);
      int height = Math.abs(maxY - minY);
      int length = width * height;
      int[] buffer = new int[length];
      GL11.glReadPixels(minX, minY - height, width, height, 6408, 5121, buffer);

      for (int i = 0; i < length; i++) {
         int color = buffer[i] >> 24;
         if (color != 0) {
            return true;
         }
      }

      return false;
   }

   private void renderContents(SubLevel subLevel, float partialTicks) {
      if (!VeilLevelPerspectiveRenderer.isRenderingPerspective()) {
         class_310 minecraft = class_310.method_1551();
         if (this.renderTime >= 1.6666666F) {
            this.renderTime = 0.0F;
            if (this.fbo != null) {
               float zNear = 0.1F;
               LevelPlot plot = subLevel.getPlot();
               BoundingBox3ic plotBounds = plot.getBoundingBox();
               float radius = Math.max(
                     Math.max(plotBounds.maxX() - plotBounds.minX(), plotBounds.maxY() - plotBounds.minY()), plotBounds.maxZ() - plotBounds.minZ()
                  )
                  + 1;
               radius *= 0.55F;
               radius = Math.max(radius, 2.0F);
               this.viewportRadius = radius;
               Vector3d plotBoundsCenter = new Vector3d(
                  (plotBounds.minX() + plotBounds.maxX() + 1) / 2.0,
                  (plotBounds.minY() + plotBounds.maxY() + 1) / 2.0,
                  (plotBounds.minZ() + plotBounds.maxZ() + 1) / 2.0
               );
               float aspect = (float)DIAGRAM_TEXTURE.width / DIAGRAM_TEXTURE.height;
               PROJECTION_MAT.identity().ortho(-radius * aspect, radius * aspect, -radius, radius, 0.1F, radius * 2.0F);
               LOCAL_CAMERA_POSITION.set(plotBoundsCenter.add(LOCAL_ORIENTATION.transform(new Vector3d(0.0, 0.0, radius))));
               Pose3dc renderPose = ((ClientSubLevel)subLevel).renderPose(partialTicks);
               renderPose.transformPosition(CAMERA_POSITION.set(LOCAL_CAMERA_POSITION));
               draw(
                  subLevel,
                  partialTicks,
                  LOCAL_ORIENTATION,
                  PROJECTION_MAT,
                  CAMERA_POSITION,
                  DIAGRAM_TEXTURE.width,
                  DIAGRAM_TEXTURE.height,
                  this.fbo,
                  this.outlineFbo,
                  this.finalFbo,
                  0.25F,
                  1.0F,
                  3026994,
                  6908261
               );
            }
         } else {
            this.renderTime = this.renderTime + minecraft.method_60646().method_60638();
         }
      }
   }

   public static void draw(
      SubLevel subLevel,
      float partialTicks,
      Quaternionf localOrientation,
      Matrix4f projMatrix,
      Vector3d cameraPos,
      float inWidth,
      float inHeight,
      AdvancedFbo fbo,
      AdvancedFbo outlineFbo,
      AdvancedFbo finalFbo,
      float paletteOffset,
      float fadeScale,
      int lineColor,
      int lineShadowColor
   ) {
      fbo.bind(true);
      fbo.clear();
      Pose3dc renderPose = ((ClientSubLevel)subLevel).renderPose(partialTicks);
      Quaternionf orientation = new Quaternionf(renderPose.orientation()).conjugate();
      orientation.premul(localOrientation.conjugate(new Quaternionf()));
      SimpleSubLevelGroupRenderer.renderChain(subLevel, fbo, new Matrix4f(), projMatrix, cameraPos, orientation, partialTicks);
      PostProcessingManager manager = VeilRenderSystem.renderer().getPostProcessingManager();
      PostPipeline pipeline = manager.getPipeline(Simulated.path("diagram"));
      if (pipeline != null) {
         Color LINE_SHADOW_COLOR = new Color(lineShadowColor);
         Color LINE_COLOR = new Color(lineColor);
         pipeline.getUniformSafe("LineColor").setVector(LINE_COLOR.getRed() / 255.0F, LINE_COLOR.getGreen() / 255.0F, LINE_COLOR.getBlue() / 255.0F, 1.0F);
         pipeline.getUniformSafe("LineShadowColor")
            .setVector(LINE_SHADOW_COLOR.getRed() / 255.0F, LINE_SHADOW_COLOR.getGreen() / 255.0F, LINE_SHADOW_COLOR.getBlue() / 255.0F, 1.0F);
         pipeline.getUniformSafe("InSize").setVector(inWidth, inHeight);
         pipeline.getUniformSafe("PaletteOffset").setFloat(paletteOffset);
         pipeline.getUniformSafe("FadeScale").setFloat(fadeScale);
      }

      Context context = manager.getPostPipelineContext();
      context.setFramebuffer(Simulated.path("diagram"), fbo);
      context.setFramebuffer(Simulated.path("diagram_outlined"), outlineFbo);
      context.setFramebuffer(Simulated.path("diagram_final"), finalFbo);
      manager.runPipeline(pipeline, false);
   }

   protected void renderWindowBackground(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      graphics.method_51737(0, 0, this.field_22789, this.field_22790, -10, 1342177279);
   }

   public void method_25393() {
      super.method_25393();
      if (!this.subLevel.isRemoved() && !this.diagram.method_31481()) {
         if (this.configDirty) {
            VeilPacketManager.server().sendPacket(new class_8710[]{new DiagramSaveConfigPacket(this.diagram.method_5628(), this.config)});
            this.configDirty = false;
         }

         if (this.ticksWithoutUpdate++ > UPDATE_REQUEST_INTERVAL) {
            this.ticksWithoutUpdate = 0;
            VeilPacketManager.server().sendPacket(new class_8710[]{new RequestDiagramDataPacket(this.subLevel.getUniqueId())});
         }

         this.lastPaperOffset = this.paperOffset;
         this.paperOffset = class_3532.method_16439(0.4F, this.paperOffset, this.paperVisible ? MAX_PAPER_OFFSET : 10.0F);
         this.lastTabOffset = this.tabOffset;
         this.tabOffset = class_3532.method_16439(this.paperVisible ? 0.4F : 0.1F, this.tabOffset, this.paperVisible ? 1.0F : 0.0F);
         this.note.tick();
      } else {
         this.method_25419();
      }
   }

   public boolean method_25402(double mouseX, double mouseY, int button) {
      boolean widgetPress = super.method_25402(mouseX, mouseY, button);
      boolean withinNote = this.note.contains(mouseX, mouseY);
      if (withinNote || !widgetPress && this.contains(mouseX, mouseY)) {
         MAGNIFYING_CENTER.set(mouseX, mouseY);
      }

      return widgetPress;
   }

   public boolean method_25406(double mouseX, double mouseY, int button) {
      boolean parent = super.method_25406(mouseX, mouseY, button);
      this.updateNote(mouseX, mouseY, parent);
      MAGNIFYING_CENTER.set(0.0, 0.0);
      MAGNIFYING_MAX.set(0.0, 0.0);
      return parent;
   }

   private void updateNote(double mouseX, double mouseY, boolean widgetRelease) {
      if (!(MAGNIFYING_CENTER.distanceSquared(MAGNIFYING_MAX) < 9.0)) {
         this.updateMagnificationBox(mouseX, mouseY);
         if (this.note.contains(MAGNIFYING_CENTER.x, MAGNIFYING_CENTER.y)) {
            if (this.pointsWithinNote(MAGNIFYING_MAX, MAGNIFYING_MIN)) {
               this.note.handleInternalUpdate(MAGNIFYING_MAX, MAGNIFYING_MIN);
               this.field_22787.method_1483().method_4873(class_1109.method_4758(class_3417.field_20671, 1.0F));
            }
         } else if (this.pointsWithinDiagram(MAGNIFYING_MAX, MAGNIFYING_MIN) && !widgetRelease) {
            int diagramX = this.field_22789 / 2 - DIAGRAM_TEXTURE.width / 2;
            int diagramY = this.field_22790 / 2 - DIAGRAM_TEXTURE.height / 2;
            this.config.getNoteConfigs().setNoteYaw(this.config.yaw());
            this.config.getNoteConfigs().setNotePitch(this.config.pitch());
            this.config.getNoteConfigs().setActive(true);
            this.note
               .updateCurrentScope(
                  MAGNIFYING_MAX.sub(diagramX, diagramY, new Vector2d()),
                  MAGNIFYING_MIN.sub(diagramX, diagramY, new Vector2d()),
                  LOCAL_CAMERA_POSITION,
                  PROJECTION_MAT
               );
            this.note.activate();
            this.setConfigDirty();
            this.magnifying = false;
            this.field_22787.method_1483().method_4873(class_1109.method_4758(class_3417.field_20671, 1.0F));
         }
      }
   }

   private void updateMagnificationBox(double mouseX, double mouseY) {
      MAGNIFYING_MAX.set(mouseX, mouseY);
      MAGNIFYING_MAX.sub(MAGNIFYING_CENTER);
      MAGNIFYING_MAX.absolute();
      double max = Math.max(MAGNIFYING_MAX.x, MAGNIFYING_MAX.y);
      MAGNIFYING_MAX.set(max, max);
      MAGNIFYING_MAX.negate(MAGNIFYING_MIN).add(MAGNIFYING_CENTER);
      MAGNIFYING_MAX.add(MAGNIFYING_CENTER);
   }

   protected void renderWindow(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      class_4587 ps = graphics.method_51448();
      if (!this.subLevel.isRemoved() && !this.diagram.method_31481()) {
         this.note.method_48579(graphics, mouseX, mouseY, partialTicks);
         this.renderContents(this.subLevel, partialTicks);
         if (this.turnDownButton != null && this.turnUpButton != null) {
            this.turnDownButton.field_22764 = this.turnDownButton.field_22763 = this.config.pitch() < 45.0;
            this.turnUpButton.field_22764 = this.turnUpButton.field_22763 = this.config.pitch() > -45.0;
         }

         ps.method_22903();

         for (DiagramForceGroupToggle widget : this.forceToggleWidgets) {
            widget.field_22763 = this.paperVisible;
            widget.updateForceState(this.serverData);
            widget.renderTab(graphics, mouseX, mouseY, partialTicks);
         }

         int diagramX = this.field_22789 / 2 - DIAGRAM_TEXTURE.width / 2;
         int diagramY = this.field_22790 / 2 - DIAGRAM_TEXTURE.height / 2;
         ps.method_22903();
         ps.method_46416(diagramX, diagramY, 0.0F);
         ps.method_46416(-this.getPaperOffset(partialTicks), 0.0F, 0.0F);
         SimGUITextures.DIAGRAM_PAPER.render(graphics, 0, 0);
         ps.method_22909();

         for (DiagramForceGroupToggle widget : this.forceToggleWidgets) {
            widget.method_25394(graphics, mouseX, mouseY, partialTicks);
         }

         ps.method_46416(diagramX, diagramY, 0.0F);
         DIAGRAM_TEXTURE.render(graphics, 0, 0);
         renderFBO(graphics, this.finalFbo, DIAGRAM_TEXTURE.width, DIAGRAM_TEXTURE.height);
         String text = this.subLevel.getName();
         ps.method_22903();
         ps.method_46416(0.0F, 0.0F, 1.0F);
         if (text != null && !text.isEmpty()) {
            int footerW = this.field_22793.method_1727(text);
            graphics.method_25294(
               DIAGRAM_TEXTURE.width - footerW - 7, DIAGRAM_TEXTURE.height - 5 - 9, DIAGRAM_TEXTURE.width - 4, DIAGRAM_TEXTURE.height - 3, BG_COLOR.getRGB()
            );
            graphics.method_51433(this.field_22793, text, DIAGRAM_TEXTURE.width - footerW - 5, DIAGRAM_TEXTURE.height - 3 - 9, TEXT_COLOR.getRGB(), false);
         }

         ps.method_22909();
         this.renderArrows(
            graphics,
            mouseX,
            mouseY,
            diagramX,
            diagramY,
            LOCAL_ORIENTATION,
            LOCAL_CAMERA_POSITION,
            PROJECTION_MAT,
            DIAGRAM_TEXTURE.width,
            DIAGRAM_TEXTURE.height
         );
         if (this.config.displayCenterOfMass()) {
            this.renderCenterOfMass(graphics);
         }

         ps.method_22909();
      } else {
         this.method_25419();
      }
   }

   protected void renderWindowForeground(class_332 graphics, int mouseX, int mouseY, float partialTicks) {
      class_4587 ps = graphics.method_51448();
      this.renderMagnificationHighlight(graphics, mouseX, mouseY, ps);
      if (!this.tooltipList.isEmpty()) {
         renderTooltip(graphics, mouseX, mouseY, this.tooltipList);
      }

      this.tooltipList.clear();
      super.renderWindowForeground(graphics, mouseX, mouseY, partialTicks);
   }

   private void renderMagnificationHighlight(class_332 graphics, int mouseX, int mouseY, class_4587 ps) {
      boolean initiallyWithinNote = this.note.contains(MAGNIFYING_CENTER.x, MAGNIFYING_CENTER.y);
      this.updateMagnificationBox(mouseX, mouseY);
      if (!(MAGNIFYING_CENTER.distanceSquared(MAGNIFYING_MAX) < 9.0) && (initiallyWithinNote || this.contains(MAGNIFYING_CENTER.x, MAGNIFYING_CENTER.y))) {
         ps.method_22903();
         ps.method_46416(0.0F, 0.0F, 1.0F);
         Vector2d min = new Vector2d(MAGNIFYING_MIN);
         Vector2d max = new Vector2d(MAGNIFYING_MAX);
         boolean valid = initiallyWithinNote
            ? this.note.contains(min.x, min.y) && this.note.contains(max.x, max.y)
            : this.contains(min.x, min.y) && this.contains(max.x, max.y);
         if (initiallyWithinNote) {
            this.note.clamp(min);
            this.note.clamp(max);
         } else {
            this.clamp(min);
            this.clamp(max);
         }

         double startX = min.x;
         double startY = min.y;
         double endX = max.x;
         double endY = max.y;
         int fillColor = valid ? 1090518268 : 1084926634;
         int color = valid ? -1862270977 : -1862292822;
         graphics.method_25294((int)startX, (int)startY, (int)endX, (int)endY, fillColor);
         graphics.method_25292((int)startX, (int)endX, (int)startY, color);
         graphics.method_25292((int)startX, (int)endX, (int)endY, color);
         graphics.method_25301((int)startX, (int)startY, (int)endY, color);
         graphics.method_25301((int)endX, (int)startY, (int)endY, color);
         ps.method_22909();
      }
   }

   public boolean pointsWithinNote(Vector2d target, Vector2d inverse) {
      return this.note.contains(target.x, target.y) && this.note.contains(inverse.x, inverse.y);
   }

   public boolean pointsWithinDiagram(Vector2d target, Vector2d inverse) {
      return this.contains(target.x, target.y) && this.contains(inverse.x, inverse.y);
   }

   public boolean contains(double x, double y) {
      x -= this.field_22789 / 2.0F - DIAGRAM_TEXTURE.width / 2.0F;
      y -= this.field_22790 / 2.0F - DIAGRAM_TEXTURE.height / 2.0F;
      return x > 0.0 && x < DIAGRAM_TEXTURE.width && y > 0.0 && y < DIAGRAM_TEXTURE.height;
   }

   public Vector2d clamp(Vector2d dest) {
      float minX = this.field_22789 / 2.0F - DIAGRAM_TEXTURE.width / 2.0F;
      float minY = this.field_22790 / 2.0F - DIAGRAM_TEXTURE.height / 2.0F;
      dest.max(new Vector2d(minX, minY));
      dest.min(new Vector2d(minX + DIAGRAM_TEXTURE.width - 1.0F, minY + DIAGRAM_TEXTURE.height - 1.0F));
      return dest;
   }

   public static void renderFBO(class_332 graphics, AdvancedFbo fbo, int width, int height) {
      int id = fbo.getColorTextureAttachment(0).method_4624();
      RenderSystem.setShaderTexture(0, id);
      RenderSystem.setShader(class_757::method_34543);
      RenderSystem.enableBlend();
      Matrix4f matrix4f = graphics.method_51448().method_23760().method_23761();
      class_287 bufferbuilder = class_289.method_1348().method_60827(class_5596.field_27382, class_290.field_1575);
      float x1 = 0.0F;
      float y1 = 0.0F;
      bufferbuilder.method_22918(matrix4f, 0.0F, 0.0F, 0.0F).method_22913(0.0F, 1.0F).method_39415(-1);
      bufferbuilder.method_22918(matrix4f, 0.0F, height, 0.0F).method_22913(0.0F, 0.0F).method_39415(-1);
      bufferbuilder.method_22918(matrix4f, width, height, 0.0F).method_22913(1.0F, 0.0F).method_39415(-1);
      bufferbuilder.method_22918(matrix4f, width, 0.0F, 0.0F).method_22913(1.0F, 1.0F).method_39415(-1);
      class_286.method_43433(bufferbuilder.method_60800());
      RenderSystem.disableBlend();
   }

   public void renderArrows(
      class_332 graphics,
      int mouseX,
      int mouseY,
      int areaOriginX,
      int areaOriginY,
      Quaternionfc orientation,
      Vector3dc cameraPos,
      Matrix4fc projMatrix,
      int areaWidth,
      int areaHeight
   ) {
      if (this.serverData != null) {
         double maxArrowLengthSquared = 0.0;
         Map<ForceGroup, List<ForceClusterFinder.Cluster>> clusters = new HashMap<>();

         for (class_2960 groupId : this.config.enabledForceGroups()) {
            ForceGroup group = (ForceGroup)ForceGroups.REGISTRY.method_10223(groupId);

            assert group != null;

            List<PointForce> forces = this.serverData.forces().get(group);
            if (forces != null) {
               List<ForceClusterFinder.Cluster> cluster = this.config.mergeForces()
                  ? ForceClusterFinder.getMergedClusters(forces)
                  : ForceClusterFinder.passThrough(forces);
               clusters.put(group, cluster);

               for (ForceClusterFinder.Cluster force : cluster) {
                  maxArrowLengthSquared = Math.max(maxArrowLengthSquared, force.force().lengthSquared());
               }
            }
         }

         for (class_2960 groupId : this.config.enabledForceGroups()) {
            ForceGroup groupx = (ForceGroup)ForceGroups.REGISTRY.method_10223(groupId);

            assert groupx != null;

            List<ForceClusterFinder.Cluster> cluster = clusters.get(groupx);
            if (cluster != null) {
               for (ForceClusterFinder.Cluster force : cluster) {
                  this.renderForceArrow(
                     graphics,
                     groupx,
                     force,
                     Math.sqrt(maxArrowLengthSquared),
                     mouseX - areaOriginX,
                     mouseY - areaOriginY,
                     this.tooltipList,
                     orientation,
                     cameraPos,
                     projMatrix,
                     areaWidth,
                     areaHeight
                  );
               }
            }
         }
      }
   }

   private void renderForceArrow(
      class_332 graphics,
      ForceGroup forceGroup,
      ForceClusterFinder.Cluster pointForce,
      double maxArrowLength,
      int mouseX,
      int mouseY,
      List<class_5348> tooltipLines,
      Quaternionfc orientation,
      Vector3dc cameraPos,
      Matrix4fc projMatrix,
      int areaWidth,
      int areaHeight
   ) {
      double forceMagnitude = pointForce.force().length();
      if (!(forceMagnitude <= 0.01) && this.viewportRadius != 0.0) {
         Vector3d globalFirstDir = pointForce.force().normalize(new Vector3d());
         Vector3d forceOffset = globalFirstDir.mul(Math.max(0.25, forceMagnitude / maxArrowLength) * this.viewportRadius * 0.5, new Vector3d());
         Vector2d originCoords = getScreenCoords(new Vector3d(pointForce.pos()), orientation, cameraPos, projMatrix, areaWidth, areaHeight);
         if (this.canDrawArrowAt((int)originCoords.x, (int)originCoords.y, areaWidth, areaHeight)) {
            Vector2d mousePos = new Vector2d(mouseX, mouseY);
            int color = 0xFF000000 | forceGroup.color();
            int shadowColor = -396578;
            double facingDot = orientation.transformInverse(globalFirstDir, new Vector3d()).dot(OrientedBoundingBox3d.FORWARD);
            if (Math.abs(facingDot) > 0.85) {
               class_4587 ps = graphics.method_51448();
               ps.method_22903();
               ps.method_22904(0.0, 0.0, 1.0);
               if (mousePos.sub(originCoords, new Vector2d()).lengthSquared() < 64.0) {
                  addForceArrowTooltip(forceGroup, pointForce.groupSize().getValue(), forceMagnitude, color, tooltipLines);
               }

               if (facingDot < 0.0) {
                  SimGUITextures.DIAGRAM_ICON_ARROW_IN_PAGE_SHADOW.render(graphics, (int)originCoords.x - 8, (int)originCoords.y - 8, new Color(-396578));
                  SimGUITextures.DIAGRAM_ICON_ARROW_IN_PAGE.render(graphics, (int)originCoords.x - 8, (int)originCoords.y - 8, new Color(color));
               } else {
                  SimGUITextures.DIAGRAM_ICON_ARROW_OUT_PAGE_SHADOW.render(graphics, (int)originCoords.x - 8, (int)originCoords.y - 8, new Color(-396578));
                  SimGUITextures.DIAGRAM_ICON_ARROW_OUT_PAGE.render(graphics, (int)originCoords.x - 8, (int)originCoords.y - 8, new Color(color));
               }

               ps.method_22909();
            } else {
               Vector2d resultCoords = getScreenCoords(
                  pointForce.pos().add(forceOffset, new Vector3d()), orientation, cameraPos, projMatrix, areaWidth, areaHeight
               );
               Vector2d arrowDir = resultCoords.sub(originCoords, new Vector2d());
               float arrowLength = (float)arrowDir.length();
               arrowDir.div(arrowLength);

               while (arrowLength > 0.0F && !this.canDrawArrowAt((int)resultCoords.x, (int)resultCoords.y, areaWidth, areaHeight)) {
                  resultCoords.fma(-3.0, arrowDir);
                  arrowLength -= 3.0F;
               }

               int x1 = (int)originCoords.x();
               int y1 = (int)originCoords.y();
               int x2 = (int)resultCoords.x();
               int y2 = (int)resultCoords.y();
               class_4598 bufferSource = graphics.method_51450();
               class_4588 builder = bufferSource.getBuffer(class_1921.method_51784());
               Matrix4f pose = graphics.method_51448().method_23760().method_23761();
               Vector2d arrowLeft = new Vector2d(-arrowDir.y(), arrowDir.x()).mul(4.0);
               Vector2d arrowRight = new Vector2d(arrowDir.y(), -arrowDir.x()).mul(4.0);
               float headLen = 6.0F;
               boolean drawArrow = originCoords.distanceSquared(resultCoords) > 36.0;
               double distanceAlongLine = mousePos.sub(originCoords, new Vector2d()).dot(arrowDir);
               distanceAlongLine = class_3532.method_15350(distanceAlongLine, 0.0, arrowLength);
               boolean displayTooltip = new Vector2d(originCoords).fma(distanceAlongLine, arrowDir).distance(mousePos) < 5.0;
               if (displayTooltip) {
                  addForceArrowTooltip(forceGroup, pointForce.groupSize().getValue(), forceMagnitude, color, tooltipLines);
               }

               int z = 1;
               int inflation = 3;
               builder.method_22918(pose, (float)x1 - inflation, (float)y1 - inflation, 1.0F).method_39415(-396578);
               builder.method_22918(pose, (float)x1 - inflation, y1 + 1.0F + inflation, 1.0F).method_39415(-396578);
               builder.method_22918(pose, x1 + 1.0F + inflation, y1 + 1.0F + inflation, 1.0F).method_39415(-396578);
               builder.method_22918(pose, x1 + 1.0F + inflation, (float)y1 - inflation, 1.0F).method_39415(-396578);
               if (drawArrow) {
                  drawLine(builder, pose, x2, y2, (int)(x2 - arrowDir.x * 6.0 + arrowLeft.x), (int)(y2 - arrowDir.y * 6.0 + arrowLeft.y), -396578, 1);
                  drawLine(builder, pose, x2, y2, (int)(x2 - arrowDir.x * 6.0 + arrowRight.x), (int)(y2 - arrowDir.y * 6.0 + arrowRight.y), -396578, 1);
                  drawLine(builder, pose, x1, y1, x2, y2, -396578, 1);
                  drawLine(builder, pose, x2, y2, (int)(x2 - arrowDir.x * 6.0 + arrowLeft.x), (int)(y2 - arrowDir.y * 6.0 + arrowLeft.y), color, 0);
                  drawLine(builder, pose, x2, y2, (int)(x2 - arrowDir.x * 6.0 + arrowRight.x), (int)(y2 - arrowDir.y * 6.0 + arrowRight.y), color, 0);
                  drawLine(builder, pose, x1, y1, x2, y2, color, 0);
               }

               int var45 = 2;
               builder.method_22918(pose, (float)x1 - var45, (float)y1 - var45, 1.0F).method_39415(color);
               builder.method_22918(pose, (float)x1 - var45, y1 + 1.0F + var45, 1.0F).method_39415(color);
               builder.method_22918(pose, x1 + 1.0F + var45, y1 + 1.0F + var45, 1.0F).method_39415(color);
               builder.method_22918(pose, x1 + 1.0F + var45, (float)y1 - var45, 1.0F).method_39415(color);
            }
         }
      }
   }

   private static void addForceArrowTooltip(ForceGroup forceGroup, int forceCount, double forceMagnitude, int color, List<class_5348> tooltipLines) {
      LangBuilder forceNameText = SimLang.builder().add(forceGroup.name()).color(color);
      LangBuilder forceMagnitudeText = SimLang.translate("contraption_diagram.force_arrow_magnitude", String.format("%,.2f", forceMagnitude)).color(-1);
      if (forceCount > 1) {
         tooltipLines.add(
            SimLang.translate(
                  "contraption_diagram.merged_force_arrow",
                  SimLang.translate("contraption_diagram.merging_numeral", Integer.toString(forceCount)).color(-1),
                  forceNameText,
                  forceMagnitudeText
               )
               .color(-4025475)
               .component()
         );
      } else {
         tooltipLines.add(SimLang.translate("contraption_diagram.force_arrow", forceNameText, forceMagnitudeText).color(-4025475).component());
      }
   }

   private boolean canDrawArrowAt(int x, int y, int width, int height) {
      int padding = 8;
      return x >= 8 && x < width - 8 && y >= 8 && y < height - 8;
   }

   private static void drawLine(class_4588 builder, Matrix4f pose, int x1, int y1, int x2, int y2, int color, int inflation) {
      int z = 1;
      int dx = Math.abs(x2 - x1);
      int dy = Math.abs(y2 - y1);
      int sx = x1 < x2 ? 1 : -1;
      int sy = y1 < y2 ? 1 : -1;
      int err = dx - dy;

      while (true) {
         builder.method_22918(pose, (float)x1 - inflation, (float)y1 - inflation, 1.0F).method_39415(color);
         builder.method_22918(pose, (float)x1 - inflation, y1 + 1.0F + inflation, 1.0F).method_39415(color);
         builder.method_22918(pose, x1 + 1.0F + inflation, y1 + 1.0F + inflation, 1.0F).method_39415(color);
         builder.method_22918(pose, x1 + 1.0F + inflation, (float)y1 - inflation, 1.0F).method_39415(color);
         if (x1 == x2 && y1 == y2) {
            return;
         }

         int e2 = 2 * err;
         if (e2 > -dy) {
            err -= dy;
            x1 += sx;
         }

         if (e2 < dx) {
            err += dx;
            y1 += sy;
         }
      }
   }

   private SimGUITextures getMergeIcon() {
      return this.config.mergeForces() ? SimGUITextures.DIAGRAM_ICON_FORCES_MERGED : SimGUITextures.DIAGRAM_ICON_FORCES_SEPARATED;
   }

   public float getPaperOffset(float partialTicks) {
      return class_3532.method_16439(partialTicks, this.lastPaperOffset, this.paperOffset);
   }

   public float getTabOffset(float partialTicks) {
      return class_3532.method_16439(partialTicks, this.lastTabOffset, this.tabOffset);
   }

   private void renderCenterOfMass(class_332 graphics) {
      Vector3d centerOfMass = new Vector3d(this.subLevel.logicalPose().rotationPoint());
      Vector2d screenCoords = getScreenCoords(
         centerOfMass, LOCAL_ORIENTATION, LOCAL_CAMERA_POSITION, PROJECTION_MAT, DIAGRAM_TEXTURE.width, DIAGRAM_TEXTURE.height
      );
      SimGUITextures tex = SimGUITextures.DIAGRAM_ICON_COM;
      class_4587 pose = graphics.method_51448();
      pose.method_22903();
      pose.method_22904(screenCoords.x - 8.0, screenCoords.y - 8.0, 0.0);
      graphics.method_25291(tex.location, 0, 0, 5, tex.startX, tex.startY, tex.width, tex.height, tex.texWidth, tex.texHeight);
      pose.method_22909();
   }

   public static Vector2d getScreenCoords(
      Vector3d plotSpacePoint, Quaternionfc orientation, Vector3dc localPosition, Matrix4fc projMatrix, int width, int height
   ) {
      plotSpacePoint.sub(localPosition);
      orientation.transformInverse(plotSpacePoint);
      Vector4f clipSpace = new Vector4f((float)plotSpacePoint.x, (float)plotSpacePoint.y, (float)plotSpacePoint.z, 1.0F);
      clipSpace.mul(projMatrix);
      clipSpace.div(clipSpace.w);
      double projectedX = (clipSpace.x() * 0.5F + 0.5F) * width;
      double projectedY = (-clipSpace.y() * 0.5F + 0.5F) * height;
      return new Vector2d(projectedX, projectedY);
   }

   public static Vector3d getPlotCoords(
      Vector2dc diagramSpacePoint, Quaternionfc orientation, Vector3dc localPosition, Matrix4fc projMatrix, int width, int height
   ) {
      Vector3d clipSpace = new Vector3d(2.0 * diagramSpacePoint.x() / width - 1.0, 1.0 - 2.0 * diagramSpacePoint.y() / height, 0.0);
      Vector3d point = clipSpace.sub(projMatrix.getTranslation(new Vector3f())).div(projMatrix.m00(), projMatrix.m11(), projMatrix.m22());
      orientation.transform(point);
      point.add(localPosition);
      return point;
   }

   public void updateData(DiagramDataPacket data) {
      this.serverData = data;
   }

   public static void renderTooltip(class_332 guiGraphics, int x, int y, List<class_5348> lines) {
      class_327 font = class_310.method_1551().field_1772;
      Color colorBackground = new Color(-12766678);
      Color colorBorderTop = new Color(-10663878);
      Color colorBorderBot = new Color(-10663878);
      RemovedGuiUtils.drawHoveringText(
         guiGraphics,
         lines,
         x,
         y,
         guiGraphics.method_51421(),
         guiGraphics.method_51443(),
         -1,
         colorBackground.getRGB(),
         colorBorderTop.getRGB(),
         colorBorderBot.getRGB(),
         font
      );
   }

   public void setConfigDirty() {
      this.configDirty = true;
   }

   public record GreebleRenderable(int x, int y, int width, int height, class_2960 texture, Greeble.TextureSlice slice) implements class_4068 {
      public void method_25394(class_332 guiGraphics, int i, int i1, float v) {
         guiGraphics.method_25290(
            this.texture, this.x, this.y, this.slice.x(), this.slice.y(), this.slice.width(), this.slice.height(), this.width, this.height
         );
      }
   }
}
