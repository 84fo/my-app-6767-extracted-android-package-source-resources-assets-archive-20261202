package p494v1;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: v1.e */
/* JADX INFO: loaded from: classes.dex */
public class C11964e extends Drawable {

    /* JADX INFO: renamed from: a */
    public static final double f43894a = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    public static float m46390a(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - f43894a) * ((double) f11))) : f10;
    }

    /* JADX INFO: renamed from: b */
    public static float m46391b(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) (f10 * 1.5f)) + ((1.0d - f43894a) * ((double) f11))) : f10 * 1.5f;
    }
}
