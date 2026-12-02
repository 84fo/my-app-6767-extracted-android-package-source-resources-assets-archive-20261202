package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2037l4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2037l4 zzj;
    private int zzb;
    private int zzd;
    private String zze = BuildConfig.FLAVOR;
    private C1924f4 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        C2037l4 c2037l4 = new C2037l4();
        zzj = c2037l4;
        AbstractC2025kb.m10769t(C2037l4.class, c2037l4);
    }

    /* JADX INFO: renamed from: N */
    public static C2018k4 m10870N() {
        return (C2018k4) zzj.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2037l4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2018k4(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10872F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m10873G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final String m10874H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final C1924f4 m10875I() {
        C1924f4 c1924f4 = this.zzf;
        return c1924f4 == null ? C1924f4.m10524N() : c1924f4;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10876J() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10877K() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10878L() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m10879M() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m10880O(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
