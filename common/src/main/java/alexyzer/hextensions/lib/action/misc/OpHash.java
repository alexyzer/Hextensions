package alexyzer.hextensions.lib.action.misc;

import alexyzer.hextensions.misc.Util.UnaryOpAction;
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment;
import at.petrak.hexcasting.api.casting.iota.DoubleIota;
import at.petrak.hexcasting.api.casting.iota.Iota;
import at.petrak.hexcasting.api.casting.math.HexDir;
import at.petrak.hexcasting.api.casting.math.HexPattern;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import static alexyzer.hextensions.Hextensions.modLoc;

public class OpHash implements UnaryOpAction {

    public static final OpHash INSTANCE = new OpHash();
    public static final ResourceLocation RESOURCE_LOCATION = modLoc("misc/hash");
    public static final HexPattern PATTERN = HexPattern.fromAngleString("aaqqd", HexDir.NORTH_EAST);

    @Override
    public @NotNull Iota evaluate(@NotNull Iota iota, @NotNull CastingEnvironment env) {
        return new DoubleIota(iota.hashCode());
    }
}
