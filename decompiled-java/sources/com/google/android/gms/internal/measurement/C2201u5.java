package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2201u5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2201u5 zzi;
    private int zzb;
    private int zzg;
    private String zzd = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;

    static {
        C2201u5 c2201u5 = new C2201u5();
        zzi = c2201u5;
        AbstractC2025kb.m10769t(C2201u5.class, c2201u5);
    }

    /* JADX INFO: renamed from: J */
    public static C2201u5 m11231J() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C2201u5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2183t5(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m11233F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final String m11234G() {
        return this.zze;
    }

    /* JADX INFO: renamed from: H */
    public final int m11235H() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: I */
    public final String m11236I() {
        return this.zzh;
    }
}
