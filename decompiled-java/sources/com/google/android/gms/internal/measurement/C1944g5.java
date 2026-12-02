package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1944g5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1944g5 zzg;
    private int zzb;
    private String zzd = BuildConfig.FLAVOR;
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();
    private boolean zzf;

    static {
        C1944g5 c1944g5 = new C1944g5();
        zzg = c1944g5;
        AbstractC2025kb.m10769t(C1944g5.class, c1944g5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", C2129q5.class, "zzf"});
        }
        if (i11 == 3) {
            return new C1944g5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1925f5(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m10583F() {
        return this.zzd;
    }
}
