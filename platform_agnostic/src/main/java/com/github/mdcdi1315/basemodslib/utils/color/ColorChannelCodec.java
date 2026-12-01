package com.github.mdcdi1315.basemodslib.utils.color;

import com.github.mdcdi1315.basemodslib.codecs.CodecUtils;
import com.github.mdcdi1315.basemodslib.codecs.PrimitiveCodec;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;

final class ColorChannelCodec
    extends PrimitiveCodec<Integer>
{
    private static final int COLOR_CHANNEL_MASK = 0x000000FF;

    private static DataResult<Integer> CreateFloatValue(float value)
    {
        if (value > 1f || value < 0f) {
            return CodecUtils.CreateDotNetFormattedErrorDataResult("The value {0} is not in the range [0..1], that is for a color channel.", value);
        } else {
            return DataResult.success(ColorHelpers.FloatColorChannelTo8BitColor(value));
        }
    }

    private static DataResult<Integer> CreateIntValue(int value)
    {
        if (value > COLOR_CHANNEL_MASK || value < 0) {
            return CodecUtils.CreateDotNetFormattedErrorDataResult("The value {0} is not in the range [0..255], that is for a color channel.", value);
        } else {
            return DataResult.success(value);
        }
    }

    @Override
    @SuppressWarnings("OptionalGetWithoutIsPresent")
    protected <T> DataResult<Integer> Read(DynamicOps<T> ops, T input)
    {
        var dr = ops.getNumberValue(input);
        if (dr.isSuccess()) {
            var value = dr.result().get();
            if (value instanceof Short sh) {
                return CreateIntValue(sh);
            } else if (value instanceof Integer i) {
                return CreateIntValue(i);
            } else if (value instanceof Float f) {
                return CreateFloatValue(f);
            } else if (value instanceof Double d) {
                return CreateFloatValue(d.floatValue());
            } else {
                return CodecUtils.CreateDotNetFormattedErrorDataResult("Value {0} cannot be mapped to a color channel.", value);
            }
        } else {
            return DataResult.error(dr.error().get().messageSupplier());
        }
    }

    @Override
    protected <T> T Write(DynamicOps<T> ops, Integer value) { return ops.createInt(value); }
}
