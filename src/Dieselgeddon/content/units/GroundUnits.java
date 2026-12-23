package Dieselgeddon.content;

public class UnitTypes{
  // legs
  public static @EntityDef({Unitc.class, Legsc.class}) UnitType walkingaa;

  public static void load(){
    walkingaa = new UnitType("walkingaa"){{
      speed = 2f;
      hitsize = 10f;
      health = 100;
      stepSoundVolume = 0.5f;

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
