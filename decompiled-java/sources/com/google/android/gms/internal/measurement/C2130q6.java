package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2130q6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2130q6 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        C2130q6 c2130q6 = new C2130q6();
        zzf = c2130q6;
        AbstractC2025kb.m10769t(C2130q6.class, c2130q6);
    }

    /* JADX INFO: renamed from: J */
    public static C2112p6 m11089J() {
        return (C2112p6) zzf.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2130q6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2112p6(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m11091F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m11092G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m11093H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final long m11094I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m11095K(int i10) {
        this.zzb |= 1;
        this.zzd = i10;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m11096L(long j10) {
        this.zzb |= 2;
        this.zze = j10;
    }
}
