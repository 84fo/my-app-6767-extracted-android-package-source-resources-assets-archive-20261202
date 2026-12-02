package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2057m5 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2057m5 zzd;
    private InterfaceC2189tb zzb = AbstractC2025kb.m10775z();

    static {
        C2057m5 c2057m5 = new C2057m5();
        zzd = c2057m5;
        AbstractC2025kb.m10769t(C2057m5.class, c2057m5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new C2057m5();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2038l5(bArr);
        }
        if (i11 == 5) {
            return zzd;
        }
        throw null;
    }
}
