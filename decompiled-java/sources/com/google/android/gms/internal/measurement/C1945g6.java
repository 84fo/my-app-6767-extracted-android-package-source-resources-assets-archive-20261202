package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1945g6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1945g6 zzh;
    private int zzb;
    private int zzd;
    private C2002j7 zze;
    private C2002j7 zzf;
    private boolean zzg;

    static {
        C1945g6 c1945g6 = new C1945g6();
        zzh = c1945g6;
        AbstractC2025kb.m10769t(C1945g6.class, c1945g6);
    }

    /* JADX INFO: renamed from: M */
    public static C1926f6 m10584M() {
        return (C1926f6) zzh.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C1945g6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1926f6(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10586F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m10587G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final C2002j7 m10588H() {
        C2002j7 c2002j7 = this.zze;
        return c2002j7 == null ? C2002j7.m10704O() : c2002j7;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m10589I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final C2002j7 m10590J() {
        C2002j7 c2002j7 = this.zzf;
        return c2002j7 == null ? C2002j7.m10704O() : c2002j7;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10591K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10592L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m10593N(int i10) {
        this.zzb |= 1;
        this.zzd = i10;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m10594O(C2002j7 c2002j7) {
        c2002j7.getClass();
        this.zze = c2002j7;
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m10595P(C2002j7 c2002j7) {
        this.zzf = c2002j7;
        this.zzb |= 4;
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m10596R(boolean z10) {
        this.zzb |= 8;
        this.zzg = z10;
    }
}
