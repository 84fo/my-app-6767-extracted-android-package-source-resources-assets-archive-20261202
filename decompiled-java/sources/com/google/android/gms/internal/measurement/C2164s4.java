package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2164s4 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2164s4 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C2164s4 c2164s4 = new C2164s4();
        zzg = c2164s4;
        AbstractC2025kb.m10769t(C2164s4.class, c2164s4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C2254x4.f9000a, "zze", C2218v4.f8941a, "zzf", C1868c5.f8392a});
        }
        if (i11 == 3) {
            return new C2164s4();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2146r4(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final int m11159G() {
        int iM11496a = C2290z4.m11496a(this.zzd);
        if (iM11496a == 0) {
            return 1;
        }
        return iM11496a;
    }

    /* JADX INFO: renamed from: H */
    public final int m11160H() {
        int iM11334a = C2236w4.m11334a(this.zze);
        if (iM11334a == 0) {
            return 1;
        }
        return iM11334a;
    }

    /* JADX INFO: renamed from: I */
    public final int m11161I() {
        int iM10200a = C1887d5.m10200a(this.zzf);
        if (iM10200a == 0) {
            return 1;
        }
        return iM10200a;
    }
}
