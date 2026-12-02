package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2274y6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2274y6 zzg;
    private int zzb;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private C1869c6 zzf;

    static {
        C2274y6 c2274y6 = new C2274y6();
        zzg = c2274y6;
        AbstractC2025kb.m10769t(C2274y6.class, c2274y6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2274y6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2256x6(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }
}
