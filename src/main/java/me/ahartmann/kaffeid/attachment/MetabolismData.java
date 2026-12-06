package me.ahartmann.kaffeid.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record MetabolismData(int caffeine, int alcohol) {
    public static final MetabolismData EMPTY = new MetabolismData(0, 0);

    public static final Codec<MetabolismData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("caffeine").forGetter(MetabolismData::caffeine),
            Codec.INT.fieldOf("alcohol").forGetter(MetabolismData::alcohol)
    ).apply(instance, MetabolismData::new));

    public MetabolismData add(int addCaffeine, int addAlcohol) {
        return new MetabolismData(
                Math.min(200, Math.max(0, caffeine + addCaffeine)),
                Math.min(200, Math.max(0, alcohol + addAlcohol))
        );
    }

    public MetabolismData decay(int decCaffeine, int decAlcohol) {
        return new MetabolismData(
                Math.max(0, caffeine - decCaffeine),
                Math.max(0, alcohol - decAlcohol)
        );
    }
}