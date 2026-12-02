package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1982i5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1982i5 zzh;
    private int zzb;
    private String zzd = BuildConfig.FLAVOR;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        C1982i5 c1982i5 = new C1982i5();
        zzh = c1982i5;
        AbstractC2025kb.m10769t(C1982i5.class, c1982i5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C1982i5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1963h5(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m10656F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m10657G() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10658H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m10659I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10660J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10661K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final int m10662L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m10663M(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }
}
