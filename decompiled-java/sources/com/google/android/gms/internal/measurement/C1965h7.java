package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1965h7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1965h7 zzf;
    private int zzb;
    private int zzd = 1;
    private InterfaceC2189tb zze = AbstractC2025kb.m10775z();

    static {
        C1965h7 c1965h7 = new C1965h7();
        zzf = c1965h7;
        AbstractC2025kb.m10769t(C1965h7.class, c1965h7);
    }

    /* JADX INFO: renamed from: F */
    public static C1927f7 m10648F() {
        return (C1927f7) zzf.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", C1946g7.f8466a, "zze", C2202u6.class});
        }
        if (i11 == 3) {
            return new C1965h7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1927f7(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m10650G(C2202u6 c2202u6) {
        c2202u6.getClass();
        InterfaceC2189tb interfaceC2189tb = this.zze;
        if (!interfaceC2189tb.zza()) {
            this.zze = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        this.zze.add(c2202u6);
    }
}
