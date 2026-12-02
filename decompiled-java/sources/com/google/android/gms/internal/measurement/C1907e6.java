package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1907e6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1907e6 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C1907e6 c1907e6 = new C1907e6();
        zzk = c1907e6;
        AbstractC2025kb.m10769t(C1907e6.class, c1907e6);
    }

    /* JADX INFO: renamed from: M */
    public static C1888d6 m10330M() {
        return (C1888d6) zzk.m10787p();
    }

    /* JADX INFO: renamed from: N */
    public static C1907e6 m10331N() {
        return zzk;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C1907e6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1888d6(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10333F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m10334G() {
        return this.zze;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10335H() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m10336I() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10337J() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10338K() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10339L() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m10340O(boolean z10) {
        this.zzb |= 1;
        this.zzd = z10;
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ void m10341P(boolean z10) {
        this.zzb |= 2;
        this.zze = z10;
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m10342R(boolean z10) {
        this.zzb |= 4;
        this.zzf = z10;
    }

    /* JADX INFO: renamed from: S */
    public final /* synthetic */ void m10343S(boolean z10) {
        this.zzb |= 8;
        this.zzg = z10;
    }

    /* JADX INFO: renamed from: U */
    public final /* synthetic */ void m10344U(boolean z10) {
        this.zzb |= 16;
        this.zzh = z10;
    }

    /* JADX INFO: renamed from: V */
    public final /* synthetic */ void m10345V(boolean z10) {
        this.zzb |= 32;
        this.zzi = z10;
    }

    /* JADX INFO: renamed from: W */
    public final /* synthetic */ void m10346W(boolean z10) {
        this.zzb |= 64;
        this.zzj = z10;
    }
}
