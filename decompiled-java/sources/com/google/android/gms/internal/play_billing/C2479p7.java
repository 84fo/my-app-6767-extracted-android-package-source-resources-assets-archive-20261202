package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2479p7 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2479p7 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        C2479p7 c2479p7 = new C2479p7();
        zzb = c2479p7;
        AbstractC2520t4.m12117i(C2479p7.class, c2479p7);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m12042B(C2479p7 c2479p7, int i10) {
        c2479p7.zzg = i10 - 1;
        c2479p7.zzd |= 1;
    }

    /* JADX INFO: renamed from: C */
    public static C2457n7 m12043C() {
        return (C2457n7) zzb.m12135r();
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m12045F(C2479p7 c2479p7, EnumC2589z7 enumC2589z7) {
        c2479p7.zzh = enumC2589z7.zza();
        c2479p7.zzd |= 2;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m12046G(C2479p7 c2479p7, C2469o8 c2469o8) {
        c2469o8.getClass();
        c2479p7.zzf = c2469o8;
        c2479p7.zze = 2;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m12047H(C2479p7 c2479p7, C2535u8 c2535u8) {
        c2535u8.getClass();
        c2479p7.zzf = c2535u8;
        c2479p7.zze = 4;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m12048I(C2479p7 c2479p7, C2481p9 c2481p9) {
        c2481p9.getClass();
        c2479p7.zzf = c2481p9;
        c2479p7.zze = 3;
    }

    /* JADX INFO: renamed from: E */
    public final C2535u8 m12049E() {
        return this.zze == 4 ? (C2535u8) this.zzf : C2535u8.m12177C();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", C2446m7.f9331a, C2469o8.class, C2481p9.class, C2535u8.class, "zzh", C2578y7.f9594a});
        }
        if (i11 == 3) {
            return new C2479p7();
        }
        C2468o7 c2468o7 = null;
        if (i11 == 4) {
            return new C2457n7(c2468o7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
