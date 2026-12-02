package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2568x8 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2568x8 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C2392h8 zzg;
    private C2425k8 zzh;

    static {
        C2568x8 c2568x8 = new C2568x8();
        zzb = c2568x8;
        AbstractC2520t4.m12117i(C2568x8.class, c2568x8);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m12214B(C2568x8 c2568x8, C2404i9 c2404i9) {
        c2404i9.getClass();
        c2568x8.zzf = c2404i9;
        c2568x8.zze = 8;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m12215C(C2568x8 c2568x8, C2448m9 c2448m9) {
        c2568x8.zzf = c2448m9;
        c2568x8.zze = 4;
    }

    /* JADX INFO: renamed from: D */
    public static C2546v8 m12216D() {
        return (C2546v8) zzb.m12135r();
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m12218F(C2568x8 c2568x8, C2435l7 c2435l7) {
        c2568x8.zzf = c2435l7;
        c2568x8.zze = 2;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m12219G(C2568x8 c2568x8, C2479p7 c2479p7) {
        c2568x8.zzf = c2479p7;
        c2568x8.zze = 3;
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m12220H(C2568x8 c2568x8, C2567x7 c2567x7) {
        c2567x7.getClass();
        c2568x8.zzf = c2567x7;
        c2568x8.zze = 7;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m12221I(C2568x8 c2568x8, C2348d8 c2348d8) {
        c2348d8.getClass();
        c2568x8.zzf = c2348d8;
        c2568x8.zze = 5;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m12222J(C2568x8 c2568x8, C2392h8 c2392h8) {
        c2392h8.getClass();
        c2568x8.zzg = c2392h8;
        c2568x8.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C2435l7.class, C2479p7.class, C2448m9.class, C2348d8.class, "zzh", C2567x7.class, C2404i9.class});
        }
        if (i11 == 3) {
            return new C2568x8();
        }
        C2557w8 c2557w8 = null;
        if (i11 == 4) {
            return new C2546v8(c2557w8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
