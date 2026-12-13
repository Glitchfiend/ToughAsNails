/*******************************************************************************
 * Copyright 2021, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package toughasnails.api.temperature;

public enum TemperatureLevel
{
    ICY, COLD, NEUTRAL, WARM, HOT;

    public TemperatureLevel increment(int amount)
    {
        return TemperatureLevel.values()[Math.clamp(this.ordinal() + amount, 0, TemperatureLevel.values().length - 1)];
    }

    public TemperatureLevel decrement(int amount)
    {
        return increment(-amount);
    }
}
