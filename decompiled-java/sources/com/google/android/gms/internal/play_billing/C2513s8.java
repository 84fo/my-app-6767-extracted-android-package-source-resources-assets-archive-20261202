package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2513s8 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2513s8 zzb;
    private int zzd;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;

    static {
        C2513s8 c2513s8 = new C2513s8();
        zzb = c2513s8;
        AbstractC2520t4.m12117i(C2513s8.class, c2513s8);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C2502r8.f9386a, "zzf"});
        }
        if (i11 == 3) {
            return new C2513s8();
        }
        C2524t8 c2524t8 = null;
        if (i11 == 4) {
            return new C2491q8(c2524t8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
