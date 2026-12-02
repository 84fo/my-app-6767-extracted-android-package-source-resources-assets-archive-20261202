package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2469o8 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2469o8 zzb;
    private int zzd;
    private int zze;

    static {
        C2469o8 c2469o8 = new C2469o8();
        zzb = c2469o8;
        AbstractC2520t4.m12117i(C2469o8.class, c2469o8);
    }

    /* JADX INFO: renamed from: B */
    public static C2436l8 m12014B() {
        return (C2436l8) zzb.m12135r();
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m12016D(C2469o8 c2469o8, int i10) {
        c2469o8.zze = i10 - 1;
        c2469o8.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C2447m8.f9332a});
        }
        if (i11 == 3) {
            return new C2469o8();
        }
        C2458n8 c2458n8 = null;
        if (i11 == 4) {
            return new C2436l8(c2458n8);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
