package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1924f4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1924f4 zzh;
    private int zzb;
    private C2110p4 zzd;
    private C1999j4 zze;
    private boolean zzf;
    private String zzg = BuildConfig.FLAVOR;

    static {
        C1924f4 c1924f4 = new C1924f4();
        zzh = c1924f4;
        AbstractC2025kb.m10769t(C1924f4.class, c1924f4);
    }

    /* JADX INFO: renamed from: N */
    public static C1924f4 m10524N() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C1924f4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1905e4(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10526F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final C2110p4 m10527G() {
        C2110p4 c2110p4 = this.zzd;
        return c2110p4 == null ? C2110p4.m11063M() : c2110p4;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10528H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final C1999j4 m10529I() {
        C1999j4 c1999j4 = this.zze;
        return c1999j4 == null ? C1999j4.m10682O() : c1999j4;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10530J() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10531K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10532L() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final String m10533M() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m10534O(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
