package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2562x2 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2562x2 zzb;
    private int zzd;
    private String zze = BuildConfig.FLAVOR;

    static {
        C2562x2 c2562x2 = new C2562x2();
        zzb = c2562x2;
        AbstractC2520t4.m12117i(C2562x2.class, c2562x2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2562x2();
        }
        C2573y2 c2573y2 = null;
        if (i11 == 4) {
            return new C2551w2(c2573y2);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
