package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2185t7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C2185t7 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C2185t7 c2185t7 = new C2185t7();
        zzg = c2185t7;
        AbstractC2025kb.m10769t(C2185t7.class, c2185t7);
    }

    /* JADX INFO: renamed from: G */
    public static C2059m7 m11200G() {
        return (C2059m7) zzg.m10787p();
    }

    /* JADX INFO: renamed from: H */
    public static C2185t7 m11201H() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C2149r7.f8856a, "zze", C2077n7.f8748a, "zzf", C2113p7.f8803a});
        }
        if (i11 == 3) {
            return new C2185t7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C2059m7(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final EnumC2095o7 m11203F() {
        EnumC2095o7 enumC2095o7M11031a = EnumC2095o7.m11031a(this.zze);
        return enumC2095o7M11031a == null ? EnumC2095o7.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : enumC2095o7M11031a;
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m11204I(EnumC2095o7 enumC2095o7) {
        this.zze = enumC2095o7.zza();
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: K */
    public final int m11205K() {
        int iM11187a = C2167s7.m11187a(this.zzd);
        if (iM11187a == 0) {
            return 1;
        }
        return iM11187a;
    }

    /* JADX INFO: renamed from: L */
    public final int m11206L() {
        int iM11097a = C2131q7.m11097a(this.zzf);
        if (iM11097a == 0) {
            return 1;
        }
        return iM11097a;
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m11207M(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m11208N(int i10) {
        this.zzf = i10 - 1;
        this.zzb |= 4;
    }
}
