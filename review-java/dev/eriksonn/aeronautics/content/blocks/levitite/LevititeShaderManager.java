package dev.eriksonn.aeronautics.content.blocks.levitite;

import dev.eriksonn.aeronautics.index.AeroBlocks;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.config.block_properties.PhysicsBlockPropertyHelper;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.physics.floating_block.FloatingBlockMaterial;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.util.SableMathUtils;
import foundry.veil.api.client.render.VeilRenderSystem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.class_310;
import net.minecraft.class_5944;
import org.joml.Matrix3f;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3f;

public class LevititeShaderManager {
   private static final double SMOOTHING_SPEED = 0.5;
   private static final Vector3d linearVelocity = new Vector3d();
   private static final Vector3d angularVelocity = new Vector3d();
   private static final Vector3d temp = new Vector3d();
   private static final Vector3d currentPos = new Vector3d();
   private static final Quaterniond currentOrientation = new Quaterniond();
   private static final Vector3d offset = new Vector3d();
   private static final Matrix3f matrix = new Matrix3f();
   private static final Vector3d gravityVector1 = new Vector3d();
   private static final Vector3f gravityVector2 = new Vector3f();
   private static boolean enabled = false;
   public static HashMap<ClientSubLevel, LevititeShaderManager> managers = new HashMap<>();
   private final Vector3d smoothedLinearVelocity = new Vector3d();
   private final Vector3d lastSmoothedLinearVelocity = new Vector3d();
   private final Vector3d smoothedAngularVelocity = new Vector3d();
   private final Vector3d lastSmoothedAngularVelocity = new Vector3d();
   private final Vector3d accumulatedPosition = new Vector3d();

   public static void tick() {
      if (!managers.isEmpty()) {
         Iterator<Entry<ClientSubLevel, LevititeShaderManager>> iterator = managers.entrySet().iterator();

         while (iterator.hasNext()) {
            Entry<ClientSubLevel, LevititeShaderManager> entry = iterator.next();
            ClientSubLevel subLevel = entry.getKey();
            if (subLevel.isRemoved()) {
               iterator.remove();
            } else {
               entry.getValue().internalTick(subLevel);
            }
         }
      }
   }

   public static LevititeShaderManager getInstance(ClientSubLevel subLevel) {
      managers.putIfAbsent(subLevel, new LevititeShaderManager());
      return managers.get(subLevel);
   }

   public static void disableShader() {
      enabled = false;
   }

   public static void prepareShaderForWorld(class_5944 shader, double camX, double camY, double camZ) {
      camX %= 10000.0;
      camY %= 10000.0;
      camZ %= 10000.0;
      setMaterialProperties(shader);
      shader.method_35785("offset").method_1249(-((float)camX), -((float)camY), -((float)camZ));
      shader.method_35785("currentOrientation").method_39978(matrix.identity());
      shader.method_35785("sublevelPosition").method_1249(0.0F, 0.0F, 0.0F);
      shader.method_35785("linearVelocity").method_1249(0.0F, 0.0F, 0.0F);
      shader.method_35785("angularVelocity").method_1249(0.0F, 0.0F, 0.0F);
      shader.method_35785("onSublevel").method_35649(0);
      shader.method_35785("gravityStrength").method_35649(0);
      enabled = true;
   }

   public static void setMaterialProperties(class_5944 shader) {
      FloatingBlockMaterial material = PhysicsBlockPropertyHelper.getFloatingMaterial(AeroBlocks.LEVITITE.getDefaultState());
      if (material != null) {
         shader.method_35785("materialTransitionSpeed").method_1251((float)material.transitionSpeed());
         shader.method_35785("materialMatrixSlow")
            .method_39978(getGravityMatrix(gravityVector2, (float)material.slowVerticalFriction(), (float)material.slowHorizontalFriction(), matrix));
         shader.method_35785("materialMatrixFast")
            .method_39978(getGravityMatrix(gravityVector2, (float)material.fastVerticalFriction(), (float)material.fastHorizontalFriction(), matrix));
      }
   }

   private static Matrix3f getGravityMatrix(Vector3f g, float verticalDrag, float horizontalDrag, Matrix3f target) {
      if (g.lengthSquared() > 1.0E-5) {
         float scale = (horizontalDrag - verticalDrag) / g.dot(g);
         target.m00 = g.x() * g.x() * scale;
         target.m01 = g.y() * g.x() * scale;
         target.m02 = g.z() * g.x() * scale;
         target.m10 = g.x() * g.y() * scale;
         target.m11 = g.y() * g.y() * scale;
         target.m12 = g.z() * g.y() * scale;
         target.m20 = g.x() * g.z() * scale;
         target.m21 = g.y() * g.z() * scale;
         target.m22 = g.z() * g.z() * scale;
      } else {
         target.identity();
      }

      target.m00 -= horizontalDrag;
      target.m11 -= horizontalDrag;
      target.m22 -= horizontalDrag;
      return target;
   }

   void internalTick(ClientSubLevel subLevel) {
      this.lastSmoothedLinearVelocity.set(this.smoothedLinearVelocity);
      this.lastSmoothedAngularVelocity.set(this.smoothedAngularVelocity);
      subLevel.logicalPose().position().sub(subLevel.lastPose().position(), linearVelocity);
      subLevel.logicalPose().rotationPoint().sub(subLevel.lastPose().rotationPoint(), temp);
      DimensionPhysicsData.getGravity(subLevel.getLevel(), subLevel.logicalPose().position(), gravityVector1);
      subLevel.logicalPose().orientation().transform(temp);
      linearVelocity.sub(temp);
      SableMathUtils.getAngularVelocity(subLevel.lastPose().orientation(), subLevel.logicalPose().orientation(), angularVelocity);
      this.smoothedLinearVelocity.lerp(linearVelocity, 0.5);
      this.smoothedAngularVelocity.lerp(angularVelocity, 0.5);
      this.accumulatedPosition.add(this.smoothedLinearVelocity);
      this.accumulatedPosition.set(this.accumulatedPosition.x % 10000.0, this.accumulatedPosition.y % 10000.0, this.accumulatedPosition.z % 10000.0);
   }

   public boolean needsLayers() {
      return (this.smoothedAngularVelocity.lengthSquared() > 1.0E-6 || this.smoothedLinearVelocity.lengthSquared() > 1.0E-6)
         && gravityVector1.lengthSquared() > 0.001;
   }

   public void prepareShaderForSublevel(ClientSubLevel subLevel, class_5944 shader, double camX, double camY, double camZ) {
      float pt = class_310.method_1551().method_60646().method_60637(true);
      Pose3dc currentPose = subLevel.renderPose(pt);
      currentPos.set(currentPose.position());
      currentOrientation.set(currentPose.orientation());
      currentPos.sub(camX, camY, camZ, offset);
      this.lastSmoothedLinearVelocity.lerp(this.smoothedLinearVelocity, pt, linearVelocity);
      this.lastSmoothedAngularVelocity.lerp(this.smoothedAngularVelocity, pt, angularVelocity);
      currentOrientation.transformInverse(offset);
      currentOrientation.transformInverse(linearVelocity);
      currentOrientation.transformInverse(angularVelocity);
      currentOrientation.transformInverse(gravityVector1);
      gravityVector2.set(gravityVector1);
      shader.method_35785("offset").method_1249((float)offset.x, (float)offset.y, (float)offset.z);
      shader.method_35785("linearVelocity").method_1249((float)linearVelocity.x * 20.0F, (float)linearVelocity.y * 20.0F, (float)linearVelocity.z * 20.0F);
      shader.method_35785("angularVelocity").method_1249((float)angularVelocity.x * 20.0F, (float)angularVelocity.y * 20.0F, (float)angularVelocity.z * 20.0F);
      shader.method_35785("sublevelPosition").method_1249((float)currentPos.x % 10000.0F, (float)currentPos.y % 10000.0F, (float)currentPos.z % 10000.0F);
      shader.method_35785("currentOrientation").method_39978(matrix.set(currentOrientation));
      shader.method_35785("onSublevel").method_35649(1);
      shader.method_35785("gravityStrength").method_1251((float)gravityVector1.length());
   }

   public static boolean isEnabled() {
      return VeilRenderSystem.tessellationSupported() && enabled;
   }
}
