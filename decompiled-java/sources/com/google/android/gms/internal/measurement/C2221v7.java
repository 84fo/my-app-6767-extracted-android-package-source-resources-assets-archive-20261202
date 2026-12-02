package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2221v7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2221v7 zzj;
    private int zzb;
    private long zzd;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        C2221v7 c2221v7 = new C2221v7();
        zzj = c2221v7;
        AbstractC2025kb.m10769t(C2221v7.class, c2221v7);
    }

    /* JADX INFO: renamed from: R */
    public static C2203u7 m11272R() {
        return (C2203u7) zzj.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new C2221v7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2203u7(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m11274F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final long m11275G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final String m11276H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m11277I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final String m11278J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m11279K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final long m11280L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m11281M() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final float m11282N() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m11283O() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final double m11284P() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m11285S(long j10) {
        this.zzb |= 1;
        this.zzd = j10;
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m11286U(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m11287V(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m11288W() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ void m11289X(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ void m11290Y() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ void m11291Z(double d10) {
        this.zzb |= 32;
        this.zzi = d10;
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ void m11292a0() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }
}
