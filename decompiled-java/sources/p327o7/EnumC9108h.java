package p327o7;

import androidx.core.graphics.EnumC0337a;

/* JADX INFO: renamed from: o7.h */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9108h {
    NORMAL,
    MULTIPLY,
    SCREEN,
    OVERLAY,
    DARKEN,
    LIGHTEN,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT,
    DIFFERENCE,
    EXCLUSION,
    HUE,
    SATURATION,
    COLOR,
    LUMINOSITY,
    ADD,
    HARD_MIX;

    /* JADX INFO: renamed from: b */
    public EnumC0337a m37317b() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return EnumC0337a.MODULATE;
        }
        if (iOrdinal == 2) {
            return EnumC0337a.SCREEN;
        }
        if (iOrdinal == 3) {
            return EnumC0337a.OVERLAY;
        }
        if (iOrdinal == 4) {
            return EnumC0337a.DARKEN;
        }
        if (iOrdinal == 5) {
            return EnumC0337a.LIGHTEN;
        }
        if (iOrdinal != 16) {
            return null;
        }
        return EnumC0337a.PLUS;
    }
}
