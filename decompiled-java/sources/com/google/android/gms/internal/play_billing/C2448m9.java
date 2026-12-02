package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2448m9 extends AbstractC2520t4 implements InterfaceC2576y5 {
    private static final C2448m9 zzb;
    private int zzd;
    private int zze;

    static {
        C2448m9 c2448m9 = new C2448m9();
        zzb = c2448m9;
        AbstractC2520t4.m12117i(C2448m9.class, c2448m9);
    }

    /* JADX INFO: renamed from: C */
    public static C2448m9 m11975C() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2520t4
    /* JADX INFO: renamed from: p */
    public final Object mo11648p(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2520t4.m12126z(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C2426k9.f9243a});
        }
        if (i11 == 3) {
            return new C2448m9();
        }
        C2437l9 c2437l9 = null;
        if (i11 == 4) {
            return new C2415j9(c2437l9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
