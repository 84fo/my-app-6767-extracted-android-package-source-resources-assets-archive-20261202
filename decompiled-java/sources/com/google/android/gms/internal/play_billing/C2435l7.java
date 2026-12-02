package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2435l7 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2435l7 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private C2534u7 zzh;
    private int zzi;

    static {
        C2435l7 c2435l7 = new C2435l7();
        zzb = c2435l7;
        AbstractC2520t4.m12117i(C2435l7.class, c2435l7);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m11921B(C2435l7 c2435l7, C2535u8 c2535u8) {
        c2535u8.getClass();
        c2435l7.zzf = c2535u8;
        c2435l7.zze = 7;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m11922C(C2435l7 c2435l7, C2481p9 c2481p9) {
        c2481p9.getClass();
        c2435l7.zzf = c2481p9;
        c2435l7.zze = 6;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m11923D(C2435l7 c2435l7, int i10) {
        c2435l7.zzg = i10 - 1;
        c2435l7.zzd |= 1;
    }

    /* JADX INFO: renamed from: E */
    public static C2413j7 m11924E() {
        return (C2413j7) zzb.m12135r();
    }

    /* JADX INFO: renamed from: G */
    public static C2435l7 m11926G(byte[] bArr) {
        return (C2435l7) AbstractC2520t4.m12122v(zzb, bArr);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m11927I(C2435l7 c2435l7, EnumC2589z7 enumC2589z7) {
        c2435l7.zzi = enumC2589z7.zza();
        c2435l7.zzd |= 4;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m11928J(C2435l7 c2435l7, C2534u7 c2534u7) {
        c2534u7.getClass();
        c2435l7.zzh = c2534u7;
        c2435l7.zzd |= 2;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m11929K(C2435l7 c2435l7, C2469o8 c2469o8) {
        c2469o8.getClass();
        c2435l7.zzf = c2469o8;
        c2435l7.zze = 4;
    }

    /* JADX INFO: renamed from: H */
    public final C2535u8 m11930H() {
        return this.zze == 7 ? (C2535u8) this.zzf : C2535u8.m12177C();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C2446m7.f9331a, "zzh", C2469o8.class, "zzi", C2578y7.f9594a, C2481p9.class, C2535u8.class});
        }
        if (i11 == 3) {
            return new C2435l7();
        }
        C2424k7 c2424k7 = null;
        if (i11 == 4) {
            return new C2413j7(c2424k7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
