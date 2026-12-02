package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2110p4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2110p4 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzg = AbstractC2025kb.m10775z();

    static {
        C2110p4 c2110p4 = new C2110p4();
        zzh = c2110p4;
        AbstractC2025kb.m10769t(C2110p4.class, c2110p4);
    }

    /* JADX INFO: renamed from: M */
    public static C2110p4 m11063M() {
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
            return AbstractC2025kb.m10770u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", C2074n4.f8747a, "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2110p4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2056m4(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m11065F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m11066G() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final String m11067H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m11068I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m11069J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final List m11070K() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: L */
    public final int m11071L() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: O */
    public final int m11072O() {
        int iM11024a = C2092o4.m11024a(this.zzd);
        if (iM11024a == 0) {
            return 1;
        }
        return iM11024a;
    }
}
