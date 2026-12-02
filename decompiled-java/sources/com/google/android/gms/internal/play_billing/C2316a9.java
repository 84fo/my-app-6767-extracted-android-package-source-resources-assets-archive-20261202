package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2316a9 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2316a9 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC2575y4 zze = AbstractC2520t4.m12124x();
    private String zzg = BuildConfig.FLAVOR;

    static {
        C2316a9 c2316a9 = new C2316a9();
        zzb = c2316a9;
        AbstractC2520t4.m12117i(C2316a9.class, c2316a9);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2316a9();
        }
        C2590z8 c2590z8 = null;
        if (i11 == 4) {
            return new C2579y8(c2590z8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
