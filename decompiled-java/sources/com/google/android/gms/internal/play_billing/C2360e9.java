package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2360e9 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2360e9 zzb;
    private int zzd;
    private int zze;

    static {
        C2360e9 c2360e9 = new C2360e9();
        zzb = c2360e9;
        AbstractC2520t4.m12117i(C2360e9.class, c2360e9);
    }

    /* JADX INFO: renamed from: B */
    public static C2327b9 m11776B() {
        return (C2327b9) zzb.m12135r();
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m11778D(C2360e9 c2360e9, int i10) {
        c2360e9.zze = i10 - 1;
        c2360e9.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C2338c9.f9116a});
        }
        if (i11 == 3) {
            return new C2360e9();
        }
        C2349d9 c2349d9 = null;
        if (i11 == 4) {
            return new C2327b9(c2349d9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
