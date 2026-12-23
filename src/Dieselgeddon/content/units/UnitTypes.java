package Dieselgeddon.content;

import mindustry.annotations.Annotations.*;
import mindustry.entities.*;
import mindustry.entities.abilities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.*;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import mindustry.type.weapons.*;
import mindustry.world.meta.*;

public class UnitTypes{
  // legs
  public static @EntityDef({Unitc.class, Legsc.class}) UnitType walkingaa;

  public static void load(){
    walkingaa = new UnitType("walkingaa"){{
      speed = 2f;
      hitsize = 10f;
      health = 100;
      stepSoundVolume = 0.5f;
      legcount = 5;
      legMoveSpace = 10f;
      legPairOffset = 3;
      legLength = 50f;
      legExtension = -20;
      legBaseOffset = 4f;
      legSpeed = 2f;
      legSplashDamage = 5;
      legSplashRange = 5;
      hovering = false;
      shadowElevation = 0.95f;
      groundLayer = Layer.legUnit;
      
      weapons.add(new Weapon("turret"){{
        reload = 10f;
        x = 0f;
        y = 0f;
        top = true;
        ejectEffect = fx.casing1;
        bullet = new BasicBulletType(2.5f, 9){{
          width = 7f;
          height = 9f;
          lifetime = 60f;
        }};
      }});
    }};


    
  };
};
