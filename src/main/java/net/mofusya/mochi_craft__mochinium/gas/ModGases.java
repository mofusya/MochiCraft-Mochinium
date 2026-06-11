package net.mofusya.mochi_craft__mochinium.gas;

import mekanism.api.chemical.gas.attribute.GasAttributes;
import mekanism.api.math.FloatingLong;
import mekanism.common.registration.impl.GasDeferredRegister;
import mekanism.common.registration.impl.GasRegistryObject;
import net.mofusya.mochi_craft__mochinium.Mochinium;

public class ModGases {
    public static final GasDeferredRegister GASES = new GasDeferredRegister(Mochinium.MOD_ID);

    public static final GasRegistryObject<?> RICE_DIOXIDE = GASES.register("rice_dioxide", 0xfffff6);
    public static final GasRegistryObject<?> RICE_TRIOXIDE = GASES.register("rice_trioxide", 0xfffef5);
    public static final GasRegistryObject<?> MOCHI_DIOXIDE = GASES.register("mochi_dioxide", 0xfffdf4 - 0x303030);
    public static final GasRegistryObject<?> KINAKO_DIOXIDE = GASES.register("kinako_dioxide", 0xf9e9a3);
    public static final GasRegistryObject<?> MOCHI_KINAKO = GASES.register("mochi_kinako", 0xead77f);

    public static final GasRegistryObject<?> MOCHI = GASES.register("mochi", 0xfffdf4, new GasAttributes.Fuel(
            () -> 2000,
            () -> FloatingLong.create(262144L)
    ));
    public static final GasRegistryObject<?> MOCHINIUM = GASES.register("mochinium", 0xbbb6a2, new GasAttributes.Fuel(
            () -> 6000,
            () -> FloatingLong.create(1048576L)
    ));
}
