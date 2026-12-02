package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1999j4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1999j4 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;

    static {
        C1999j4 c1999j4 = new C1999j4();
        zzi = c1999j4;
        AbstractC2025kb.m10769t(C1999j4.class, c1999j4);
    }

    /* JADX INFO: renamed from: O */
    public static C1999j4 m10682O() {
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
            return AbstractC2025kb.m10770u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", C1962h4.f8489a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C1999j4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1943g4(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10684F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m10685G() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10686H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m10687I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final String m10688J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10689K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final String m10690L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m10691M() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final String m10692N() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: R */
    public final int m10693R() {
        int iM10654a = C1981i4.m10654a(this.zzd);
        if (iM10654a == 0) {
            return 1;
        }
        return iM10654a;
    }
}
