package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2257x7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2257x7 zzd;
    private InterfaceC2189tb zzb = AbstractC2025kb.m10775z();

    static {
        C2257x7 c2257x7 = new C2257x7();
        zzd = c2257x7;
        AbstractC2025kb.m10769t(C2257x7.class, c2257x7);
    }

    /* JADX INFO: renamed from: H */
    public static C2257x7 m11425H() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C2293z7.class});
        }
        if (i11 == 3) {
            return new C2257x7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2239w7(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m11427F() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: G */
    public final int m11428G() {
        return this.zzb.size();
    }
}
