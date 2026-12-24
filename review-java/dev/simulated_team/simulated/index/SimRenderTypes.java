package dev.simulated_team.simulated.index;

import com.simibubi.create.foundation.render.RenderTypes;
import dev.simulated_team.simulated.Simulated;
import foundry.veil.api.client.render.VeilRenderBridge;
import java.util.function.Function;
import net.minecraft.class_156;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_296;
import net.minecraft.class_2960;
import net.minecraft.class_4668;
import net.minecraft.class_4722;
import net.minecraft.class_1921.class_4688;
import net.minecraft.class_293.class_5596;
import net.minecraft.class_4668.class_4683;

public final class SimRenderTypes extends class_1921 {
   private static final class_1921 STAFF_OVERLAY = method_24049(
      "simulated:staff_overlay/staff_overlay",
      class_290.field_1576,
      class_5596.field_27380,
      1536,
      false,
      true,
      class_4688.method_23598()
         .method_34578(VeilRenderBridge.shaderState(Simulated.path("staff_overlay/staff_overlay")))
         .method_23615(field_21370)
         .method_23616(class_4668.field_21350)
         .method_23604(class_4668.field_21346)
         .method_23603(field_21344)
         .method_23617(false)
   );
   private static final class_1921 LASER = method_24049(
      "simulated:laser",
      class_290.field_1575,
      class_5596.field_27382,
      1536,
      false,
      true,
      class_4688.method_23598()
         .method_34578(VeilRenderBridge.shaderState(Simulated.path("laser/laser")))
         .method_23615(field_21370)
         .method_23603(field_21345)
         .method_23617(false)
   );
   private static final class_1921 LENS = method_24049(
      "simulated:laser_pointer_lens",
      class_290.field_1590,
      class_5596.field_27382,
      1536,
      true,
      true,
      class_4688.method_23598()
         .method_23608(field_21383)
         .method_34578(field_29445)
         .method_34577(field_21376)
         .method_34578(VeilRenderBridge.shaderState(Simulated.path("laser_pointer/lens")))
         .method_23617(true)
   );
   private static final class_293 SPRING_FORMAT = class_293.method_60833()
      .method_60842("Position", class_296.field_52107)
      .method_60842("Stress", class_296.field_52108)
      .method_60842("UV0", class_296.field_52109)
      .method_60842("UV2", class_296.field_52112)
      .method_60842("Normal", class_296.field_52113)
      .method_60841(1)
      .method_60840();
   private static final class_1921 LOCK = method_24049(
      "simulated:lock",
      class_290.field_20888,
      class_5596.field_27382,
      1536,
      true,
      false,
      class_4688.method_23598()
         .method_34578(class_4668.field_29441)
         .method_23604(class_4668.field_21346)
         .method_23603(class_4668.field_21345)
         .method_34577(new class_4683(Simulated.path("textures/gui/lock.png"), false, false))
         .method_23617(true)
   );
   private static final class_1921 ROPE = method_24049(
      "simulated:rope",
      class_290.field_1590,
      class_5596.field_27382,
      1536,
      true,
      false,
      class_4688.method_23598()
         .method_34578(VeilRenderBridge.shaderState(Simulated.path("rope/rope")))
         .method_34577(new class_4683(Simulated.path("textures/block/rope_particle.png"), false, false))
         .method_23608(field_21383)
         .method_23603(field_21344)
         .method_23617(false)
   );
   private static final Function<class_2960, class_1921> SPRING = class_156.method_34866(
      texture -> {
         class_4688 state = class_4688.method_23598()
            .method_34578(VeilRenderBridge.shaderState(Simulated.path("spring/spring")))
            .method_34577(new class_4683(texture, false, false))
            .method_23615(field_21364)
            .method_23608(field_21383)
            .method_23611(field_21385)
            .method_23617(true);
         return method_24049("spring", SPRING_FORMAT, class_5596.field_27382, 1536, true, false, state);
      }
   );

   private SimRenderTypes(
      String name, class_293 format, class_5596 mode, int bufferSize, boolean affectsCrumbling, boolean sortOnUpload, Runnable setupState, Runnable clearState
   ) {
      super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setupState, clearState);
   }

   public static class_1921 staffOverlay() {
      return STAFF_OVERLAY;
   }

   public static class_1921 laser() {
      return LASER;
   }

   public static class_1921 lens() {
      return LENS;
   }

   public static class_1921 lock() {
      return LOCK;
   }

   public static class_1921 rope() {
      return ROPE;
   }

   public static class_1921 itemGlowingSolid(boolean shadersActive) {
      return shadersActive ? class_4722.method_24073() : RenderTypes.itemGlowingSolid();
   }

   public static class_1921 itemGlowingTranslucent(boolean shadersActive) {
      return shadersActive ? class_4722.method_24076() : RenderTypes.itemGlowingTranslucent();
   }

   public static class_1921 spring(class_2960 texture) {
      return SPRING.apply(texture);
   }
}
