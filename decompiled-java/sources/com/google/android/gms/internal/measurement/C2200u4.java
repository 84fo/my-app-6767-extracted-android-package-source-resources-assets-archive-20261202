package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2200u4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2200u4 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C2200u4 c2200u4 = new C2200u4();
        zzf = c2200u4;
        AbstractC2025kb.m10769t(C2200u4.class, c2200u4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            InterfaceC2117pb interfaceC2117pb = C2254x4.f9000a;
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", interfaceC2117pb, "zze", interfaceC2117pb});
        }
        if (i11 == 3) {
            return new C2200u4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2182t4(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final int m11229G() {
        int iM11496a = C2290z4.m11496a(this.zzd);
        if (iM11496a == 0) {
            return 1;
        }
        return iM11496a;
    }

    /* JADX INFO: renamed from: H */
    public final int m11230H() {
        int iM11496a = C2290z4.m11496a(this.zze);
        if (iM11496a == 0) {
            return 1;
        }
        return iM11496a;
    }
}
