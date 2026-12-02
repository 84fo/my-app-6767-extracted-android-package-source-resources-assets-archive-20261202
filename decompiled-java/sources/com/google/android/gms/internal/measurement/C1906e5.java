package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1906e5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1906e5 zzi;
    private int zzb;
    private boolean zzg;
    private InterfaceC2189tb zzd = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzf = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzh = AbstractC2025kb.m10775z();

    static {
        C1906e5 c1906e5 = new C1906e5();
        zzi = c1906e5;
        AbstractC2025kb.m10769t(C1906e5.class, c1906e5);
    }

    /* JADX INFO: renamed from: L */
    public static C1906e5 m10322L() {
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
            return AbstractC2025kb.m10770u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", C2164s4.class, "zze", C2200u4.class, "zzf", C1849b5.class, "zzg", "zzh", C2164s4.class});
        }
        if (i11 == 3) {
            return new C1906e5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2128q4(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m10324F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final List m10325G() {
        return this.zze;
    }

    /* JADX INFO: renamed from: H */
    public final List m10326H() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m10327I() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10328J() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: K */
    public final List m10329K() {
        return this.zzh;
    }
}
