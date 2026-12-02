package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2039l6 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2039l6 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C2039l6 c2039l6 = new C2039l6();
        zzf = c2039l6;
        AbstractC2025kb.m10769t(C2039l6.class, c2039l6);
    }

    /* JADX INFO: renamed from: F */
    public static C2020k6 m10881F() {
        return (C2020k6) zzf.m10787p();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", C1983i6.f8498a, "zze", C2058m6.f8584a});
        }
        if (i11 == 3) {
            return new C2039l6();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2020k6(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public final int m10883H() {
        int iM10702a = C2001j6.m10702a(this.zzd);
        if (iM10702a == 0) {
            return 1;
        }
        return iM10702a;
    }

    /* JADX INFO: renamed from: I */
    public final int m10884I() {
        int iM11010a = C2076n6.m11010a(this.zze);
        if (iM11010a == 0) {
            return 1;
        }
        return iM11010a;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m10885J(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m10886K(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 2;
    }
}
