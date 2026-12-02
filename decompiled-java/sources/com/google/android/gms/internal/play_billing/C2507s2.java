package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2507s2 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2507s2 zzb;
    private int zzd;
    private C2562x2 zze;
    private C2562x2 zzf;
    private int zzg;

    static {
        C2507s2 c2507s2 = new C2507s2();
        zzb = c2507s2;
        AbstractC2520t4.m12117i(C2507s2.class, c2507s2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", C2310a3.m11549a()});
        }
        if (i11 == 3) {
            return new C2507s2();
        }
        C2540v2 c2540v2 = null;
        if (i11 == 4) {
            return new C2496r2(c2540v2);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
