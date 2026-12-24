package dieselgeddon.content.blocks;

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
import mindustry.world.*;

public class turretBlocks{
  public static itemTurret anaturret;

  public static void load(){
    anaturret = new itemTurret("anaturret"){{
      requirements(with(items.coal, 50));
      ammo(
        items.copper, new BasicBulletType(2.5f, 9){{
          width = 30f;
          height = 2f;
          lifetime = 30f;
          ammoMultiplier = 10;
        }}
      );
    }};
  };
};
