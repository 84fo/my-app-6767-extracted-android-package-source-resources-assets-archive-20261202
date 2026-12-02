package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2129q5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2129q5 zzf;
    private int zzb;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;

    static {
        C2129q5 c2129q5 = new C2129q5();
        zzf = c2129q5;
        AbstractC2025kb.m10769t(C2129q5.class, c2129q5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2129q5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2111p5(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }
}
