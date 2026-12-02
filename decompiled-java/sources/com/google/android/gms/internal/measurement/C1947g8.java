package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1947g8 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1947g8 zzj;
    private int zzb;
    private int zzd;
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private boolean zzh;
    private double zzi;

    static {
        C1947g8 c1947g8 = new C1947g8();
        zzj = c1947g8;
        AbstractC2025kb.m10769t(C1947g8.class, c1947g8);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", C1909e8.f8428a, "zze", C1947g8.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C1947g8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1890d8(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m10598F() {
        return this.zze;
    }

    /* JADX INFO: renamed from: G */
    public final String m10599G() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10600H() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m10601I() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10602J() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10603K() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10604L() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final double m10605M() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: O */
    public final int m10606O() {
        int iM10540a = C1928f8.m10540a(this.zzd);
        if (iM10540a == 0) {
            return 1;
        }
        return iM10540a;
    }
}
