package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1871c8 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1871c8 zzf;
    private int zzb;
    private InterfaceC2189tb zzd = AbstractC2025kb.m10775z();
    private C2257x7 zze;

    static {
        C1871c8 c1871c8 = new C1871c8();
        zzf = c1871c8;
        AbstractC2025kb.m10769t(C1871c8.class, c1871c8);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", C1947g8.class, "zze"});
        }
        if (i11 == 3) {
            return new C1871c8();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1833a8(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m10117F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final C2257x7 m10118G() {
        C2257x7 c2257x7 = this.zze;
        return c2257x7 == null ? C2257x7.m11425H() : c2257x7;
    }
}
