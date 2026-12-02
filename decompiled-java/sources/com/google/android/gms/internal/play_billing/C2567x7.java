package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2567x7 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2567x7 zzb;

    static {
        C2567x7 c2567x7 = new C2567x7();
        zzb = c2567x7;
        AbstractC2520t4.m12117i(C2567x7.class, c2567x7);
    }

    /* JADX INFO: renamed from: C */
    public static C2567x7 m12213C() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C2556w7 c2556w7 = null;
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C2567x7();
        }
        if (i11 == 4) {
            return new C2545v7(c2556w7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
